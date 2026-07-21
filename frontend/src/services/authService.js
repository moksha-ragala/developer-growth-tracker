import api from "./api";

export const login = async (email, password) => {

    const response = await api.post(
        "/api/auth/login",
        {
            email,
            password
        }
    );

    return response.data;
};

export const register = async (user) => {

    const response = await api.post(
        "/api/auth/register",
        user
    );

    return response.data;
};