import api from "./api";

export const getInsights = async (email) => {

    const response = await api.get(
        `/api/insights/${email}`
    );

    return response.data;
};
