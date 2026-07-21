import api from "./api";

export const getCodeforcesProfile = async (email) => {

    const response = await api.get(
        `/api/codeforces/${email}`
    );

    return response.data;
};