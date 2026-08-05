import api from "./axios";

export const getMyTasks = (params) => {
  return api.get("/tasks/my", {
    params,
  });
};
export const getDueSoonTasks = (params) => {
  return api.get("/tasks/my/due-soon", {
    params,
  });
};

export const getOverdueTasks = () => {
  return api.get("/tasks/my/overdue");
};
