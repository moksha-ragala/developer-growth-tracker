import {
    motion,
    useScroll,
    useTransform
} from "framer-motion";

import { useRef } from "react";

function SkillGapSection() {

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
        useTransform(
            scrollYProgress,
            [0, 1],
            [0, 1]
        );

    const scale =
        useTransform(
            scrollYProgress,
            [0, 1],
            [0.8, 1]
        );

    const skills = [
        {
            name: "Java",
            status: "Mastered",
            color: "#22C55E"
        },
        {
            name: "Spring Boot",
            status: "Mastered",
            color: "#22C55E"
        },
        {
            name: "MySQL",
            status: "Mastered",
            color: "#22C55E"
        },
        {
            name: "Docker",
            status: "Missing",
            color: "#EF4444"
        },
        {
            name: "AWS",
            status: "Missing",
            color: "#EF4444"
        },
        {
            name: "Kafka",
            status: "Missing",
            color: "#EF4444"
        }
    ];

    return (

        <section
            ref={ref}
            style={{
                minHeight: "120vh",
                background: "#050505",
                color: "white",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                padding: "100px 20px"
            }}
        >

            <motion.div
                style={{
                    opacity,
                    scale,
                    width: "100%",
                    maxWidth: "1400px"
                }}
            >

                <div
                    style={{
                        textAlign: "center",
                        marginBottom: "100px"
                    }}
                >

                    <h1
                        style={{
                            fontSize:
                                "clamp(4rem,10vw,8rem)",
                            fontWeight: 900,
                            lineHeight: 0.9
                        }}
                    >
                        Discover
                        <br />
                        Skill Gaps
                    </h1>

                    <p
                        style={{
                            marginTop: "25px",
                            fontSize: "1.4rem",
                            color: "#888"
                        }}
                    >
                        Find what's missing.
                        Build a roadmap.
                        Get hired faster.
                    </p>

                </div>

                <div
                    style={{
                        display: "grid",
                        gridTemplateColumns:
                            "repeat(auto-fit,minmax(280px,1fr))",
                        gap: "30px"
                    }}
                >

                    {skills.map(
                        (skill,index) => (

                            <motion.div
                                key={index}

                                initial={{
                                    opacity: 0,
                                    y: 80
                                }}

                                whileInView={{
                                    opacity: 1,
                                    y: 0
                                }}

                                viewport={{
                                    once: true
                                }}

                                transition={{
                                    delay:
                                        index * 0.15
                                }}

                                whileHover={{
                                    y: -10,
                                    scale: 1.03
                                }}

                                style={{
                                    background:
                                        "rgba(255,255,255,0.04)",

                                    border:
                                        "1px solid rgba(255,255,255,0.08)",

                                    borderRadius: "24px",

                                    padding: "40px",

                                    backdropFilter:
                                        "blur(20px)",

                                    boxShadow:
                                        `0 0 30px ${skill.color}25`
                                }}
                            >

                                <h2
                                    style={{
                                        fontSize: "2rem",
                                        marginBottom: "15px"
                                    }}
                                >
                                    {skill.name}
                                </h2>

                                <div
                                    style={{
                                        display: "inline-block",

                                        padding:
                                            "8px 16px",

                                        borderRadius:
                                            "30px",

                                        background:
                                            skill.color,

                                        color: "white",

                                        fontWeight: 700
                                    }}
                                >
                                    {skill.status}
                                </div>

                            </motion.div>

                        )
                    )}

                </div>

                <motion.div
                    initial={{
                        opacity: 0
                    }}
                    whileInView={{
                        opacity: 1
                    }}
                    transition={{
                        delay: 1
                    }}
                    style={{
                        textAlign: "center",
                        marginTop: "100px"
                    }}
                >

                    <h2
                        style={{
                            fontSize:
                                "clamp(2rem,5vw,4rem)"
                        }}
                    >
                        AI Detects Missing Skills
                    </h2>

                    <p
                        style={{
                            marginTop: "20px",
                            color: "#888",
                            fontSize: "1.2rem"
                        }}
                    >
                        Personalized recommendations
                        based on your target role.
                    </p>

                </motion.div>

            </motion.div>

        </section>

    );
}

export default SkillGapSection;