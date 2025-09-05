
import { api } from '../api'; // adjust path as needed
import { useState } from 'react';

function AssignTaskForm({ users }) {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [userId, setUserId] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();

    const taskData = {
      userId: parseInt(userId),
      title,
      description
    };

    try {
      console.log('Sending:', taskData); // Debug log
      await api('/tasks', {
        method: 'POST',
        body: JSON.stringify(taskData)
      });
      alert('Task assigned successfully!');
    } catch (err) {
      console.error('Error:', err.message);
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <h2>Assign Task</h2>
      <input
        type="text"
        placeholder="Title"
        value={title}
        onChange={(e) => setTitle(e.target.value)}
        required
      />
      <textarea
        placeholder="Description"
        value={description}
        onChange={(e) => setDescription(e.target.value)}
        required
      />
      <select value={userId} onChange={(e) => setUserId(e.target.value)} required>
        <option value="">Select User</option>
        {users.map((user) => (
          <option key={user.id} value={user.id}>
            {user.name} ({user.role})
          </option>
        ))}
      </select>
      <button type="submit">Assign Task</button>
    </form>
  );
}

export default AssignTaskForm;
