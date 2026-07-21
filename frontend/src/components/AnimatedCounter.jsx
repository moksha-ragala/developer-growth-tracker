import { useInView, animate } from "framer-motion";
import { useEffect, useRef } from "react";

/**
 * value    – the target number to count up to (always pass the real number,
 *             e.g. 850 not "850K", and use `suffix` for the K/M/% label)
 * label    – caption under the number
 * suffix   – appended after the number, e.g. "+", "K+", "%"
 * duration – seconds for the count animation
 * color    – accent color for the number itself
 */
function AnimatedCounter({
    value,
    label,
    suffix = "+",
    duration = 2,
    color = "#22C55E",
    fontSize = "clamp(3rem, 6vw, 6rem)"
}) {
    const counterRef = useRef(null);
    const wrapperRef = useRef(null);

    // triggers once, when the counter scrolls into view — not on mount
    const isInView = useInView(wrapperRef, {
        once: true,
        margin: "-100px"
    });

    useEffect(() => {
        if (!isInView || !counterRef.current) return;

        const node = counterRef.current;

        const controls = animate(0, value, {
            duration,
            ease: [0.16, 1, 0.3, 1], // Apple-style ease-out (easeOutExpo-ish)
            onUpdate(latest) {
                node.textContent = Math.round(latest).toLocaleString();
            }
        });

        return () => controls.stop();
    }, [isInView, value, duration]);

    return (
        <div ref={wrapperRef} style={{ textAlign: "center" }}>
            <h2
                style={{
                    fontSize,
                    color,
                    fontWeight: 800,
                    letterSpacing: "-0.02em",
                    margin: 0,
                    lineHeight: 1,
                    fontVariantNumeric: "tabular-nums" // stops digits jittering in width as they change
                }}
            >
                <span ref={counterRef}>0</span>
                {suffix}
            </h2>

            <p
                style={{
                    color: "#9CA3AF",
                    fontSize: "1.1rem",
                    marginTop: "10px",
                    letterSpacing: "0.02em"
                }}
            >
                {label}
            </p>
        </div>
    );
}

export default AnimatedCounter;