import { motion, useInView } from "framer-motion";
import { useRef } from "react";
import {
    AreaChart,
    Area,
    XAxis,
    YAxis,
    CartesianGrid,
    Tooltip,
    ResponsiveContainer
} from "recharts";

// demo data for the landing page — Dashboard.jsx uses real numbers,
// this is marketing-facing, same convention as the rest of Landing.jsx
const COMMIT_DATA = [
    { month: "Jan", value: 40 },
    { month: "Feb", value: 55 },
    { month: "Mar", value: 48 },
    { month: "Apr", value: 70 },
    { month: "May", value: 85 },
    { month: "Jun", value: 95 },
    { month: "Jul", value: 110 },
    { month: "Aug", value: 130 },
    { month: "Sep", value: 145 },
    { month: "Oct", value: 168 },
    { month: "Nov", value: 190 },
    { month: "Dec", value: 220 }
];

const PROBLEM_DATA = [
    { month: "Jan", value: 20 },
    { month: "Feb", value: 35 },
    { month: "Mar", value: 42 },
    { month: "Apr", value: 58 },
    { month: "May", value: 75 },
    { month: "Jun", value: 90 },
    { month: "Jul", value: 110 },
    { month: "Aug", value: 135 },
    { month: "Sep", value: 160 },
    { month: "Oct", value: 185 },
    { month: "Nov", value: 210 },
    { month: "Dec", value: 245 }
];

function CustomTooltip({ active, payload, label, color }) {
    if (!active || !payload || !payload.length) return null;

    return (
        <div
            style={{
                background: "rgba(15,15,15,0.95)",
                border: "1px solid rgba(255,255,255,0.1)",
                borderRadius: "10px",
                padding: "10px 16px",
                color: "white"
            }}
        >
            <p style={{ margin: 0, color: "#888", fontSize: "0.8rem" }}>
                {label}
            </p>
            <p
                style={{
                    margin: 0,
                    fontWeight: 700,
                    fontSize: "1.1rem",
                    color
                }}
            >
                {payload[0].value.toLocaleString()}
            </p>
        </div>
    );
}

function TrendChart({ title, data, color, gradientId }) {

    const ref = useRef(null);
    const isInView = useInView(ref, { once: true, margin: "-100px" });

    const first = data[0].value;
    const latest = data[data.length - 1].value;
    const growth = Math.round(((latest - first) / first) * 100);

    return (
        <motion.div
            ref={ref}
            initial={{ opacity: 0, y: 50 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true, margin: "-80px" }}
            transition={{ duration: 0.8, ease: [0.16, 1, 0.3, 1] }}
            style={{
                background: "rgba(255,255,255,0.04)",
                border: "1px solid rgba(255,255,255,0.08)",
                borderRadius: "24px",
                padding: "36px",
                backdropFilter: "blur(20px)"
            }}
        >

            <div
                style={{
                    display: "flex",
                    justifyContent: "space-between",
                    alignItems: "baseline",
                    marginBottom: "30px",
                    flexWrap: "wrap",
                    gap: "10px"
                }}
            >
                <h3 style={{ fontSize: "1.5rem", margin: 0 }}>
                    {title}
                </h3>

                <span style={{ color, fontWeight: 700, fontSize: "1.1rem" }}>
                    ↑ {growth}% this year
                </span>
            </div>

            <div style={{ width: "100%", height: 240 }}>
                {/* chart only mounts once scrolled into view — recharts
                    animates on mount, so this is what makes it animate
                    on scroll instead of immediately on page load */}
                {isInView && (
                    <ResponsiveContainer width="100%" height="100%">
                        <AreaChart
                            data={data}
                            margin={{ top: 10, right: 10, left: 0, bottom: 0 }}
                        >
                            <defs>
                                <linearGradient id={gradientId} x1="0" y1="0" x2="0" y2="1">
                                    <stop offset="0%" stopColor={color} stopOpacity={0.5} />
                                    <stop offset="100%" stopColor={color} stopOpacity={0} />
                                </linearGradient>
                            </defs>

                            <CartesianGrid
                                stroke="rgba(255,255,255,0.06)"
                                vertical={false}
                            />

                            <XAxis
                                dataKey="month"
                                stroke="#666"
                                tick={{ fill: "#666", fontSize: 12 }}
                                axisLine={false}
                                tickLine={false}
                            />

                            <YAxis hide />

                            <Tooltip content={<CustomTooltip color={color} />} />

                            <Area
                                type="monotone"
                                dataKey="value"
                                stroke={color}
                                strokeWidth={3}
                                fill={`url(#${gradientId})`}
                                animationDuration={1500}
                                animationEasing="ease-out"
                            />
                        </AreaChart>
                    </ResponsiveContainer>
                )}
            </div>

        </motion.div>
    );
}

function InsightSection() {

    return (

        <section
            style={{
                minHeight: "100vh",
                background: "#050505",
                color: "white",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                padding: "120px 20px"
            }}
        >

            <div style={{ width: "100%", maxWidth: "1300px" }}>

                <motion.div
                    initial={{ opacity: 0, y: 60 }}
                    whileInView={{ opacity: 1, y: 0 }}
                    viewport={{ once: true }}
                    transition={{ duration: 0.8, ease: [0.16, 1, 0.3, 1] }}
                    style={{ textAlign: "center", marginBottom: "90px" }}
                >

                    <h1
                        style={{
                            fontSize: "clamp(3rem,7vw,6rem)",
                            fontWeight: 900,
                            lineHeight: 1.0
                        }}
                    >
                        Your Growth,
                        <br />
                        Visualized
                    </h1>

                    <p
                        style={{
                            color: "#888",
                            fontSize: "1.3rem",
                            marginTop: "20px"
                        }}
                    >
                        Every commit and every problem solved,
                        charted over time.
                    </p>

                </motion.div>

                <div
                    style={{
                        display: "grid",
                        gridTemplateColumns: "repeat(auto-fit, minmax(420px, 1fr))",
                        gap: "30px"
                    }}
                >

                    <TrendChart
                        title="GitHub Commits"
                        data={COMMIT_DATA}
                        color="#22C55E"
                        gradientId="commitGradient"
                    />

                    <TrendChart
                        title="LeetCode Problems Solved"
                        data={PROBLEM_DATA}
                        color="#3B82F6"
                        gradientId="problemGradient"
                    />

                </div>

            </div>

        </section>

    );
}

export default InsightSection;