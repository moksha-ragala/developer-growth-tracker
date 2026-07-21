import api from "./api";

export const getLeetcodeStats = async (email) => {

    const response = await api.get(
        `/api/leetcode/${email}`
    );

    return response.data;
};