import { NavLink, useNavigate } from "react-router-dom";

import ProfileDropdown from "./ProfileDropdown";

const NAV_ITEMS = [
    { path: "/dashboard", label: "Overview", icon: "🏠", end: true },
    { path: "/dashboard/analytics", label: "Analytics", icon: "📊" },
    { path: "/dashboard/skill-gap", label: "Skill Gap", icon: "🎯" },
    { path: "/dashboard/roadmap", label: "Roadmap", icon: "🗺️" },
    { path: "/dashboard/ai-coach", label: "AI Coach", icon: "🤖" },
    { path: "/dashboard/projects", label: "Projects", icon: "📁" },
    { path: "/dashboard/achievements", label: "Achievements", icon: "🏆" },
    { path: "/dashboard/settings", label: "Settings", icon: "⚙️" }
];

export function Sidebar({ open, onClose, level, levelProgress }) {

    return (
        <>

            {open && (
                <div
                    className="sidebar-overlay"
                    onClick={onClose}
                />
            )}

            <div className={`dashboard-sidebar ${open ? "dashboard-sidebar--open" : ""}`}>

                <div className="dashboard-sidebar__header">

                    <div className="dashboard-sidebar__brand">

                        <div className="dashboard-sidebar__logo">⌨️</div>

                        <span>DevScore</span>

                    </div>

                    <button
                        className="dashboard-sidebar__close"
                        onClick={onClose}
                    >
                        ✕
                    </button>

                </div>

                <nav className="dashboard-sidebar__nav">

                    {NAV_ITEMS.map((item) => (

                        <NavLink
                            key={item.path}
                            to={item.path}
                            end={item.end}
                            onClick={onClose}
                            className={({ isActive }) =>
                                `dashboard-sidebar__link ${isActive ? "dashboard-sidebar__link--active" : ""}`
                            }
                        >
                            <span>{item.icon}</span>
                            {item.label}
                        </NavLink>

                    ))}

                </nav>

                <div className="dashboard-sidebar__footer">

                    <p className="dashboard-sidebar__footer-tagline">
                        Keep coding, keep growing!
                    </p>

                    <p className="dashboard-sidebar__footer-label">
                        Level Progress
                    </p>

                    <div className="dashboard-sidebar__footer-bar">

                        <div
                            className="dashboard-sidebar__footer-fill"
                            style={{ width: `${levelProgress || 0}%` }}
                        />

                    </div>

                    <p className="dashboard-sidebar__footer-status">
                        {levelProgress || 0}% — {level || "—"}
                    </p>

                </div>

            </div>

        </>
    );
}

export function Topbar({ onMenu, profile, onLogout }) {

    const navigate = useNavigate();

    function handleLogout() {

        onLogout();

        navigate("/login");
    }

    return (
        <div className="dashboard-topbar">

            <div className="dashboard-topbar__left">

                <button
                    className="dashboard-topbar__menu"
                    onClick={onMenu}
                >
                    <span />
                    <span />
                    <span />
                </button>

            </div>

            <ProfileDropdown
                profile={profile}
                onLogout={handleLogout}
            />

        </div>
    );
}
