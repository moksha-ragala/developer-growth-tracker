import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";

function buildAchievements(data) {

    const gh = data.githubAnalytics;
    const ghProfile = data.githubProfile;
    const lc = data.leetcode;
    const cf = data.codeforces;

    const commits = gh?.totalCommits ?? 0;
    const repos = ghProfile?.public_repos ?? 0;
    const followers = ghProfile?.followers ?? 0;
    const solved = lc?.totalSolved ?? 0;
    const streak = lc?.maxStreak ?? 0;

    return [
        { icon: "🌟", title: "100 commits", desc: "Push 100 GitHub commits", earned: commits >= 100, progress: Math.min(commits, 100), goal: 100 },
        { icon: "📁", title: "First repository", desc: "Create your first public repo", earned: repos >= 1, progress: Math.min(repos, 1), goal: 1 },
        { icon: "💡", title: "First solve", desc: "Solve your first LeetCode problem", earned: solved >= 1, progress: Math.min(solved, 1), goal: 1 },
        { icon: "🚀", title: "50 problems", desc: "Solve 50 LeetCode problems", earned: solved >= 50, progress: Math.min(solved, 50), goal: 50 },
        { icon: "🔥", title: "30 day streak", desc: "Hit a 30-day LeetCode streak", earned: streak >= 30, progress: Math.min(streak, 30), goal: 30 },
        { icon: "👥", title: "10 followers", desc: "Earn 10 GitHub followers", earned: followers >= 10, progress: Math.min(followers, 10), goal: 10 },
        { icon: "🏅", title: "Contest participant", desc: "Connect a Codeforces handle", earned: !!cf, progress: cf ? 1 : 0, goal: 1 }
    ];
}

export default function Achievements() {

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

    const achievements = buildAchievements(data);
    const earned = achievements.filter((a) => a.earned).length;
    const pct = Math.round((earned / achievements.length) * 100);

    return (
        <div className="dashboard-page">

            <h1>Achievements</h1>

            <p className="page-subtitle">
                Computed from your live GitHub, LeetCode and Codeforces data.
            </p>

            <p className="achievements-count">
                {earned}/{achievements.length} unlocked
            </p>

            <div className="achievements-progress">

                <div className="achievements-progress__row">

                    <span>Overall Progress</span>

                    <span>{pct}%</span>

                </div>

                <div className="achievements-progress__bar">

                    <div
                        className="achievements-progress__fill"
                        style={{ width: `${pct}%` }}
                    />

                </div>

            </div>

            <div className="achievements-grid">

                {achievements.map((a, index) => (

                    <div
                        key={index}
                        className="achievement-tile"
                        style={{ opacity: a.earned ? 1 : 0.42 }}
                    >

                        {!a.earned && (
                            <span className="achievement-tile__lock">🔒</span>
                        )}

                        <div
                            className="achievement-tile__icon"
                            style={{ filter: a.earned ? "none" : "grayscale(100%)" }}
                        >
                            {a.icon}
                        </div>

                        <h3>{a.title}</h3>

                        <p>{a.desc}</p>

                        {a.earned ? (

                            <div className="achievement-tile__earned">
                                ✓ Earned
                            </div>

                        ) : (

                            <div className="achievement-tile__progress">
                                {a.progress}/{a.goal}
                            </div>
                        )}

                    </div>
                ))}

            </div>

        </div>
    );
}
