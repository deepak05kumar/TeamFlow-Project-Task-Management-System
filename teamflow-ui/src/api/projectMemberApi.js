import api from "./axios";

export const getProjectMembers = (projectId) => {
  return api.get(`/projects/${projectId}/members`);
};

export const addProjectMember = (projectId, data) => {
  return api.post(`/projects/${projectId}/members`, data);
};

export const updateProjectMemberRole = (projectId, memberId, data) => {
  return api.put(`/projects/${projectId}/members/${memberId}/role`, data);
};

export const removeProjectMember = (projectId, memberId) => {
  return api.delete(`/projects/${projectId}/members/${memberId}`);
};

