import { motion, useInView, animate } from "framer-motion";
import { useEffect, useRef } from "react";

const RING_RADIUS = 150;
const RING_STROKE = 14;
const RING_SIZE = RING_RADIUS * 2 + RING_STROKE;
const RING_CIRCUMFERENCE = 2 * Math.PI * RING_RADIUS;

function ScoreSection() {

    return (

        <section
        id="score"
            style={{
                minHeight: "120vh",
                background: "#050505",
                color: "white",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                padding: "120px 20px"
            }}
        >

            <div
                style={{
                    width: "100%",
                    maxWidth: "1400px",
                    textAlign: "center"
                }}
            >

                <motion.h1
                    initial={{ opacity: 0, y: 100 }}
                    whileInView={{ opacity: 1, y: 0 }}
                    viewport={{ once: true }}
                    style={{
                        fontSize: "clamp(4rem,10vw,8rem)",
                        fontWeight: 900,
                        lineHeight: 0.9
                    }}
                >
                    Developer
                    <br />
                    Score
                </motion.h1>

                <p
                    style={{
                        color: "#888",
                        fontSize: "1.4rem",
                        marginTop: "25px"
                    }}
                >
                    One score that reflects
                    your complete growth journey.
                </p>

                <div
                    style={{
                        display: "flex",
                        justifyContent: "center",
                        marginTop: "100px"
                    }}
                >

                    <ScoreRing score={94} />

                </div>

                <div
                    style={{
                        display: "grid",
                        gridTemplateColumns:
                            "repeat(auto-fit,minmax(250px,1fr))",
                        gap: "30px",
                        marginTop: "120px"
                    }}
                >

                    <ScoreCard
                        title="GitHub"
                        score={89}
                        color="#22C55E"
                    />

                    <ScoreCard
                        title="LeetCode"
                        score={92}
                        color="#3B82F6"
                    />

                    <ScoreCard
                        title="Projects"
                        score={95}
                        color="#A855F7"
                    />

                    <ScoreCard
                        title="Consistency"
                        score={98}
                        color="#F59E0B"
                    />

                </div>

            </div>

        </section>

    );
}

// the ring's stroke and the number count up together, driven by one
// animate() call — that pairing is the section's signature element
function ScoreRing({ score, max = 100 }) {

    const wrapperRef = useRef(null);
    const circleRef = useRef(null);
    const numberRef = useRef(null);

    const isInView = useInView(wrapperRef, {
        once: true,
        margin: "-100px"
    });

    useEffect(() => {
        if (!isInView) return;

        const controls = animate(0, score, {
            duration: 1.8,
            ease: [0.16, 1, 0.3, 1],
            onUpdate(latest) {
                if (numberRef.current) {
                    numberRef.current.textContent = Math.round(latest);
                }
                if (circleRef.current) {
                    const progress = latest / max;
                    circleRef.current.style.strokeDashoffset =
                        RING_CIRCUMFERENCE * (1 - progress);
                }
            }
        });

        return () => controls.stop();
    }, [isInView, score, max]);

    return (
        <motion.div
            ref={wrapperRef}
            initial={{ scale: 0 }}
            whileInView={{ scale: 1 }}
            viewport={{ once: true }}
            transition={{ duration: 0.8, ease: [0.16, 1, 0.3, 1] }}
            style={{
                position: "relative",
                width: RING_SIZE,
                height: RING_SIZE
            }}
        >

            <svg
                width={RING_SIZE}
                height={RING_SIZE}
                style={{ transform: "rotate(-90deg)" }}
            >

                <circle
                    cx={RING_SIZE / 2}
                    cy={RING_SIZE / 2}
                    r={RING_RADIUS}
                    stroke="rgba(255,255,255,0.08)"
                    strokeWidth={RING_STROKE}
                    fill="none"
                />

                <circle
                    ref={circleRef}
                    cx={RING_SIZE / 2}
                    cy={RING_SIZE / 2}
                    r={RING_RADIUS}
                    stroke="#22C55E"
                    strokeWidth={RING_STROKE}
                    strokeLinecap="round"
                    fill="none"
                    strokeDasharray={RING_CIRCUMFERENCE}
                    strokeDashoffset={RING_CIRCUMFERENCE}
                    style={{
                        filter: "drop-shadow(0 0 14px rgba(34,197,94,0.6))"
                    }}
                />

            </svg>

            <div
                style={{
                    position: "absolute",
                    inset: 0,
                    display: "flex",
                    flexDirection: "column",
                    justifyContent: "center",
                    alignItems: "center"
                }}
            >

                <h2
                    style={{
                        fontSize: "6rem",
                        color: "#22C55E",
                        fontWeight: 800,
                        margin: 0,
                        fontVariantNumeric: "tabular-nums"
                    }}
                >
                    <span ref={numberRef}>0</span>
                </h2>

                <p style={{ color: "#AAA", marginTop: "4px" }}>
                    Overall Score
                </p>

            </div>

        </motion.div>
    );
}

function ScoreCard({ title, score, color }) {

    const wrapperRef = useRef(null);
    const numberRef = useRef(null);

    const isInView = useInView(wrapperRef, {
        once: true,
        margin: "-80px"
    });

    useEffect(() => {
        if (!isInView) return;

        const controls = animate(0, score, {
            duration: 1.4,
            ease: [0.16, 1, 0.3, 1],
            onUpdate(latest) {
                if (numberRef.current) {
                    numberRef.current.textContent = Math.round(latest);
                }
            }
        });

        return () => controls.stop();
    }, [isInView, score]);

    return (

        <motion.div
            ref={wrapperRef}
            initial={{ opacity: 0, y: 50 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true }}
            whileHover={{ y: -10, scale: 1.03 }}
            style={{
                background: "rgba(255,255,255,0.05)",
                border: "1px solid rgba(255,255,255,0.1)",
                backdropFilter: "blur(20px)",
                borderRadius: "24px",
                padding: "40px"
            }}
        >

            <h3 style={{ fontSize: "1.5rem" }}>
                {title}
            </h3>

            <h2
                style={{
                    marginTop: "20px",
                    fontSize: "4rem",
                    color,
                    fontVariantNumeric: "tabular-nums"
                }}
            >
                <span ref={numberRef}>0</span>
            </h2>

        </motion.div>

    );
}

export default ScoreSection;