export default function SkillCard({ skillCoverage, missingSkills, onSkillClick }) {

    const skills = missingSkills || [];

    return (
        <div className="skill-card">

            <div className="skill-card__header">

                <h2>Missing Skills</h2>

                <span className="skill-card__count">
                    {skills.length} skills
                </span>

            </div>

            {skillCoverage !== null && skillCoverage !== undefined && (

                <div className="skill-card__coverage">

                    <div className="skill-card__coverage-bar">

                        <div
                            className="skill-card__coverage-fill"
                            style={{ width: `${skillCoverage}%` }}
                        />

                    </div>

                    <span className="skill-card__coverage-label">
                        {skillCoverage}% covered
                    </span>

                </div>
            )}

            {skills.length === 0 ? (

                <p className="skill-card__empty">
                    No missing skills recorded.
                </p>

            ) : (

                <div className="skill-card__chips">

                    {skills.map((skill) => (

                        <span
                            key={skill}
                            className="skill-card__chip"
                            onClick={() => onSkillClick && onSkillClick(skill)}
                        >
                            {skill}
                        </span>

                    ))}

                </div>
            )}

        </div>
    );
}
