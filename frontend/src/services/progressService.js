import api from "./api";

export const getProgress = async (email) => {

    const response = await api.get(
        `/api/progress/${email}`
    );

    return response.data;
};
