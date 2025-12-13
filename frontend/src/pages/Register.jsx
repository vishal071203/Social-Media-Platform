import { useState } from "react";
import api from "../api/axiosClient";

export default function Register() {
  const [username, setU] = useState("");
  const [password, setP] = useState("");
  const [email, setE] = useState("");
  const [message, setMessage] = useState("");

  const register = async () => {
    try {
      const res = await api.post("/users/auth/register", {
        username,
        email,
        password
      });
      setMessage("User registered successfully!");
    } catch (err) {
      setMessage("Error registering user");
    }
  };

  return (
    <div className="p-6 max-w-md mx-auto dark:text-white">
      <h1 className="text-2xl font-bold mb-4">Create Account</h1>

      <input className="border p-2 w-full mb-2 dark:bg-gray-700" placeholder="Username" onChange={(e) => setU(e.target.value)} />
      <input className="border p-2 w-full mb-2 dark:bg-gray-700" placeholder="Email" onChange={(e) => setE(e.target.value)} />
      <input className="border p-2 w-full mb-2 dark:bg-gray-700" placeholder="Password" type="password" onChange={(e) => setP(e.target.value)} />

      <button onClick={register} className="bg-blue-600 text-white px-4 py-2 rounded">
        Register
      </button>

      {message && <p className="mt-3">{message}</p>}
    </div>
  );
}
