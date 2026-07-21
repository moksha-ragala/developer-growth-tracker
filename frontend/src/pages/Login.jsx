import { useAuth } from "../hooks/useAuth";
import {
    Box,
    Card,
    CardContent,
    TextField,
    Typography,
    InputAdornment,
    IconButton
} from "@mui/material";

import {
    Visibility,
    VisibilityOff,
    Email,
    Lock
} from "@mui/icons-material";

import { motion, AnimatePresence } from "framer-motion";
import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../services/api";

// shared dark-theme overrides for MUI's default light TextField styling
const fieldStyles = {
    mb: 3,
    "& .MuiOutlinedInput-root": {
        color: "white",
        borderRadius: "14px",
        background: "rgba(255,255,255,0.03)",
        "& fieldset": {
            borderColor: "rgba(255,255,255,0.12)"
        },
        "&:hover fieldset": {
            borderColor: "rgba(255,255,255,0.25)"
        },
        "&.Mui-focused fieldset": {
            borderColor: "#8B5CF6"
        }
    },
    "& .MuiInputLabel-root": {
        color: "#9CA3AF"
    },
    "& .MuiInputLabel-root.Mui-focused": {
        color: "#8B5CF6"
    },
    "& .MuiSvgIcon-root": {
        color: "#9CA3AF"
    }
};

function Login() {

    const navigate = useNavigate();
    const { login } = useAuth();

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [showPassword, setShowPassword] = useState(false);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleLogin = async (e) => {

        e.preventDefault();
        setError("");
        setLoading(true);

        try {

            await api.post("/api/auth/login", {
                email,
                password
            });

            login(email);

            navigate("/dashboard");


        } catch (err) {

            setError("Invalid email or password.");

        } finally {

            setLoading(false);
        }
    };

    return (

        <Box
            sx={{
                minHeight: "100vh",
                position: "relative",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                background: "#000",
                overflow: "hidden",
                p: 2
            }}
        >

            {/* ambient glow — same visual language as the score ring / roadmap
                node / heatmap-cell glow on the landing page */}
            <Box
                sx={{
                    position: "absolute",
                    width: 500,
                    height: 500,
                    borderRadius: "50%",
                    background: "#8B5CF6",
                    opacity: 0.18,
                    filter: "blur(140px)",
                    top: "-12%",
                    left: "-12%"
                }}
            />

            <Box
                sx={{
                    position: "absolute",
                    width: 500,
                    height: 500,
                    borderRadius: "50%",
                    background: "#22C55E",
                    opacity: 0.12,
                    filter: "blur(160px)",
                    bottom: "-15%",
                    right: "-10%"
                }}
            />

            <motion.div
                initial={{ opacity: 0, y: 40, scale: 0.97 }}
                animate={{ opacity: 1, y: 0, scale: 1 }}
                transition={{ duration: 0.7, ease: [0.16, 1, 0.3, 1] }}
                style={{ position: "relative", width: "100%", maxWidth: 420 }}
            >

                <Card
                    sx={{
                        borderRadius: 5,
                        backdropFilter: "blur(24px)",
                        background: "rgba(255,255,255,0.04)",
                        border: "1px solid rgba(255,255,255,0.08)",
                        boxShadow: "0 20px 60px rgba(0,0,0,0.5)"
                    }}
                >

                    <CardContent sx={{ p: 5 }}>

                        <Typography
                            align="center"
                            sx={{
                                color: "#A78BFA",
                                fontSize: "0.75rem",
                                fontWeight: 700,
                                letterSpacing: "0.15em",
                                textTransform: "uppercase",
                                mb: 2
                            }}
                        >
                            Developer Growth Tracker
                        </Typography>

                        <Typography
                            align="center"
                            sx={{
                                color: "white",
                                fontWeight: 900,
                                fontSize: "2.2rem",
                                letterSpacing: "-0.02em",
                                lineHeight: 1.1,
                                mb: 1
                            }}
                        >
                            Welcome Back
                        </Typography>

                        <Typography
                            align="center"
                            sx={{ color: "#9CA3AF", mb: 5 }}
                        >
                            Track. Improve. Get Hired.
                        </Typography>

                        <form onSubmit={handleLogin}>

                            <TextField
                                fullWidth
                                label="Email"
                                variant="outlined"
                                value={email}
                                onChange={(e) => setEmail(e.target.value)}
                                sx={fieldStyles}
                                InputProps={{
                                    startAdornment: (
                                        <InputAdornment position="start">
                                            <Email fontSize="small" />
                                        </InputAdornment>
                                    )
                                }}
                            />

                            <TextField
                                fullWidth
                                type={showPassword ? "text" : "password"}
                                label="Password"
                                value={password}
                                onChange={(e) => setPassword(e.target.value)}
                                sx={fieldStyles}
                                InputProps={{
                                    startAdornment: (
                                        <InputAdornment position="start">
                                            <Lock fontSize="small" />
                                        </InputAdornment>
                                    ),
                                    endAdornment: (
                                        <InputAdornment position="end">
                                            <IconButton
                                                onClick={() => setShowPassword(!showPassword)}
                                                edge="end"
                                            >
                                                {showPassword ? (
                                                    <VisibilityOff fontSize="small" sx={{ color: "#9CA3AF" }} />
                                                ) : (
                                                    <Visibility fontSize="small" sx={{ color: "#9CA3AF" }} />
                                                )}
                                            </IconButton>
                                        </InputAdornment>
                                    )
                                }}
                            />

                            <AnimatePresence>
                                {error && (
                                    <motion.div
                                        initial={{ opacity: 0, height: 0 }}
                                        animate={{ opacity: 1, height: "auto" }}
                                        exit={{ opacity: 0, height: 0 }}
                                        style={{ overflow: "hidden" }}
                                    >
                                        <Typography
                                            sx={{
                                                color: "#F87171",
                                                fontSize: "0.9rem",
                                                mb: 2,
                                                textAlign: "center"
                                            }}
                                        >
                                            {error}
                                        </Typography>
                                    </motion.div>
                                )}
                            </AnimatePresence>

                            <motion.button
                                type="submit"
                                disabled={loading}
                                whileHover={{ scale: loading ? 1 : 1.02 }}
                                whileTap={{ scale: loading ? 1 : 0.97 }}
                                transition={{ duration: 0.2, ease: "easeOut" }}
                                style={{
                                    width: "100%",
                                    border: "none",
                                    borderRadius: "14px",
                                    padding: "14px",
                                    fontSize: "1rem",
                                    fontWeight: 700,
                                    color: "white",
                                    cursor: loading ? "default" : "pointer",
                                    background: "linear-gradient(90deg,#6366F1,#8B5CF6)",
                                    opacity: loading ? 0.7 : 1
                                }}
                            >
                                {loading ? "Signing In..." : "Login"}
                            </motion.button>

                        </form>

                        <Typography
                            align="center"
                            sx={{ mt: 4, color: "#71717A" }}
                        >
                            New User?{" "}
                            <Link
                                to="/register"
                                style={{
                                    color: "#A78BFA",
                                    textDecoration: "none",
                                    fontWeight: 600
                                }}
                            >
                                Create Account
                            </Link>
                        </Typography>

                    </CardContent>

                </Card>

            </motion.div>

        </Box>
    );
}

export default Login;