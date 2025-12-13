import { useEffect } from "react";
import api from "../api/axiosClient";
import { useApp } from "../context/AppContext";

export default function Notifications() {
  const { state, dispatch } = useApp();

  useEffect(() => {
    const loadNotifications = async () => {
      try {
        const res = await api.get("/notifications");
        dispatch({ type: "SET_NOTIFICATIONS", payload: res.data });
      } catch (err) {
        console.log("Error loading notifications");
      }
    };

    loadNotifications();
  }, [dispatch]);

  return (
    <div className="max-w-lg mx-auto mt-6 space-y-4 dark:text-white">
      <h2 className="text-2xl font-bold mb-4">Notifications</h2>

      {state.notifications.length === 0 && <p>No notifications yet.</p>}

      {state.notifications.map((n) => (
        <div key={n.id} className="bg-white dark:bg-gray-800 p-4 shadow rounded">
          <p>{n.message}</p>
          <span className="text-sm text-gray-500">{n.time}</span>
        </div>
      ))}
    </div>
  );
}
