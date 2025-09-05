
import React, { useEffect, useState } from 'react'
import { api } from '../api'

export default function User(){
  const [tasks, setTasks] = useState([])
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const load = async () => {
    setLoading(true); setError('')
    try { const data = await api('/api/tasks'); setTasks(data) } catch (e) { setError(e.message) } finally { setLoading(false) }
  }
  useEffect(()=>{ load() }, [])

  return (
    <div className="card">
      <h2>User</h2>
      {error && <p style={{color:'red'}}>{error}</p>}
      {loading ? <p>Loading...</p> : (
        <table>
          <thead>
            <tr>
              <th>Id</th>
              <th>Title</th>
              <th>Description</th>
              <th>Status</th>
              <th>Assigned To</th>
            </tr>
          </thead>
          <tbody>
            {tasks.map(t => (
              <tr key={t.id}>
                <td>{t.id}</td>
                <td>{t.title}</td>
                <td>{t.description}</td>
                <td>{t.status}</td>
                <td>{t.assignedToName ? `${t.assignedToName} (#${t.assignedTo})` : t.assignedTo}</td>
              </tr>
            ))}
            {tasks.length===0 && (
              <tr><td colSpan="5">No tasks yet.</td></tr>
            )}
          </tbody>
        </table>
      )}
    </div>
  )
}
