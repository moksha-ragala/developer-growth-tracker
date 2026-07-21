import {
    createContext,
    useContext,
    useState
} from "react";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {

    const [email, setEmail] = useState(
        () => sessionStorage.getItem("devscore_email") || null
    );

    function login(userEmail) {

        sessionStorage.setItem("devscore_email", userEmail);

        setEmail(userEmail);
    }

    function logout() {

        sessionStorage.removeItem("devscore_email");

        setEmail(null);
    }

    return (
        <AuthContext.Provider value={{ email, login, logout }}>
            {children}
        </AuthContext.Provider>
    );
}

export function useAuth() {

    const context = useContext(AuthContext);

    if (!context) {

        throw new Error("useAuth must be used inside an AuthProvider");
    }

    return context;
}
