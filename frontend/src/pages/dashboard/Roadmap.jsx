import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import RoadmapTimeline from "../../components/dashboard/RoadmapTimeline";
import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";

import "../../styles/roadmap.css";

export default function Roadmap() {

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

    const r = data.roadmap;

    if (!r) {

        return (
            <div className="dashboard-page">
                <p>Roadmap not available for this account.</p>
            </div>
        );
    }

    return (
        <div className="dashboard-page">

            <h1>Learning Roadmap</h1>

            <p className="page-subtitle">
                Your path to {r.targetRole || "your target role"}.
            </p>

            <p className="roadmap-levels">
                {r.currentLevel || "—"} → {r.nextLevel || "—"}
            </p>

            <RoadmapTimeline
                steps={r.roadmap}
                onStartStep={(step) => console.log("start step:", step)}
            />

        </div>
    );
}
