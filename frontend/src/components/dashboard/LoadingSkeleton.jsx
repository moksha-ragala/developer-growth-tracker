export function SkeletonLine({ width = "100%", height = 14 }) {

    return (
        <div
            className="skeleton-line"
            style={{ width, height }}
        />
    );
}

export function SkeletonCard() {

    return (
        <div className="skeleton-card">

            <SkeletonLine width="40%" height={12} />

            <SkeletonLine width="60%" height={28} />

            <SkeletonLine width="80%" height={12} />

        </div>
    );
}

export default function LoadingSkeleton() {

    return (
        <div className="dashboard-page">

            <SkeletonLine width="240px" height={28} />

            <div className="skeleton-grid">

                <SkeletonCard />
                <SkeletonCard />
                <SkeletonCard />

            </div>

        </div>
    );
}
