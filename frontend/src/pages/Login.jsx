import { useState } from 'react';
import api from '../api/axiosClient';
import { useApp } from '../context/AppContext';

export default function Login() {
  const { dispatch } = useApp();
  const [username, setU] = useState('');
  const [password, setP] = useState('');

  const login = async () => {
    const res = await api.post('/users/auth/login', { username, password });
    dispatch({ type: 'SET_USER', payload: res.data });
  };

  return (
    <div className="p-6 max-w-md mx-auto">
      <h1 className="text-xl font-bold mb-4">Login</h1>
      <input className="border p-2 w-full mb-2" placeholder="Username" onChange={e=>setU(e.target.value)} />
      <input className="border p-2 w-full mb-2" placeholder="Password" type="password" onChange={e=>setP(e.target.value)} />
      <button onClick={login} className="bg-blue-500 text-white px-4 py-2 rounded">Login</button>
    </div>
  );
}