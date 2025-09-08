import "./App.css";
import {
  createBrowserRouter,
  RouterProvider,
  Outlet,
} from "react-router-dom";
import UserDashboard from "./components/UserDashboard";
import Navbar from "./components/Navbar";
import Login from "./components/Login";
import ProtectedRoute from "./components/ProtectedRoute";
import Home from "./components/Home";
import ActivityLogs from "./components/ActivityLogs";
import Register from "./components/Register";


function Layout() {
  return (
    <div>
      <Navbar />
      <Outlet />
    </div>
  );
}

const router = createBrowserRouter([
  {
    path: "/",
    element: <Layout />,
    children: [
      {
        index: true,
        element: <ProtectedRoute>
          <Home />
        </ProtectedRoute>,
      },
      // {
      //   path: "user/:userId",
      //   element: <UserDetails />,
      // },
      {
        path: "dashboard/:userId",
        element:
          <UserDashboard />

      },
      {
        path: "login",
        element: <Login />,
      },
      {
        path: "activity-logs/:userId",
        element: <ProtectedRoute>
          <ActivityLogs />
        </ProtectedRoute>,
      },
      {
        path: "register",
        element: <Register />
      }
    ],
  },
]);

function App() {
  return <RouterProvider router={router} />;
}

export default App;