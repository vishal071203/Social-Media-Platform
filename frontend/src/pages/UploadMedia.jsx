import { useState } from "react";
import api from "../api/axiosClient";

export default function UploadMedia() {
  const [file, setFile] = useState(null);
  const [msg, setMsg] = useState("");

  const upload = async () => {
    const formData = new FormData();
    formData.append("file", file);

    try {
      const res = await api.post("/media/upload", formData, {
        headers: { "Content-Type": "multipart/form-data" }
      });
      setMsg("Upload successful!");
    } catch (err) {
      setMsg("Upload failed.");
    }
  };

  return (
    <div className="max-w-md mx-auto p-4 dark:text-white">
      <h1 className="text-2xl font-bold mb-4">Upload Media</h1>

      <input type="file" onChange={(e) => setFile(e.target.files[0])} className="mb-4" />
      <button onClick={upload} className="bg-green-600 text-white px-4 py-2 rounded">
        Upload
      </button>

      {msg && <p className="mt-3">{msg}</p>}
    </div>
  );
}
