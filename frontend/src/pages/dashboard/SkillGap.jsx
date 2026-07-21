import { useDeveloperData } from "../../hooks/useDeveloperData";
import { useAuth } from "../../hooks/useAuth";

import SkillCard from "../../components/dashboard/SkillCard";
import LoadingSkeleton from "../../components/dashboard/LoadingSkeleton";

import "../../styles/skillgap.css";

export default function SkillGap() {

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

    const a = data.assessment;

    if (!a) {

        return (
            <div className="dashboard-page">
                <p>Assessment not available for this account.</p>
            </div>
        );
    }

    return (
        <div className="dashboard-page">

            <h1>Skill Gap</h1>

            <p className="page-subtitle">
                What's missing for {a.targetRole || "your target role"}.
            </p>

            <div className="skillgap-grid">

                <SkillCard
                    skillCoverage={a.skillCoverage}
                    missingSkills={a.missingSkills}
                />

                <div className="skillgap-side">

                    <div className="skillgap-level-card">

                        <span>{a.level || "—"}</span>

                        <span className="skillgap-level-card__arrow">
                            → {a.nextLevel || "—"}
                        </span>

                        <p>{a.developerType}</p>

                    </div>

                </div>

            </div>

        </div>
    );
}
