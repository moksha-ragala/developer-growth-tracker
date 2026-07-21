import { motion } from "framer-motion";
import { useNavigate } from "react-router-dom";

function CTASection() {

    const navigate = useNavigate();

    return (

        <section
            style={{
                minHeight: "100vh",
                background: "#000",
                color: "white",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                padding: "40px"
            }}
        >

            <motion.div
                initial={{ opacity: 0, y: 40 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true, margin: "-100px" }}
                transition={{ duration: 0.8, ease: [0.16, 1, 0.3, 1] }}
                style={{
                    textAlign: "center",
                    maxWidth: "900px"
                }}
            >

                <h1
                    style={{
                        fontSize: "clamp(3rem, 8vw, 6rem)",
                        fontWeight: 800,
                        marginBottom: "20px",
                        lineHeight: "1.1",
                        letterSpacing: "-0.03em"
                    }}
                >
                    Ready To Become
                    <br />
                    Job Ready?
                </h1>

                <p
                    style={{
                        fontSize: "1.3rem",
                        color: "#A1A1AA",
                        marginBottom: "50px"
                    }}
                >
                    Track your coding journey,
                    discover missing skills,
                    build personalized roadmaps,
                    and measure your growth.
                </p>

                <div
                    style={{
                        display: "flex",
                        gap: "20px",
                        justifyContent: "center",
                        flexWrap: "wrap"
                    }}
                >

                    <motion.button
                        onClick={() => navigate("/register")}
                        whileHover={{ scale: 1.05 }}
                        whileTap={{ scale: 0.97 }}
                        transition={{ duration: 0.2, ease: "easeOut" }}
                        style={{
                            background:
                                "linear-gradient(135deg,#8B5CF6,#6366F1)",
                            color: "white",
                            border: "none",
                            padding: "16px 40px",
                            borderRadius: "50px",
                            fontSize: "1rem",
                            fontWeight: "700",
                            cursor: "pointer"
                        }}
                    >
                        Get Started →
                    </motion.button>

                    <motion.button
                        onClick={() => navigate("/login")}
                        whileHover={{ scale: 1.05, borderColor: "#666" }}
                        whileTap={{ scale: 0.97 }}
                        transition={{ duration: 0.2, ease: "easeOut" }}
                        style={{
                            background: "transparent",
                            color: "white",
                            border: "1px solid #333",
                            padding: "16px 40px",
                            borderRadius: "50px",
                            fontSize: "1rem",
                            fontWeight: "700",
                            cursor: "pointer"
                        }}
                    >
                        Login
                    </motion.button>

                </div>

            </motion.div>

        </section>

    );
}

export default CTASection;