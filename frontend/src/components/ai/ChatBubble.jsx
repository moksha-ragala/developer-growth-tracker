export default function ChatBubble({

    role,

    message

}) {

    const isUser = role === "USER";

    return (

        <div
            className={`chat-bubble ${
                isUser
                    ? "chat-bubble--user"
                    : "chat-bubble--ai"
            }`}
        >

            <div className="chat-bubble__avatar">

                {isUser ? "👤" : "🤖"}

            </div>

            <div className="chat-bubble__content">

                {message}

            </div>

        </div>

    );

}