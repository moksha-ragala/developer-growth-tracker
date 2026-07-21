import api from "./api";

export async function refreshMetrics(email) {

    const response = await api.post(
        `/api/metrics/refresh/${email}`
    );

    return response.data;
}