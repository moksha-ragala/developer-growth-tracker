import {
motion,
useScroll,
useTransform
} from "framer-motion";

import { useRef } from "react";

import {
useNavigate
} from "react-router-dom";

function HeroSection() {


const navigate =
    useNavigate();

const ref = useRef(null);

const { scrollYProgress } =
    useScroll({
        target: ref,
        offset: [
            "start start",
            "end start"
        ]
    });

const scale =
    useTransform(
        scrollYProgress,
        [0, 1],
        [1, 0.55]
    );

const opacity =
    useTransform(
        scrollYProgress,
        [0, 0.7],
        [1, 0]
    );

return (

    <section
        ref={ref}
        style={{
            height: "150vh",
            background: "#000",
            position: "relative"
        }}
    >

        

        <div
            style={{
                position: "sticky",
                top: 0,
                height: "100vh",
                display: "flex",
                justifyContent: "center",
                alignItems: "center"
            }}
        >

            <motion.div
                style={{
                    scale,
                    opacity,
                    textAlign:
                        "center",
                    color:
                        "white"
                }}
            >

                <h1
                    style={{
                        fontSize:
                            "clamp(4rem,10vw,9rem)",

                        fontWeight:
                            900,

                        lineHeight:
                            0.9,

                        letterSpacing:
                            "-5px"
                    }}
                >
                    Developer
                    <br />
                    Growth Tracker
                </h1>

                <p
                    style={{
                        marginTop:
                            "25px",

                        color:
                            "#888",

                        fontSize:
                            "1.4rem"
                    }}
                >
                    Track. Improve.
                    Get Hired.
                </p>

                <div
                    style={{
                        marginTop:
                            "50px",

                        display:
                            "flex",

                        justifyContent:
                            "center",

                        gap:
                            "20px",

                        flexWrap:
                            "wrap"
                    }}
                >

                    <button
                        onClick={() =>
                            navigate(
                                "/register"
                            )
                        }
                        style={{
                            background:
                                "linear-gradient(135deg,#8B5CF6,#6366F1)",

                            color:
                                "white",

                            border:
                                "none",

                            padding:
                                "16px 40px",

                            borderRadius:
                                "50px",

                            fontWeight:
                                "700",

                            cursor:
                                "pointer"
                        }}
                    >
                        Start Your Journey
                    </button>

                    <button
                        onClick={() =>
                            navigate(
                                "/login"
                            )
                        }
                        style={{
                            background:
                                "transparent",

                            color:
                                "white",

                            border:
                                "1px solid rgba(255,255,255,0.15)",

                            padding:
                                "16px 40px",

                            borderRadius:
                                "50px",

                            cursor:
                                "pointer"
                        }}
                    >
                        Sign In
                    </button>

                </div>

            </motion.div>

        </div>

    </section>

);


}

export default HeroSection;
