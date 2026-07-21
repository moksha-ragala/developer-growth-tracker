import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";

export default function Projects() {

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

    const gh = data.githubProfile;

    return (
        <div className="dashboard-page">

            <h1>Projects</h1>

            <p className="page-subtitle">
                Your GitHub profile, pulled live from the backend.
            </p>

            {!gh ? (

                <p className="analytics-empty">
                    GitHub not connected. Add a GitHub username in Settings.
                </p>

            ) : (

                <div className="github-profile-card">

                    <div className="github-profile-card__header">

                        <div className="github-profile-card__avatar">🐙</div>

                        <div>

                            <p className="github-profile-card__login">
                                {gh.login}
                            </p>

                            {gh.bio && (
                                <p className="github-profile-card__bio">
                                    {gh.bio}
                                </p>
                            )}

                        </div>

                    </div>

                    <div className="github-profile-card__stats">

                        <MiniStat label="Repositories" value={gh.public_repos} />
                        <MiniStat label="Followers" value={gh.followers} />
                        <MiniStat label="Following" value={gh.following} />

                    </div>

                    {gh.html_url && (

                        <a
                            href={gh.html_url}
                            target="_blank"
                            rel="noreferrer"
                            className="github-profile-card__link"
                        >
                            View on GitHub →
                        </a>
                    )}

                </div>
            )}

            <div className="projects-coming-soon">

                <p>
                    Repository list, stars, forks and language breakdown will
                    appear here once a repo-list endpoint is added on the backend.
                </p>

            </div>

        </div>
    );
}

function MiniStat({ label, value }) {

    return (
        <div className="mini-stat">

            <div className="mini-stat__value">
                {value ?? "—"}
            </div>

            <div className="mini-stat__label">
                {label}
            </div>

        </div>
    );
}
