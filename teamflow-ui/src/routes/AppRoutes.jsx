import { Navigate, Route, Routes } from "react-router-dom";

import Login from "../pages/auth/Login";
import Register from "../pages/auth/Register";

import Dashboard from "../pages/dashboard/Dashboard";
import Projects from "../pages/projects/Projects";

import MainLayout from "../components/layout/MainLayout";
import ProtectedRoute from "./ProtectedRoute";

import Members from "../pages/members/Members";
import Tasks from "../pages/tasks/Tasks";
import MyTasks from "../pages/mytasks/MyTasks";
import DueSoonTasks from "../pages/mytasks/DueSoonTasks";
import OverdueTasks from "../pages/mytasks/OverdueTasks";

function AppRoutes() {
  return (
    <Routes>
      {/* Public Routes */}
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />

      {/* Protected Routes */}

      <Route
        element={
          <ProtectedRoute>
            <MainLayout />
          </ProtectedRoute>
        }
      >
        <Route index element={<Dashboard />} />
        <Route path="/projects/:projectId/tasks" element={<Tasks />} />
        <Route path="/projects/:projectId/members" element={<Members />} />
        <Route path="projects" element={<Projects />} />
        <Route path="/my-tasks" element={<MyTasks />} />
        <Route path="/due-soon" element={<DueSoonTasks />} />
        <Route path="/overdue" element={<OverdueTasks />} />
      </Route>

      {/* Fallback */}
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}

export default AppRoutes;
