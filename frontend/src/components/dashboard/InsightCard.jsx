export default function InsightCard({ insights }) {

    if (!insights) {

        return (
            <div className="insight-card insight-card--empty">

                <p>
                    Insights are generated once your profile has enough
                    assessment data.
                </p>

            </div>
        );
    }

    const strengths = insights.strengths || [];
    const weaknesses = insights.weaknesses || [];

    return (
        <>

            <div className="insight-card-grid">

                <div className="insight-card">

                    <h2 style={{ color: "#22C55E" }}>
                        Strengths
                    </h2>

                    {strengths.length === 0 ? (

                        <p className="insight-card__empty">
                            None recorded yet.
                        </p>

                    ) : (

                        <ul className="insight-card__list">

                            {strengths.map((item, index) => (

                                <li key={index}>
                                    <span style={{ color: "#22C55E" }}>✓</span>
                                    {item}
                                </li>

                            ))}

                        </ul>
                    )}

                </div>

                <div className="insight-card">

                    <h2 style={{ color: "#EF4444" }}>
                        Weaknesses
                    </h2>

                    {weaknesses.length === 0 ? (

                        <p className="insight-card__empty">
                            None recorded yet.
                        </p>

                    ) : (

                        <ul className="insight-card__list">

                            {weaknesses.map((item, index) => (

                                <li key={index}>
                                    <span style={{ color: "#EF4444" }}>✗</span>
                                    {item}
                                </li>

                            ))}

                        </ul>
                    )}

                </div>

            </div>

            <div className="insight-card insight-card--recommendation">

                <h2>Recommendation</h2>

                <p>
                    {insights.recommendation || "No recommendation available yet."}
                </p>

            </div>

            {insights.estimatedMonthsToNextLevel !== null && insights.estimatedMonthsToNextLevel !== undefined && (

                <div className="insight-card insight-card--eta">

                    <span>Estimated time to next level</span>

                    <span className="insight-card__eta-value">
                        {insights.estimatedMonthsToNextLevel} mo
                    </span>

                </div>
            )}

        </>
    );
}
