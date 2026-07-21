export default function ProgressCard({ progress }) {

    if (!progress) {

        return (
            <div className="progress-card progress-card--empty">

                <p>
                    No progress snapshot yet. Progress appears once at least
                    two assessments have run for this account.
                </p>

            </div>
        );
    }

    const isPositive = progress.growth >= 0;

    return (
        <div className="progress-card">

            <div className="progress-card__row">

                <span className="progress-card__current">
                    {progress.currentScore}
                </span>

                <span className="progress-card__previous">
                    from {progress.previousScore}
                </span>

                <span
                    className="progress-card__growth"
                    style={{ color: isPositive ? "#22C55E" : "#EF4444" }}
                >
                    {isPositive ? "+" : ""}{progress.growth}
                </span>

            </div>

            <p className="progress-card__status">
                {progress.status}
            </p>

        </div>
    );
}
