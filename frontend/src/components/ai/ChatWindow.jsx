import { useEffect, useRef } from "react";

import ChatBubble from "./ChatBubble";
import TypingIndicator from "./TypingIndicator";

export default function ChatWindow({

    messages,

    loading

}) {

    const bottomRef = useRef(null);

    useEffect(() => {

        bottomRef.current?.scrollIntoView({
            behavior: "smooth"
        });

    }, [messages, loading]);

    return (

        <div className="chat-window">

            {messages.map((msg, index) => (

                <ChatBubble
                    key={index}
                    role={msg.role}
                    message={msg.message}
                />

            ))}

            {loading && <TypingIndicator />}

            <div ref={bottomRef} />

        </div>

    );

}