import api from "./api";

export async function validateGithub(username) {

    const response = await api.get(
        `/api/validate/github/${username}`
    );

    return response.data.valid;
}

export async function validateLeetcode(username) {

    const response = await api.get(
        `/api/validate/leetcode/${username}`
    );

    return response.data.valid;
}

export async function validateCodeforces(handle) {

    const response = await api.get(
        `/api/validate/codeforces/${handle}`
    );

    return response.data.valid;
}