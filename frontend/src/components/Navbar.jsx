import {
    motion,
    useScroll,
    useMotionValueEvent
} from "framer-motion";

import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Navbar() {

    const navigate = useNavigate();

    const [scrolled, setScrolled] =
        useState(false);

    const [position, setPosition] =
        useState({
            x: 50,
            y: 50
        });

    const { scrollY } =
        useScroll();

    useMotionValueEvent(
        scrollY,
        "change",
        (latest) => {
            setScrolled(latest > 100);
        }
    );

    const scrollToSection =
        (id) => {

            document
                .getElementById(id)
                ?.scrollIntoView({
                    behavior: "smooth"
                });
        };

    const handleMouseMove =
        (e) => {

            const rect =
                e.currentTarget.getBoundingClientRect();

            setPosition({
                x:
                    ((e.clientX - rect.left)
                        / rect.width) * 100,

                y:
                    ((e.clientY - rect.top)
                        / rect.height) * 100
            });
        };

    return (

        <div
            style={{
                position: "fixed",
                top: "20px",
                left: 0,
                right: 0,
                display: "flex",
                justifyContent: "center",
                zIndex: 9999,
                pointerEvents: "none"
            }}
        >

            <motion.nav

                onMouseMove={
                    handleMouseMove
                }

                animate={{
                    width:
                        scrolled
                            ? "75%"
                            : "92%",

                    y:
                        scrolled
                            ? -5
                            : 0
                }}

                transition={{
                    duration: 0.35
                }}

                style={{

                    pointerEvents:
                        "auto",

                    maxWidth:
                        "1450px",

                    width: "92%",

                    height: "78px",

                    display: "flex",

                    alignItems:
                        "center",

                    justifyContent:
                        "space-between",

                    padding:
                        "0 30px",

                    borderRadius:
                        "30px",

                    overflow:
                        "hidden",

                    background:
                        "rgba(255,255,255,0.05)",

                    backdropFilter:
                        "blur(35px)",

                    WebkitBackdropFilter:
                        "blur(35px)",

                    border:
                        "1px solid rgba(255,255,255,0.08)",

                    boxShadow:
                        "0 8px 40px rgba(0,0,0,0.4)"
                }}
            >

                <div
                    style={{
                        position:
                            "absolute",

                        inset: 0,

                        background:
                            `radial-gradient(
                                circle at
                                ${position.x}% ${position.y}%,
                                rgba(255,255,255,0.18),
                                transparent 35%
                            )`,

                        pointerEvents:
                            "none"
                    }}
                />

                <h3
                    style={{
                        color:
                            "white",

                        fontWeight:
                            700,

                        zIndex: 2
                    }}
                >
                    Developer Growth Tracker
                </h3>

                <div
                    style={{
                        display:
                            "flex",

                        gap: "35px",

                        color:
                            "#A1A1AA",

                        zIndex: 2
                    }}
                >

                    <span
                        style={{
                            cursor:
                                "pointer"
                        }}
                        onClick={() =>
                            scrollToSection(
                                "features"
                            )
                        }
                    >
                        Features
                    </span>

                    <span
                        style={{
                            cursor:
                                "pointer"
                        }}
                        onClick={() =>
                            scrollToSection(
                                "roadmaps"
                            )
                        }
                    >
                        Roadmaps
                    </span>

                    <span
                        style={{
                            cursor:
                                "pointer"
                        }}
                        onClick={() =>
                            scrollToSection(
                                "score"
                            )
                        }
                    >
                        Developer Score
                    </span>

                </div>

                <div
                    style={{
                        display:
                            "flex",

                        gap: "14px",

                        zIndex: 2
                    }}
                >

                    <button
                        onClick={() =>
                            navigate("/login")
                        }
                        style={{
                            background:
                                "transparent",

                            color:
                                "white",

                            border:
                                "1px solid rgba(255,255,255,0.15)",

                            padding:
                                "12px 22px",

                            borderRadius:
                                "999px",

                            cursor:
                                "pointer"
                        }}
                    >
                        Sign In
                    </button>

                    <button
                        onClick={() =>
                            navigate("/register")
                        }
                        style={{
                            background:
                                "linear-gradient(135deg,#8B5CF6,#6366F1)",

                            color:
                                "white",

                            border:
                                "none",

                            padding:
                                "12px 22px",

                            borderRadius:
                                "999px",

                            fontWeight:
                                "700",

                            cursor:
                                "pointer"
                        }}
                    >
                        Start Your Journey
                    </button>

                </div>

            </motion.nav>

        </div>
    );
}

export default Navbar;