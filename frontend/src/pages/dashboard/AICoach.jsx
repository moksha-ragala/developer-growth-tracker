import { useState, useEffect } from "react";

import { useAuth } from "../../hooks/useAuth";
import { chatWithAI, getChatHistory } from "../../services/aiService";

import WelcomeCard from "../../components/ai/WelcomeCard";
import SuggestedPrompts from "../../components/ai/SuggestedPrompts";
import ChatWindow from "../../components/ai/ChatWindow";
import ChatInput from "../../components/ai/ChatInput";

import "../../styles/ai-coach.css";

export default function AICoach() {

    const { email } = useAuth();

    const [messages, setMessages] = useState([]);
    const [loading, setLoading] = useState(false);

    useEffect(() => {

        async function loadHistory() {

            try {

                const history = await getChatHistory(email);

                setMessages(
                    history.reverse().map(chat => ({
                        role: chat.role,
                        message: chat.message
                    }))
                );

            } catch (e) {

                console.log(e);

            }

        }

        if (email) {

            loadHistory();

        }

    }, [email]);

    async function send(message) {

        setMessages(prev => [
            ...prev,
            {
                role: "USER",
                message
            }
        ]);

        setLoading(true);

        try {

            const reply = await chatWithAI(
                email,
                message
            );

            setMessages(prev => [
                ...prev,
                {
                    role: "AI",
                    message: reply
                }
            ]);

        } catch {

            setMessages(prev => [
                ...prev,
                {
                    role: "AI",
                    message: "Unable to contact AI."
                }
            ]);

        }

        setLoading(false);

    }

    return (

        <div className="dashboard-page">

            <WelcomeCard />

            <SuggestedPrompts
                onSelect={send}
            />

            <ChatWindow
                messages={messages}
                loading={loading}
            />

            <ChatInput
                onSend={send}
                loading={loading}
            />

        </div>

    );

}