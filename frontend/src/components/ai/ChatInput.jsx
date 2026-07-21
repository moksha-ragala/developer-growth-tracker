import { useState } from "react";

export default function ChatInput({

    onSend,

    loading

}) {

    const [message, setMessage] = useState("");

    function send() {

        if (!message.trim()) {

            return;

        }

        onSend(message);

        setMessage("");
    }

    return (

        <div className="chat-input">

            <textarea

                placeholder="Ask DevCoach AI anything..."

                value={message}

                onChange={(e) =>
                    setMessage(e.target.value)
                }

                onKeyDown={(e) => {

                    if (
                        e.key === "Enter" &&
                        !e.shiftKey
                    ) {

                        e.preventDefault();

                        send();
                    }

                }}

            />

            <button

                onClick={send}

                disabled={loading}

            >

                Send

            </button>

        </div>

    );

}