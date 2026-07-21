import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import StatCard from "../../components/dashboard/StatCard";
import ProgressCard from "../../components/dashboard/ProgressCard";
import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";
import "../../styles/analytics.css";

export default function Analytics() {

    const { email } = useAuth();
    const data = useDeveloperData(email);

    if (data.loading) {
        return <LoadingSkeleton />;
    }

    if (data.error) {

        return (
            <div className="dashboard-page">
                <p className="dashboard-error">{data.error}</p>
            </div>
        );
    }

    const gh = data.githubAnalytics;
    const lc = data.leetcode;
    const cf = data.codeforces;

    return (
        <div className="dashboard-page">

            <h1>Analytics</h1>

            <p className="page-subtitle">
                Your coding activity across connected platforms.
            </p>

            <section className="analytics-section">

                <h2>GitHub</h2>

                {!gh ? (

                    <p className="analytics-empty">
                        GitHub not connected. Add a GitHub username in Settings.
                    </p>

                ) : (

                    <div className="analytics-grid">

                        <StatCard icon="📝" label="Total Commits" value={gh.totalCommits} color="#8B5CF6" />
                        <StatCard icon="📁" label="Public Repos" value={gh.publicRepos} color="#60A5FA" />
                        <StatCard icon="👥" label="Followers" value={gh.followers} color="#22C55E" />
                        <StatCard icon="⭐" label="Dev Score" value={gh.developerScore} color="#F59E0B" />

                    </div>
                )}

            </section>

            <section className="analytics-section">

                <h2>LeetCode</h2>

                {!lc ? (

                    <p className="analytics-empty">
                        LeetCode not connected. Add a LeetCode username in Settings.
                    </p>

                ) : (

                    <>

                        <div className="analytics-grid">

                            <StatCard icon="✅" label="Total Solved" value={lc.totalSolved} color="#8B5CF6" />
                            <StatCard icon="🔥" label="Max Streak" value={lc.maxStreak !== null ? `${lc.maxStreak}d` : null} color="#F59E0B" />
                            <StatCard icon="📅" label="Active Days" value={lc.activeDays} color="#60A5FA" />
                            <StatCard icon="🏆" label="Badges" value={lc.badges} color="#22C55E" />

                        </div>

                        <div className="difficulty-breakdown">

                            <DifficultyRow label="Easy" value={lc.easySolved} max={lc.totalSolved} color="#22C55E" />
                            <DifficultyRow label="Medium" value={lc.mediumSolved} max={lc.totalSolved} color="#F59E0B" />
                            <DifficultyRow label="Hard" value={lc.hardSolved} max={lc.totalSolved} color="#EF4444" />

                        </div>

                    </>
                )}

            </section>

            <section className="analytics-section">

                <h2>Codeforces</h2>

                {!cf ? (

                    <p className="analytics-empty">
                        Codeforces not connected yet.
                    </p>

                ) : (

                    <div className="analytics-grid">

                        <StatCard icon="📈" label="Current Rating" value={cf.rating} color="#8B5CF6" />
                        <StatCard icon="🏔️" label="Max Rating" value={cf.maxRating} color="#60A5FA" />
                        <StatCard icon="🎖️" label="Rank" value={cf.rank} color="#F59E0B" isText />

                    </div>
                )}

            </section>

            <section className="analytics-section">

                <h2>Overall Progress</h2>

                <ProgressCard progress={data.progress} />

            </section>

        </div>
    );
}

function DifficultyRow({ label, value, max, color }) {

    const pct = max ? ((value || 0) / max) * 100 : 0;

    return (
        <div className="difficulty-row">

            <div className="difficulty-row__labels">

                <span>{label}</span>

                <span style={{ color }}>{value ?? 0}</span>

            </div>

            <div className="difficulty-row__bar">

                <div
                    className="difficulty-row__fill"
                    style={{ width: `${pct}%`, background: color }}
                />

            </div>

        </div>
    );
}
