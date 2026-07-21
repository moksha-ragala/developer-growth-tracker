export default function StatCard({ icon, label, value, color, isText, hint }) {

    const hasValue = value !== null && value !== undefined && value !== "";

    return (
        <div className="stat-card">

            <div className="stat-card__header">

                {icon && (
                    <span className="stat-card__icon">
                        {icon}
                    </span>
                )}

                <span className="stat-card__label">
                    {label}
                </span>

            </div>

            <div
                className="stat-card__value"
                style={{
                    color: color || "inherit",
                    fontSize: isText ? "1.2rem" : "2.1rem",
                    textTransform: isText ? "capitalize" : "none"
                }}
            >
                {hasValue ? value : "—"}
            </div>

            {!hasValue && hint && (
                <p className="stat-card__hint">
                    {hint}
                </p>
            )}

        </div>
    );
}
