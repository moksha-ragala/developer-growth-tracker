import { Link } from "react-router-dom";

function Sidebar() {

const menu = [
    {
        name: "Overview",
        path: "/dashboard"
    },
    {
        name: "Analytics",
        path: "/dashboard/analytics"
    },
    {
        name: "Skill Gap",
        path: "/dashboard/skill-gap"
    },
    {
        name: "Roadmap",
        path: "/dashboard/roadmap"
    },
    {
        name: "AI Coach",
        path: "/dashboard/ai-coach"
    },
    {
        name: "Projects",
        path: "/dashboard/projects"
    },
    {
        name: "Achievements",
        path: "/dashboard/achievements"
    },
    {
        name: "Settings",
        path: "/dashboard/settings"
    }
];

    return (

        <div
            style={{
                width: "280px",
                height: "100vh",
                position: "fixed",
                left: 0,
                top: 0,

                background:
                    "rgba(255,255,255,0.04)",

                backdropFilter:
                    "blur(20px)",

                borderRight:
                    "1px solid rgba(255,255,255,0.08)",

                padding: "30px"
            }}
        >

            <h2
                style={{
                    color: "white",
                    marginBottom: "50px"
                }}
            >
                Developer Growth
            </h2>

            {menu.map(item => (

                <Link
                    key={item.name}
                    to={item.path}
                    style={{
                        display: "block",

                        color: "#A1A1AA",

                        textDecoration: "none",

                        padding: "14px",

                        marginBottom: "12px",

                        borderRadius: "14px"
                    }}
                >
                    {item.name}
                </Link>

            ))}

        </div>

    );
}

export default Sidebar;