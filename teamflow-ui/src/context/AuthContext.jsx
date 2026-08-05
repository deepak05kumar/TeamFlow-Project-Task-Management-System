// import { createContext, useContext, useState } from "react";
import { createContext, useState } from "react";
import { getToken, removeToken, saveToken } from "../utils/storage";

// import { createContext } from "react";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [token, setToken] = useState(() => getToken());

  const login = (jwt) => {
    saveToken(jwt);
    setToken(jwt);
  };

  const logout = () => {
    removeToken();
    setToken(null);
  };

  return (
    <AuthContext.Provider
      value={{
        token,
        login,
        logout,
        isAuthenticated: !!token,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}

export default AuthContext;

// export function useAuth() {
//   return useContext(AuthContext);
// }
