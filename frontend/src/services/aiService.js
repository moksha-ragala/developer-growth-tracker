import api from "./api";

export async function chatWithAI(email, message) {

    const response = await api.post(
        "/api/ai/chat",
        {
            email,
            message
        }
    );

    return response.data.reply;
}

export async function getChatHistory(email) {

    const response = await api.get(
        `/api/ai/history/${email}`
    );

    return response.data;
}