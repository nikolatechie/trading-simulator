import React, { useState, useEffect } from "react";
import ReactDOM from "react-dom";
import { createBrowserRouter, RouterProvider, useNavigate } from "react-router-dom";
import "@fontsource/roboto/300.css";
import "@fontsource/roboto/400.css";
import "@fontsource/roboto/500.css";
import "@fontsource/roboto/700.css";
import ErrorPage from "./routes/ErrorPage";
import RegisterPage from "./routes/Register";
import EmailVerificationPage from "./routes/EmailVerificationPage";
import LoginPage from "./routes/Login";
import LandingPage from "./routes/LandingPage";
import App from "./routes/App";
import { ProtectedRoute } from "./routes/ProtectedRoute";
import ResetPasswordPage from './routes/ResetPasswordPage';
import { triggerStockRetrieval } from "./api/admin.js";

// Minimal page component that triggers the backend admin call on mount
function RetrieveStocksPage() {
  const navigate = useNavigate();
  const [status, setStatus] = useState("Starting stock retrieval...");

  useEffect(() => {
    let mounted = true;
    (async () => {
      try {
        const res = await triggerStockRetrieval();
        if (mounted) setStatus(res || "Stock retrieval started.");
      } catch (err) {
        // if unauthorized or token expired, navigate to login
        if (err.message && err.message.toLowerCase().includes("401")) {
          navigate("/login");
        }
        if (mounted) setStatus(`Error: ${err.message}`);
      }
    })();
    return () => { mounted = false; };
    // eslint-disable-next-line
  }, []);

  return (
    <div style={{ padding: 16 }}>
      <h2>Admin: Retrieve Stocks</h2>
      <pre>{status}</pre>
    </div>
  );
}

const router = createBrowserRouter([
  {
    path: "/",
    element: <LandingPage />,
  },
  {
    path: "/register",
    element: <RegisterPage />,
  },
  {
    path: "/verify-email",
    element: <EmailVerificationPage />,
  },
  {
    path: "/login",
    element: <LoginPage />,
  },
  {
    path: "/reset-password",
    element: <ResetPasswordPage />,
  },
  {
    path: "/app",
    element: (
      <ProtectedRoute>
        <App />
      </ProtectedRoute>
    ),
  },
  // New admin retrieve route (protected)
  {
    path: "/admin/retrieve",
    element: (
      <ProtectedRoute>
        <RetrieveStocksPage />
      </ProtectedRoute>
    ),
  },
  {
    path: "*",
    element: <ErrorPage />,
  },
]);

ReactDOM.render(
  <RouterProvider router={router} />,
  document.getElementById("root")
);
