import api from "./axios";

export const getDashboard = () => {
  return api.get("/dashboard");
};
// 📄 Create File
// src/api/dashboardApi.js
// import api from "./axios";

// export const getDashboard = () => {
//   return api.get("/dashboard");
// };
