import {
motion,
useScroll,
useTransform
} from "framer-motion";

import {
useRef,
useEffect,
useState
} from "react";

function LeetcodeSection() {


const ref = useRef(null);

const { scrollYProgress } =
    useScroll({
        target: ref,
        offset: [
            "start end",
            "end center"
        ]
    });

const opacity =
    useTransform(
        scrollYProgress,
        [0, 0.3],
        [0, 1]
    );

const scale =
    useTransform(
        scrollYProgress,
        [0, 0.4],
        [0.7, 1]
    );

const [problemsSolved,
    setProblemsSolved] = useState(0);

const [streak,
    setStreak] = useState(0);

useEffect(() => {

    let problems = 0;
    let currentStreak = 0;

    const interval =
        setInterval(() => {

            problems += 10;

            currentStreak += 3;

            if (problems <= 1200) {
                setProblemsSolved(
                    problems
                );
            }

            if (currentStreak <= 365) {
                setStreak(
                    currentStreak
                );
            }

            if (
                problems >= 1200 &&
                currentStreak >= 365
            ) {
                clearInterval(interval);
            }

        }, 20);

    return () =>
        clearInterval(interval);

}, []);

const heatmap =
    Array.from(
        { length: 8 },
        () =>
            Array.from(
                { length: 40 },
                () =>
                    Math.random() > 0.25
            )
    );

return (

    <section
        ref={ref}
        style={{
            minHeight: "150vh",
            background: "#000",
            color: "white",
            display: "flex",
            justifyContent: "center",
            alignItems: "center",
            padding: "120px 20px"
        }}
    >

        <motion.div
            style={{
                opacity,
                scale,
                width: "100%",
                maxWidth: "1600px",
                textAlign: "center"
            }}
        >

            <h1
                style={{
                    fontSize:
                        "clamp(4rem,10vw,9rem)",
                    fontWeight: 900,
                    lineHeight: 0.9,
                    letterSpacing: "-4px"
                }}
            >
                Master
                <br />
                LeetCode
            </h1>

            <p
                style={{
                    color: "#888",
                    fontSize: "1.5rem",
                    marginTop: "25px"
                }}
            >
                Track every problem.
                Measure every streak.
                Visualize every milestone.
            </p>

            <div
                style={{
                    display: "flex",
                    justifyContent: "center",
                    gap: "150px",
                    flexWrap: "wrap",
                    marginTop: "120px"
                }}
            >

                <div>

                    <h2
                        style={{
                            fontSize:
                                "clamp(5rem,10vw,9rem)",
                            color: "#22C55E",
                            fontWeight: 900
                        }}
                    >
                        {problemsSolved}+
                    </h2>

                    <p
                        style={{
                            color: "#AAA",
                            fontSize: "1.3rem"
                        }}
                    >
                        Problems Solved
                    </p>

                </div>

                <div>

                    <h2
                        style={{
                            fontSize:
                                "clamp(5rem,10vw,9rem)",
                            color: "#22C55E",
                            fontWeight: 900
                        }}
                    >
                        {streak}+
                    </h2>

                    <p
                        style={{
                            color: "#AAA",
                            fontSize: "1.3rem"
                        }}
                    >
                        Day Streak
                    </p>

                </div>

            </div>

            <div
                style={{
                    marginTop: "120px",
                    overflowX: "auto"
                }}
            >

                <div
                    style={{
                        display: "grid",
                        gridTemplateColumns:
                            "repeat(40,24px)",
                        gap: "6px",
                        justifyContent:
                            "center"
                    }}
                >

                    {heatmap.flat().map(
                        (
                            cell,
                            index
                        ) => (

                            <motion.div
                                key={index}

                                initial={{
                                    scale: 0
                                }}

                                whileInView={{
                                    scale: 1
                                }}

                                transition={{
                                    delay:
                                        index *
                                        0.005
                                }}

                                style={{
                                    width: "24px",
                                    height: "24px",
                                    borderRadius:
                                        "5px",
                                    background:
                                        cell
                                            ? "#22C55E"
                                            : "#161616",
                                    boxShadow:
                                        cell
                                            ? "0 0 10px rgba(34,197,94,0.6)"
                                            : "none"
                                }}
                            />

                        )
                    )}

                </div>

            </div>

            <div
                style={{
                    marginTop: "120px"
                }}
            >

                <h2
                    style={{
                        fontSize:
                            "clamp(3rem,6vw,5rem)",
                        fontWeight: 900
                    }}
                >
                    Growth Over Time
                </h2>

                <div
                    style={{
                        marginTop: "60px",
                        display: "flex",
                        justifyContent: "center",
                        alignItems: "center",
                        gap: "30px",
                        flexWrap: "wrap"
                    }}
                >

                    <motion.div
                        initial={{
                            scale: 0
                        }}
                        whileInView={{
                            scale: 1
                        }}
                        transition={{
                            delay: 0.2
                        }}
                        style={{
                            fontSize: "2rem",
                            color: "#666"
                        }}
                    >
                        2023
                    </motion.div>

                    <motion.div
                        initial={{
                            width: 0
                        }}
                        whileInView={{
                            width: 120
                        }}
                        transition={{
                            delay: 0.5
                        }}
                        style={{
                            height: "4px",
                            background:
                                "#22C55E"
                        }}
                    />

                    <motion.div
                        initial={{
                            scale: 0
                        }}
                        whileInView={{
                            scale: 1
                        }}
                        transition={{
                            delay: 0.9
                        }}
                        style={{
                            fontSize: "2rem",
                            color: "#999"
                        }}
                    >
                        2024
                    </motion.div>

                    <motion.div
                        initial={{
                            width: 0
                        }}
                        whileInView={{
                            width: 120
                        }}
                        transition={{
                            delay: 1.2
                        }}
                        style={{
                            height: "4px",
                            background:
                                "#22C55E"
                        }}
                    />

                    <motion.div
                        initial={{
                            scale: 0
                        }}
                        whileInView={{
                            scale: 1
                        }}
                        transition={{
                            delay: 1.6
                        }}
                        style={{
                            fontSize: "2rem",
                            color: "#22C55E"
                        }}
                    >
                        2025
                    </motion.div>

                </div>

            </div>

        </motion.div>

    </section>

);


}

export default LeetcodeSection;
