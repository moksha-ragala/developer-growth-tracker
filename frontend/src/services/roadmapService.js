import api from "./api";

export const getRoadmap = async (email) => {

    const response = await api.get(
        `/api/roadmap/${email}`
    );

    return response.data;
};
