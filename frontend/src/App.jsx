import {
    BrowserRouter,
    Routes,
    Route
} from "react-router-dom";

import { AuthProvider } from "./hooks/useAuth";

import Landing from "./pages/Landing";
import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";

import Overview from "./pages/dashboard/Overview";
import Analytics from "./pages/dashboard/Analytics";
import SkillGap from "./pages/dashboard/SkillGap";
import Roadmap from "./pages/dashboard/Roadmap";
import AICoach from "./pages/dashboard/AICoach";
import Projects from "./pages/dashboard/Projects";
import Achievements from "./pages/dashboard/Achievements";
import Settings from "./pages/dashboard/Settings";

function App() {

    return (
        <AuthProvider>

            <BrowserRouter>

                <Routes>

                    <Route
                        path="/"
                        element={<Landing />}
                    />

                    <Route
                        path="/login"
                        element={<Login />}
                    />

                    <Route
                        path="/register"
                        element={<Register />}
                    />

                    <Route
                        path="/dashboard"
                        element={<Dashboard />}
                    >

                        <Route
                            index
                            element={<Overview />}
                        />

                        <Route
                            path="analytics"
                            element={<Analytics />}
                        />

                        <Route
                            path="skill-gap"
                            element={<SkillGap />}
                        />

                        <Route
                            path="roadmap"
                            element={<Roadmap />}
                        />

                        <Route
                            path="ai-coach"
                            element={<AICoach />}
                        />

                        <Route
                            path="projects"
                            element={<Projects />}
                        />

                        <Route
                            path="achievements"
                            element={<Achievements />}
                        />

                        <Route
                            path="settings"
                            element={<Settings />}
                        />

                    </Route>

                </Routes>

            </BrowserRouter>

        </AuthProvider>
    );
}

export default App;
