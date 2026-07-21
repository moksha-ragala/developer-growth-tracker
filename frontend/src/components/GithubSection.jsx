import { motion, useScroll, useTransform } from "framer-motion";
import { useRef } from "react";
import AnimatedCounter from "./AnimatedCounter";

function GithubSection() {

    const ref = useRef(null);

    const { scrollYProgress } =
        useScroll({
            target: ref,
            offset: [
                "start end",
                "center center"
            ]
        });

    const opacity =
        useTransform(scrollYProgress, [0, 1], [0, 1]);

    const scale =
        useTransform(scrollYProgress, [0, 1], [0.7, 1]);

    const y =
        useTransform(scrollYProgress, [0, 1], [60, 0]);

    return (

        <section
        id="features"
            ref={ref}
            style={{
                minHeight: "100vh",
                background: "#000",
                display: "flex",
                flexDirection: "column",
                justifyContent: "center",
                alignItems: "center",
                padding: "100px 24px",
                gap: "90px"
            }}
        >

            <motion.div
                style={{
                    opacity,
                    scale,
                    y,
                    textAlign: "center",
                    color: "white"
                }}
            >

                <h1
                    style={{
                        fontSize: "clamp(3rem, 8vw, 7rem)",
                        fontWeight: 900,
                        letterSpacing: "-0.03em",
                        lineHeight: 1.05
                    }}
                >
                    Track GitHub
                    <br />
                    Progress
                </h1>

                <p
                    style={{
                        color: "#888",
                        marginTop: "20px",
                        fontSize: "1.2rem"
                    }}
                >
                    Repositories, commits,
                    contributions and activity.
                </p>

            </motion.div>

            {/* stats reveal slightly after the headline settles, not on its own scroll math */}
            <motion.div
                initial={{ opacity: 0, y: 40 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true, margin: "-100px" }}
                transition={{
                    duration: 0.8,
                    delay: 0.15,
                    ease: [0.16, 1, 0.3, 1]
                }}
                style={{
                    display: "flex",
                    gap: "80px",
                    flexWrap: "wrap",
                    justifyContent: "center"
                }}
            >

                <AnimatedCounter
                    value={12450}
                    suffix="+"
                    label="Repositories Tracked"
                    color="#22C55E"
                />

                <AnimatedCounter
                    value={850}
                    suffix="K+"
                    label="Commits Analyzed"
                    color="#3B82F6"
                />

            </motion.div>

        </section>

    );

}

export default GithubSection;