import { useState } from "react";
import { Outlet } from "react-router-dom";

import { useAuth } from "../hooks/useAuth";
import { useDeveloperData } from "../hooks/useDeveloperData";

import { Sidebar, Topbar } from "../components/dashboard/SidebarTopbar";

import "../styles/dashboard.css";

export default function Dashboard() {

    const { email, logout } = useAuth();
    console.log("AUTH EMAIL =", email);
    const [sidebarOpen, setSidebarOpen] = useState(false);

    const data = useDeveloperData(email);

    return (
        <div className="dashboard-layout">

            <Sidebar
                open={sidebarOpen}
                onClose={() => setSidebarOpen(false)}
                level={data.dashboard?.level}
                levelProgress={data.dashboard?.skillCoverage}
            />

            <div className="dashboard-layout__main">

                <Topbar
                    onMenu={() => setSidebarOpen(true)}
                    profile={data.profile}
                    onLogout={logout}
                />

                <main className="dashboard-layout__content">
                    <Outlet />
                </main>

            </div>

        </div>
    );
}