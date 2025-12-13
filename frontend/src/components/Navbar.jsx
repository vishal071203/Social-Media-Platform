import { Link } from "react-router-dom";
import { useApp } from "../context/AppContext";

export default function Navbar() {
  const { state, dispatch } = useApp();

  return (
    <nav className="p-4 bg-white dark:bg-gray-800 shadow flex justify-between items-center">
      <div className="flex gap-4">
        <Link to="/login">Login</Link>
        <Link to="/register">Register</Link>
        <Link to="/notifications">Notifications</Link>
        <Link to="/upload">Upload Media</Link>
      </div>

      <button
        onClick={() => dispatch({ type: "TOGGLE_THEME" })}
        className="px-3 py-1 bg-gray-200 dark:bg-gray-700 rounded"
      >
        {state.theme === "light" ? "🌙 Dark" : "☀️ Light"}
      </button>
    </nav>
  );
}
