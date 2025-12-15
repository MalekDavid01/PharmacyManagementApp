import { createContext, useContext, useState, useEffect, ReactNode } from "react";

interface LoginResponse {
  role: "ROLE_ADMINISTRATOR" | "ROLE_PHARMACIST" | "ROLE_AGENT";
  token: string;
  changePassword: boolean;
}

interface User {
  username: string;
  role: "ROLE_ADMINISTRATOR" | "ROLE_PHARMACIST" | "ROLE_AGENT";
  token: string;
  changePassword: boolean;
}

interface AuthContextType {
  user: User | null;
  setUser: (user: User | null) => void;
  login: (username: string, password: string) => Promise<void>;
  logout: () => Promise<void>;
  isAuthenticated: boolean;
  isAdmin: boolean;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<User | null>(null);

  useEffect(() => {
    const stored = sessionStorage.getItem("user");
    if (stored) {
      setUser(JSON.parse(stored));
    }
  }, []);

  useEffect(() => {
    if (user) {
      sessionStorage.setItem("user", JSON.stringify(user));
    } else {
      sessionStorage.removeItem("user");
    }
  }, [user]);

  const login = async (username: string, password: string) => {
    const params = new URLSearchParams({ username, password });

    const response = await fetch(`/api/auth/login?${params.toString()}`, {
      method: "POST",
    });

    if (!response.ok) {
      throw new Error("Invalid credentials");
    }

    const data: LoginResponse = await response.json();

    const userObj: User = {
      username,
      role: data.role,
      token: data.token,
      changePassword: data.changePassword,
    };

    setUser(userObj);
  };

  const logout = async () => {
    setUser(null);
  };

  const isAuthenticated = !!user;
  const isAdmin = user?.role === "ROLE_ADMINISTRATOR";

  return (
    <AuthContext.Provider
      value={{
        user,
        setUser,
        login,
        logout,
        isAuthenticated,
        isAdmin,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error("useAuth must be used within an AuthProvider");
  }
  return context;
}
