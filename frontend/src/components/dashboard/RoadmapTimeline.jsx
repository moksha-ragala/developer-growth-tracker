export default function RoadmapTimeline({ steps, onStartStep }) {

    const list = steps || [];

    if (list.length === 0) {

        return (
            <p className="roadmap-timeline__empty">
                No roadmap steps yet.
            </p>
        );
    }

    return (
        <div className="roadmap-timeline">

            <div className="roadmap-timeline__line" />

            {list.map((step, index) => {

                const isCurrent = index === 0;

                return (
                    <div
                        key={index}
                        className="roadmap-timeline__item"
                    >

                        <div
                            className="roadmap-timeline__dot"
                            style={{
                                background: isCurrent ? "#8B5CF6" : "rgba(255,255,255,0.1)"
                            }}
                        />

                        <div className="roadmap-timeline__card">

                            <div className="roadmap-timeline__top">

                                <div className="roadmap-timeline__left">

                                    <span className="roadmap-timeline__number">
                                        {index + 1}
                                    </span>

                                    <p className="roadmap-timeline__title">
                                        {step}
                                    </p>

                                </div>

                                <span
                                    className="roadmap-timeline__badge"
                                    data-status={isCurrent ? "current" : "upcoming"}
                                >
                                    {isCurrent ? "Current" : "Upcoming"}
                                </span>

                            </div>

                            {isCurrent && onStartStep && (

                                <button
                                    className="roadmap-timeline__cta"
                                    onClick={() => onStartStep(step)}
                                >
                                    Continue →
                                </button>

                            )}

                        </div>

                    </div>
                );
            })}

        </div>
    );
}
