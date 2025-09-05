
import AssignTaskForm from '../components/AssignTaskForm';
import { useEffect, useState } from 'react';
import { api } from '../api';

export default function Admin(){
  const [users, setUsers] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const [newUser, setNewUser] = useState({ name: '', email: '', role: '' })
  const [assignOpen, setAssignOpen] = useState(false)
  const [assign, setAssign] = useState({ userId: '', title: '', description: '' })

  const loadUsers = async () => {
    setLoading(true); setError('')
    try {
      const data = await api('/api/users')
      setUsers(data)
    } catch (e) {
      setError(e.message)
    } finally { setLoading(false) }
  }

  useEffect(() => { loadUsers() }, [])

  const addUser = async (e) => {
    e.preventDefault()
    try {
      await api('/api/users', { method: 'POST', body: JSON.stringify(newUser) })
      setNewUser({ name: '', email: '', role: '' })
      await loadUsers()
    } catch (e) { alert(e.message) }
  }

  const deleteUser = async (id) => {
    if(!confirm('Delete this user?')) return
    try { await api(`/api/users/${id}`, { method: 'DELETE' }); await loadUsers() } catch (e) { alert(e.message) }
  }

  const submitAssign = async (e) => {
    e.preventDefault()
    try {
      await api('/api/tasks/assign', { method: 'POST', body: JSON.stringify(assign) })
      setAssign({ userId: '', title: '', description: '' })
      setAssignOpen(false)
      alert('Task assigned!')
    } catch (e) { alert(e.message) }
  }

  return (
    <div className="card">
      <h2>Admin</h2>
      {error && <p style={{color:'red'}}>{error}</p>}
      <h3>Add User</h3>
      <form onSubmit={addUser} className="row">
        <div>
          <label>Name</label>
          <input value={newUser.name} onChange={e=>setNewUser({...newUser, name:e.target.value})} required />
        </div>
        <div>
          <label>Email</label>
          <input type="email" value={newUser.email} onChange={e=>setNewUser({...newUser, email:e.target.value})} required />
        </div>
        <div>
          <label>Role</label>
          <input value={newUser.role} onChange={e=>setNewUser({...newUser, role:e.target.value})} required />
        </div>
        <div style={{alignSelf:'end'}}>
          <button type="submit">Add User</button>
        </div>
      </form>

      <div style={{display:'flex', justifyContent:'space-between', alignItems:'center'}}>
        <h3>All Users</h3>
        <button className="secondary" onClick={()=>setAssignOpen(v=>!v)}>{assignOpen? 'Close Assign' : 'Assign Task'}</button>
      </div>
      {assignOpen && (
        <form onSubmit={submitAssign}>
          <div className="row">
            <div>
              <label>User</label>
              <select value={assign.userId} onChange={e=>setAssign({...assign, userId: e.target.value})} required>
                <option value="">Select user</option>
                {users.map(u => <option key={u.id} value={u.id}>{u.name} ({u.email})</option>)}
              </select>
            </div>
            <div>
              <label>Title</label>
              <input value={assign.title} onChange={e=>setAssign({...assign, title: e.target.value})} required />
            </div>
            <div>
              <label>Description</label>
              <input value={assign.description} onChange={e=>setAssign({...assign, description: e.target.value})} required />
            </div>
          </div>
          <button type="submit">Assign</button>
        </form>
      )}

      {loading ? <p>Loading...</p> : (
        <table>
          <thead>
            <tr>
              <th>Id</th>
              <th>Name</th>
              <th>Email</th>
              <th>Role</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {users.map(u => (
              <tr key={u.id}>
                <td>{u.id}</td>
                <td>{u.name}</td>
                <td>{u.email}</td>
                <td>{u.role}</td>
                <td>
                  <button className="danger" onClick={()=>deleteUser(u.id)}>Delete</button>
                </td>
              </tr>
            ))}
            {users.length===0 && (
              <tr><td colSpan="5">No users yet.</td></tr>
            )}
          </tbody>
        </table>
      )}
    </div>
  )
}
