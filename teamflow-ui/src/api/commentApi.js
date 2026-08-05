import api from "./axios";

export const getComments = (projectId, taskId) => {
  return api.get(`/projects/${projectId}/tasks/${taskId}/comments`);
};

export const addComment = (projectId, taskId, data) => {
  return api.post(`/projects/${projectId}/tasks/${taskId}/comments`, data);
};

export const updateComment = (projectId, taskId, commentId, data) => {
  return api.put(
    `/projects/${projectId}/tasks/${taskId}/comments/${commentId}`,
    data,
  );
};

export const deleteComment = (projectId, taskId, commentId) => {
  return api.delete(
    `/projects/${projectId}/tasks/${taskId}/comments/${commentId}`,
  );
};
