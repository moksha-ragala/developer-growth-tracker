import api from "./api";

export const getGithubProfile = async (username) => {

    const response = await api.get(
        `/api/github/${username}`
    );

    return response.data;
};

export const getGithubAnalytics = async (username) => {

    const response = await api.get(
        `/api/github/analytics/${username}`
    );

    return response.data;
};
