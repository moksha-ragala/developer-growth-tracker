import api from "./api";

export const getDashboard = async (email) => {

    const response = await api.get(
        `/api/dashboard/${email}`
    );

    return response.data;
};

export const getAssessment = async (email) => {

    const response = await api.get(
        `/api/developer/assessment/${email}`
    );

    return response.data;
};

export const getProfile = async (email) => {

    const response = await api.get(
        `/api/auth/profile/${email}`
    );

    return response.data;
};

export const updateProfile = async (email, profile) => {

    const response = await api.put(
        `/api/auth/profile/${email}`,
        profile
    );

    return response.data;
};