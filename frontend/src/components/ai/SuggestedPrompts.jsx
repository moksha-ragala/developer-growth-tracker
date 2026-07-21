const PROMPTS = [

    "How can I improve my Developer Score?",

    "Suggest a Java Full Stack project.",

    "Create a weekly study plan.",

    "How do I prepare for interviews?",

    "Explain my roadmap.",

    "Review my GitHub profile."

];

export default function SuggestedPrompts({

    onSelect

}) {

    return (

        <div className="suggested-prompts">

            <h3>

                Suggested Questions

            </h3>

            <div className="suggested-prompts__grid">

                {PROMPTS.map((prompt) => (

                    <button

                        key={prompt}

                        className="suggested-prompts__button"

                        onClick={() => onSelect(prompt)}

                    >

                        {prompt}

                    </button>

                ))}

            </div>

        </div>

    );

}