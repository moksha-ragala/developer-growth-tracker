import { useState, useEffect } from "react";

export default function ScoreRing({ score, label, sublabel }) {

    const [animated, setAnimated] = useState(false);

    useEffect(() => {

        const t = setTimeout(() => setAnimated(true), 200);

        return () => clearTimeout(t);

    }, []);

    const safeScore = Number.isFinite(score) ? score : 0;
    const radius = 108;
    const circumference = 2 * Math.PI * radius;
    const offset = circumference * (1 - safeScore / 100);

    return (
        <div className="score-ring">

            <svg
                width="260"
                height="260"
                viewBox="0 0 260 260"
                style={{ transform: "rotate(-90deg)" }}
            >
                <circle
                    cx="130"
                    cy="130"
                    r={radius}
                    stroke="rgba(139,92,246,0.1)"
                    strokeWidth="12"
                    fill="none"
                />

                <circle
                    cx="130"
                    cy="130"
                    r={radius}
                    stroke="url(#scoreGradient)"
                    strokeWidth="12"
                    fill="none"
                    strokeLinecap="round"
                    strokeDasharray={circumference}
                    strokeDashoffset={animated ? offset : circumference}
                    style={{ transition: "stroke-dashoffset 1.5s cubic-bezier(.22,1,.36,1)" }}
                />

                <defs>
                    <linearGradient
                        id="scoreGradient"
                        x1="0%"
                        y1="0%"
                        x2="100%"
                        y2="0%"
                    >
                        <stop offset="0%" stopColor="#a855f7" />
                        <stop offset="100%" stopColor="#8B5CF6" />
                    </linearGradient>
                </defs>
            </svg>

            <div className="score-ring__center">

                <span className="score-ring__value">
                    {safeScore}
                </span>

                <span className="score-ring__label">
                    {label || "Developer Score"}
                </span>

                {sublabel && (
                    <span className="score-ring__sublabel">
                        {sublabel}
                    </span>
                )}

            </div>

        </div>
    );
}
