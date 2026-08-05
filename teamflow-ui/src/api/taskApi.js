import api from "./axios";

export const getTasks = (projectId, params) => {
  return api.get(`/projects/${projectId}/tasks`, {
    params,
  });
};

export const getTask = (projectId, taskId) => {
  return api.get(`/projects/${projectId}/tasks/${taskId}`);
};

export const createTask = (projectId, data) => {
  return api.post(`/projects/${projectId}/tasks`, data);
};

export const updateTask = (projectId, taskId, data) => {
  return api.put(`/projects/${projectId}/tasks/${taskId}`, data);
};

export const deleteTask = (projectId, taskId) => {
  return api.delete(`/projects/${projectId}/tasks/${taskId}`);
};

export const updateTaskStatus = (projectId, taskId, status) => {
  return api.patch(`/projects/${projectId}/tasks/${taskId}/status`, {
    status,
  });
};

export const getTaskActivities = (projectId, taskId) => {
  return api.get(`/projects/${projectId}/tasks/${taskId}/activities`);
};

export const getMyTasks = (params) => {
  return api.get("/tasks/my", {
    params,
  });
};


