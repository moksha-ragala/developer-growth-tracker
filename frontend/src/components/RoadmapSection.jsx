import { motion, useScroll } from "framer-motion";
import { useRef } from "react";

// "done" mirrors what SkillGapSection already calls Mastered (Java, Spring
// Boot); "upcoming" mirrors what it calls Missing (Docker, AWS). Job Ready
// gets its own status since it's the destination, not a skill.
const STEPS = [
    { title: "Java Fundamentals", status: "done" },
    { title: "Spring Boot", status: "done" },
    { title: "REST APIs", status: "done" },
    { title: "Docker", status: "upcoming" },
    { title: "AWS", status: "upcoming" },
    { title: "System Design", status: "upcoming" },
    { title: "Job Ready", status: "goal" }
];

const STATUS_META = {
    done: { color: "#22C55E", label: "Completed" },
    upcoming: { color: "#71717A", label: "Next up" },
    goal: { color: "#F59E0B", label: "Goal" }
};

function RoadmapSection() {

    const trackRef = useRef(null);

    const { scrollYProgress } = useScroll({
        target: trackRef,
        offset: ["start center", "end center"]
    });

    return (

        <section
        id="roadmaps"
            style={{
                minHeight: "130vh",
                background: "#000",
                color: "white",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                padding: "120px 20px"
            }}
        >

            <div style={{ width: "100%", maxWidth: "1100px" }}>

                <div
                    style={{
                        textAlign: "center",
                        marginBottom: "140px"
                    }}
                >

                    <h1
                        style={{
                            fontSize: "clamp(4rem,10vw,8rem)",
                            fontWeight: 900,
                            lineHeight: 0.9
                        }}
                    >
                        Personalized
                        <br />
                        Roadmaps
                    </h1>

                    <p
                        style={{
                            color: "#888",
                            fontSize: "1.4rem",
                            marginTop: "25px"
                        }}
                    >
                        Follow a clear path from beginner
                        to industry-ready developer.
                    </p>

                </div>

                <div ref={trackRef} style={{ position: "relative" }}>

                    {/* full-height background track */}
                    <div
                        style={{
                            position: "absolute",
                            left: "50%",
                            top: 0,
                            bottom: 0,
                            width: "3px",
                            transform: "translateX(-50%)",
                            background: "rgba(255,255,255,0.08)",
                            borderRadius: "10px"
                        }}
                    />

                    {/* fills top-down as you scroll through the list — one
                        continuous line instead of a segment per row */}
                    <motion.div
                        style={{
                            position: "absolute",
                            left: "50%",
                            top: 0,
                            width: "3px",
                            height: "100%",
                            transform: "translateX(-50%)",
                            transformOrigin: "top",
                            scaleY: scrollYProgress,
                            background: "linear-gradient(180deg,#22C55E,#F59E0B)",
                            borderRadius: "10px"
                        }}
                    />

                    {STEPS.map((step, index) => (
                        <RoadmapRow
                            key={step.title}
                            step={step}
                            alignLeft={index % 2 === 0}
                            isLast={index === STEPS.length - 1}
                        />
                    ))}

                </div>

            </div>

        </section>

    );
}

function RoadmapRow({ step, alignLeft, isLast }) {

    const meta = STATUS_META[step.status];

    return (
        <div
            style={{
                display: "grid",
                gridTemplateColumns: "1fr auto 1fr",
                alignItems: "center",
                marginBottom: isLast ? 0 : "60px"
            }}
        >

            <motion.div
                initial={{ opacity: 0, x: alignLeft ? -60 : 60 }}
                whileInView={{ opacity: 1, x: 0 }}
                viewport={{ once: true, margin: "-80px" }}
                transition={{ duration: 0.7, ease: [0.16, 1, 0.3, 1] }}
                style={{
                    gridColumn: alignLeft ? 1 : 3,
                    justifySelf: alignLeft ? "end" : "start",
                    textAlign: alignLeft ? "right" : "left"
                }}
            >
                <RoadmapCard step={step} meta={meta} />
            </motion.div>

            <motion.div
                initial={{ scale: 0 }}
                whileInView={{ scale: 1 }}
                viewport={{ once: true, margin: "-80px" }}
                transition={{ duration: 0.5, ease: [0.16, 1, 0.3, 1] }}
                style={{
                    gridColumn: 2,
                    width: step.status === "goal" ? "28px" : "20px",
                    height: step.status === "goal" ? "28px" : "20px",
                    borderRadius: "50%",
                    background:
                        step.status === "upcoming" ? "#000" : meta.color,
                    border: `3px solid ${meta.color}`,
                    boxShadow:
                        step.status === "upcoming"
                            ? "none"
                            : `0 0 16px ${meta.color}`
                }}
            />

        </div>
    );
}

function RoadmapCard({ step, meta }) {

    const isGoal = step.status === "goal";

    return (
        <div
            style={{
                display: "inline-block",
                background: isGoal
                    ? "rgba(245,158,11,0.08)"
                    : "rgba(255,255,255,0.05)",
                border: `1px solid ${
                    isGoal ? "rgba(245,158,11,0.4)" : "rgba(255,255,255,0.1)"
                }`,
                backdropFilter: "blur(20px)",
                padding: "24px 32px",
                borderRadius: "20px",
                minWidth: "260px"
            }}
        >

            <p
                style={{
                    fontSize: "0.8rem",
                    fontWeight: 700,
                    letterSpacing: "0.08em",
                    textTransform: "uppercase",
                    color: meta.color,
                    margin: 0,
                    marginBottom: "8px"
                }}
            >
                {meta.label}
            </p>

            <h3
                style={{
                    fontSize: isGoal ? "1.8rem" : "1.3rem",
                    fontWeight: 700,
                    margin: 0
                }}
            >
                {step.title}
            </h3>

        </div>
    );
}

export default RoadmapSection;