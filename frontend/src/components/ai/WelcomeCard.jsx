import { useAuth } from "../../hooks/useAuth";

export default function WelcomeCard() {

    const { email } = useAuth();

    const name = email
        ? email.split("@")[0]
        : "Developer";

    return (

        <div className="ai-welcome">

            <div className="ai-welcome__icon">
                🤖
            </div>

            <div className="ai-welcome__content">

                <h1>
                    Welcome back, {name} 👋
                </h1>

                <p>
                    I'm <strong>DevCoach AI</strong>.
                    I already know your developer profile,
                    GitHub activity, LeetCode progress,
                    roadmap, strengths and weaknesses.
                </p>

                <div className="ai-welcome__chips">

                    <span>💻 Java</span>
                    <span>📊 Analytics</span>
                    <span>🛣 Roadmap</span>
                    <span>🎯 Skill Gap</span>
                    <span>🚀 Career Mentor</span>

                </div>

            </div>

        </div>

    );

}