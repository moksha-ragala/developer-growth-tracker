import { useNavigate } from "react-router-dom";
import { useState } from "react";

import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import ScoreRing from "../../components/dashboard/ScoreRing";
import StatCard from "../../components/dashboard/StatCard";
import SkillCard from "../../components/dashboard/SkillCard";
import ProgressCard from "../../components/dashboard/ProgressCard";
import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";
import { refreshMetrics } from "../../services/metricsService";
// Overview.jsx
import "../../styles/overview.css";

export default function Overview() {

    const { email } = useAuth();
    const navigate = useNavigate();

    const data = useDeveloperData(email);
    const [refreshing, setRefreshing] = useState(false);

    const handleRefresh = async () => {

    try {

        setRefreshing(true);

        await refreshMetrics(email);

        await data.reload();

    } catch (e) {

        console.error(e);

        alert("Failed to refresh metrics.");

    } finally {

        setRefreshing(false);

    }

};

if (data.loading && !data.dashboard) {

    return (
        <div
            style={{
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                height: "70vh",
                fontSize: "18px",
                fontWeight: "600"
            }}
        >
            Loading dashboard...
        </div>
    );

}

    if (data.error) {
        return (
            <div className="dashboard-page">
                <p className="dashboard-error">
                    {data.error}
                </p>
            </div>
        );
    }

    const d = data.dashboard;

    if (!d) {
        return (
            <div className="dashboard-page">
                <p>No dashboard data available.</p>
            </div>
        );
    }

    const roadmap = d.roadmap || [];

    return (

        <div className="dashboard-page">

            {/* Header */}

            <div className="overview-header">

                <h1>
                    Welcome back,
                    {" "}
                    <span className="text-purple">
                        {d.name}
                    </span>
                    {" "}
                    👋
                </h1>

                <p className="overview-header__role">
                    {d.targetRole}
                </p>

                <div
    style={{
        marginTop: "18px"
    }}
>

    <button
        onClick={handleRefresh}
        disabled={refreshing}
        style={{
            padding: "12px 22px",
            border: "none",
            borderRadius: "12px",
            background: refreshing
                ? "#6b7280"
                : "#8B5CF6",
            color: "#fff",
            fontWeight: "600",
            cursor: refreshing
                ? "not-allowed"
                : "pointer",
            transition: ".3s"
        }}
    >
        {refreshing
            ? "🔄 Refreshing..."
            : "🔄 Refresh Stats"}
    </button>

</div>

            </div>

            {/* Growth Card */}

            <ProgressCard
                progress={data.progress}
            />

            {/* Quick Stats */}

            <div
                style={{
                    display: "grid",
                    gridTemplateColumns:
                        "repeat(auto-fit,minmax(220px,1fr))",
                    gap: "20px",
                    marginTop: "30px",
                    marginBottom: "40px"
                }}
            >

                <StatCard
                    icon="🚀"
                    label="Developer Score"
                    value={d.developerScore}
                    color="#8B5CF6"
                />

                <StatCard
                    icon="📈"
                    label="Level"
                    value={d.level}
                    color="#22C55E"
                />

                <StatCard
                    icon="🎯"
                    label="Skill Coverage"
                    value={`${d.skillCoverage}%`}
                    color="#F59E0B"
                />

                <StatCard
                    icon="🧠"
                    label="Missing Skills"
                    value={
                        d.missingSkills?.length || 0
                    }
                    color="#EF4444"
                />

            </div>

            {/* Main Analytics Grid */}

            <div className="overview-grid">

                <div className="overview-grid__col">

                    <StatCard
                        icon="🐙"
                        label="GitHub Score"
                        value={d.githubScore}
                        color="#c4b5fd"
                    />

                    <StatCard
                        icon="💡"
                        label="LeetCode Score"
                        value={d.leetcodeScore}
                        color="#F59E0B"
                    />

                </div>

                <div className="overview-grid__center">

                    <ScoreRing
                        score={d.developerScore}
                        sublabel={`${d.level} · ${d.developerType}`}
                    />

                    <div
                        style={{
                            textAlign: "center",
                            marginTop: "20px"
                        }}
                    >

                        <div
                            style={{
                                color: "#8B5CF6",
                                fontSize: "1.3rem",
                                fontWeight: "700"
                            }}
                        >
                            {d.level}
                        </div>

                        <div
                            style={{
                                color: "#888",
                                marginTop: "8px"
                            }}
                        >
                            {d.developerType}
                        </div>

                    </div>

                </div>

                <div className="overview-grid__col">

                    <StatCard
                        icon="🏅"
                        label="Codeforces Score"
                        value={d.codeforcesScore}
                        color="#60A5FA"
                    />

                    <StatCard
                        icon="🎯"
                        label="Skill Coverage"
                        value={`${d.skillCoverage}%`}
                        color="#22C55E"
                    />

                </div>

            </div>

            {/* Bottom Section */}

            <div className="overview-bottom">

                <SkillCard
                    skillCoverage={d.skillCoverage}
                    missingSkills={d.missingSkills}
                    onSkillClick={() =>
                        navigate("/dashboard/skill-gap")
                    }
                />

                <div className="roadmap-preview">

                    <div className="roadmap-preview__header">

                        <h2>
                            Recommended Roadmap
                        </h2>

                        <button
                            onClick={() =>
                                navigate("/dashboard/roadmap")
                            }
                        >
                            View Roadmap
                        </button>

                    </div>

                    {roadmap.length === 0 ? (

                        <p className="roadmap-preview__empty">
                            No roadmap generated yet.
                        </p>

                    ) : (

                        <div className="roadmap-preview__list">

                            {roadmap
                                .slice(0, 6)
                                .map((step, index) => (

                                    <div
                                        key={index}
                                        className="roadmap-preview__item"
                                    >

                                        <span
                                            className="roadmap-preview__number"
                                        >
                                            {index + 1}
                                        </span>

                                        <span>
                                            {step}
                                        </span>

                                    </div>

                                ))}

                        </div>

                    )}

                </div>

            </div>

        </div>

    );
}