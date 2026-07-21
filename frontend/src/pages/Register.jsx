
import {
    Box,
    Card,
    CardContent,
    TextField,
    Typography,
    InputAdornment,
    IconButton,
    MenuItem
} from "@mui/material";

import {
    Visibility,
    VisibilityOff,
    Person,
    Email,
    Lock,
    Code,
    CheckCircle,
    Cancel,
    Autorenew
} from "@mui/icons-material";

import { motion } from "framer-motion";
import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import Chip from "@mui/material/Chip";

import api from "../services/api";

import {
    validateGithub,
    validateLeetcode,
    validateCodeforces
} from "../services/validationService";

function Register() {

    const navigate = useNavigate();

    const [step, setStep] = useState(1);

    const [showPassword, setShowPassword] =
        useState(false);

    const [form, setForm] = useState({

        name: "",
        email: "",
        password: "",
        targetRole: "",
        githubUsername: "",
        leetcodeUsername: "",
        codeforcesHandle: ""

    });

    const [validation, setValidation] = useState({

        githubUsername: null,
        leetcodeUsername: null,
        codeforcesHandle: null

    });

    const [checking, setChecking] = useState({

        githubUsername: false,
        leetcodeUsername: false,
        codeforcesHandle: false

    });

    const handleChange = (e) => {

        setForm({

            ...form,

            [e.target.name]: e.target.value

        });

    };
    const renderValidationChip = (field) => {

    if (checking[field]) {

        return (
            <Chip
                label="Checking..."
                size="small"
                color="primary"
                variant="outlined"
            />
        );

    }

    if (validation[field] === true) {

        return (
            <Chip
                label="Verified"
                size="small"
                color="success"
            />
        );

    }

    if (validation[field] === false) {

        return (
            <Chip
                label="Invalid"
                size="small"
                color="error"
            />
        );

    }

    return null;

};

    const validatePlatform = async (field) => {

        const value = form[field];

        if (!value.trim()) {

            setValidation(prev => ({
                ...prev,
                [field]: null
            }));

            return;

        }

        setChecking(prev => ({
            ...prev,
            [field]: true
        }));

        try {

            let valid = false;

            switch (field) {

                case "githubUsername":

                    valid =
                        await validateGithub(value);

                    break;

                case "leetcodeUsername":

                    valid =
                        await validateLeetcode(value);

                    break;

                case "codeforcesHandle":

                    valid =
                        await validateCodeforces(value);

                    break;

                default:

                    break;

            }

            setValidation(prev => ({

                ...prev,

                [field]: valid

            }));

        }

        catch {

            setValidation(prev => ({

                ...prev,

                [field]: false

            }));

        }

        finally {

            setChecking(prev => ({

                ...prev,

                [field]: false

            }));

        }

    };

    const renderStatus = (field) => {

        if (checking[field]) {

            return (

                <Autorenew
                    sx={{
                        color: "#8B5CF6",
                        animation:
                            "spin 1s linear infinite"
                    }}
                />

            );

        }

        if (validation[field] === true) {

            return (

                <CheckCircle
                    sx={{
                        color: "#22C55E"
                    }}
                />

            );

        }

        if (validation[field] === false) {

            return (

                <Cancel
                    sx={{
                        color: "#EF4444"
                    }}
                />

            );

        }

        return null;

    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        if (
            validation.githubUsername === false ||
            validation.leetcodeUsername === false ||
            validation.codeforcesHandle === false
        ) {

            alert(
                "Please enter valid coding platform usernames."
            );

            return;

        }

        try {

            const response =
                await api.post(
                    "/api/auth/register",
                    form
                );

            alert(response.data);

            navigate("/login");

        }

        catch {

            alert("Registration Failed");

        }

    };

    const fieldStyles = {
        mb: 2.5,

        "& .MuiOutlinedInput-root": {

            color: "white",

            borderRadius: "14px",

            background:
                "rgba(255,255,255,.03)",

            "& fieldset": {

                borderColor:
                    "rgba(255,255,255,.12)"

            },

            "&:hover fieldset": {

                borderColor:
                    "rgba(255,255,255,.25)"

            },

            "&.Mui-focused fieldset": {

                borderColor:
                    "#8B5CF6"

            }

        },

        "& .MuiInputLabel-root": {

            color: "#9CA3AF"

        },

        "& .MuiInputLabel-root.Mui-focused": {

            color: "#8B5CF6"

        }

    };
    return (

        <Box
            sx={{
                minHeight: "100vh",
                background: "#000",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                p: 2,
                overflow: "hidden",
                position: "relative"
            }}
        >

            <Box
                sx={{
                    position: "absolute",
                    width: 500,
                    height: 500,
                    borderRadius: "50%",
                    background: "#8B5CF6",
                    opacity: 0.18,
                    filter: "blur(150px)",
                    top: "-10%",
                    left: "-10%"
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
                    filter: "blur(170px)",
                    bottom: "-10%",
                    right: "-10%"
                }}
            />

            <motion.div
                initial={{
                    opacity: 0,
                    y: 40
                }}
                animate={{
                    opacity: 1,
                    y: 0
                }}
                transition={{
                    duration: 0.7
                }}
                style={{
                    width: "100%",
                    maxWidth: "520px",
                    position: "relative"
                }}
            >

                <Card
                    sx={{
                        borderRadius: 5,

                        background:
                            "rgba(255,255,255,0.04)",

                        backdropFilter:
                            "blur(25px)",

                        border:
                            "1px solid rgba(255,255,255,0.08)"
                    }}
                >

                    <CardContent sx={{ p: 4 }}>

                        <Typography
                            align="center"
                            sx={{
                                color: "#A78BFA",
                                fontSize: "0.8rem",
                                fontWeight: 700,
                                letterSpacing: "0.15em",
                                textTransform:
                                    "uppercase"
                            }}
                        >
                            Developer Growth Tracker
                        </Typography>

                        <Typography
                            align="center"
                            sx={{
                                color: "white",
                                fontSize: "2.3rem",
                                fontWeight: 900,
                                mt: 2
                            }}
                        >
                            Create Account
                        </Typography>

                        <Typography
                            align="center"
                            sx={{
                                color: "#9CA3AF",
                                mb: 4
                            }}
                        >
                            Start tracking your
                            developer journey
                        </Typography>

                        <Box
                            sx={{
                                display: "flex",
                                justifyContent:
                                    "center",
                                gap: 2,
                                mb: 4
                            }}
                        >

                            <Box
                                sx={{
                                    width: 80,
                                    height: 6,
                                    borderRadius: 10,
                                    background:
                                        step >= 1
                                            ? "#8B5CF6"
                                            : "#333"
                                }}
                            />

                            <Box
                                sx={{
                                    width: 80,
                                    height: 6,
                                    borderRadius: 10,
                                    background:
                                        step >= 2
                                            ? "#8B5CF6"
                                            : "#333"
                                }}
                            />

                        </Box>

                        <form
                            onSubmit={handleSubmit}
                        >

                            {step === 1 && (
                                <>

                                    <TextField
                                        fullWidth
                                        label="Full Name"
                                        name="name"
                                        value={form.name}
                                        onChange={handleChange}
                                        sx={fieldStyles}
                                        InputProps={{
                                            startAdornment: (
                                                <InputAdornment position="start">
                                                    <Person />
                                                </InputAdornment>
                                            )
                                        }}
                                    />

                                    <TextField
                                        fullWidth
                                        label="Email"
                                        name="email"
                                        value={form.email}
                                        onChange={handleChange}
                                        sx={fieldStyles}
                                        InputProps={{
                                            startAdornment: (
                                                <InputAdornment position="start">
                                                    <Email />
                                                </InputAdornment>
                                            )
                                        }}
                                    />

                                    <TextField
                                        fullWidth
                                        label="Password"
                                        name="password"
                                        type={
                                            showPassword
                                                ? "text"
                                                : "password"
                                        }
                                        value={form.password}
                                        onChange={handleChange}
                                        sx={fieldStyles}
                                        InputProps={{
                                            startAdornment: (
                                                <InputAdornment position="start">
                                                    <Lock />
                                                </InputAdornment>
                                            ),
                                            endAdornment: (
                                                <InputAdornment position="end">
                                                    <IconButton
                                                        onClick={() =>
                                                            setShowPassword(
                                                                !showPassword
                                                            )
                                                        }
                                                    >
                                                        {showPassword
                                                            ? <VisibilityOff />
                                                            : <Visibility />}
                                                    </IconButton>
                                                </InputAdornment>
                                            )
                                        }}
                                    />

                                    <motion.button
                                        type="button"
                                        onClick={() =>
                                            setStep(2)
                                        }
                                        whileHover={{
                                            scale: 1.02
                                        }}
                                        whileTap={{
                                            scale: 0.98
                                        }}
                                        style={{
                                            width: "100%",
                                            border: "none",
                                            borderRadius:
                                                "14px",
                                            padding: "14px",
                                            color: "white",
                                            cursor: "pointer",
                                            fontWeight: 700,
                                            background:
                                                "linear-gradient(90deg,#6366F1,#8B5CF6)"
                                        }}
                                    >
                                        Continue →
                                    </motion.button>

                                </>
                            )}

{step === 2 && (
    <>

        <TextField
            select
            fullWidth
            label="Target Role"
            name="targetRole"
            value={form.targetRole}
            onChange={handleChange}
            sx={fieldStyles}
        >
            <MenuItem value="Java Full Stack Developer">
                Java Full Stack Developer
            </MenuItem>

            <MenuItem value="Frontend Developer">
                Frontend Developer
            </MenuItem>

            <MenuItem value="Backend Developer">
                Backend Developer
            </MenuItem>

            <MenuItem value="Data Analyst">
                Data Analyst
            </MenuItem>

        </TextField>

<TextField
    fullWidth
    label="GitHub Username"
    name="githubUsername"
    value={form.githubUsername}
    onChange={handleChange}
    onBlur={() => validatePlatform("githubUsername")}
    sx={fieldStyles}
    slotProps={{
        input: {
            startAdornment: (
                <InputAdornment position="start">
                    <Code />
                </InputAdornment>
            ),
            endAdornment: (
                <InputAdornment position="end">
                    {renderValidationChip("githubUsername")}
                </InputAdornment>
            )
        }
    }}
/>


<TextField
    fullWidth
    label="LeetCode Username"
    name="leetcodeUsername"
    value={form.leetcodeUsername}
    onChange={handleChange}
    onBlur={() => validatePlatform("leetcodeUsername")}
    sx={fieldStyles}
    slotProps={{
        input: {
            endAdornment: (
                <InputAdornment position="end">
                    {renderValidationChip("leetcodeUsername")}
                </InputAdornment>
            )
        }
    }}
/>

<TextField
    fullWidth
    label="Codeforces Handle"
    name="codeforcesHandle"
    value={form.codeforcesHandle}
    onChange={handleChange}
    onBlur={() => validatePlatform("codeforcesHandle")}
    sx={fieldStyles}
    slotProps={{
        input: {
            endAdornment: (
                <InputAdornment position="end">
                    {renderValidationChip("codeforcesHandle")}
                </InputAdornment>
            )
        }
    }}
/>
        <Box
            sx={{
                display: "flex",
                gap: 2
            }}
        >

            <motion.button
                type="button"
                onClick={() =>
                    setStep(1)
                }
                whileHover={{
                    scale: 1.02
                }}
                whileTap={{
                    scale: 0.98
                }}
                style={{
                    flex: 1,
                    border:
                        "1px solid #333",
                    borderRadius:
                        "14px",
                    padding:
                        "14px",
                    background:
                        "transparent",
                    color:
                        "white",
                    cursor:
                        "pointer"
                }}
            >
                ← Back
            </motion.button>

            <motion.button
                type="submit"
                disabled={
                    checking.githubUsername ||
                    checking.leetcodeUsername ||
                    checking.codeforcesHandle
                }
                whileHover={{
                    scale: 1.02
                }}
                whileTap={{
                    scale: 0.98
                }}
                style={{
                    flex: 1,
                    border: "none",
                    borderRadius: "14px",
                    padding: "14px",
                    color: "white",
                    cursor: "pointer",
                    fontWeight: 700,
                    opacity:
                        checking.githubUsername ||
                        checking.leetcodeUsername ||
                        checking.codeforcesHandle
                            ? 0.6
                            : 1,
                    background:
                        "linear-gradient(90deg,#6366F1,#8B5CF6)"
                }}
            >

                {
                    checking.githubUsername ||
                    checking.leetcodeUsername ||
                    checking.codeforcesHandle
                        ? "Checking..."
                        : "Create Account"
                }

            </motion.button>

        </Box>

    </>
)}

                        </form>

                        <Typography
                            align="center"
                            sx={{
                                mt: 3,
                                color: "#71717A"
                            }}
                        >
                            Already have an account?{" "}
                            <Link
                                to="/login"
                                style={{
                                    color:
                                        "#A78BFA",
                                    textDecoration:
                                        "none",
                                    fontWeight: 600
                                }}
                            >
                                Login
                            </Link>
                        </Typography>

                    </CardContent>

                </Card>

            </motion.div>

        </Box>
    );
}

export default Register;