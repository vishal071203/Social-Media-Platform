import { BrowserRouter, Routes, Route } from "react-router-dom";
import { AppProvider } from "./context/AppContext";
import Navbar from "./components/Navbar";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Notifications from "./pages/Notification";
import UploadMedia from "./pages/UploadMedia";

export default function App() {
  return (
    <BrowserRouter>
      <AppProvider>
        <Navbar />
        <Routes>
            <Route path="/register" element={<Register />} />
            <Route path="/notifications" element={<Notifications />} />
            <Route path="/upload" element={<UploadMedia />} />
          <Route path="/login" element={<Login />} />
        </Routes>
      </AppProvider>
    </BrowserRouter>
  );
}
