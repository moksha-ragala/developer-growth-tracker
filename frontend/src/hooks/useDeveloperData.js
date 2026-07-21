import {
    useState,
    useEffect,
    useCallback
} from "react";

import {
    getDashboard,
    getAssessment,
    getProfile
} from "../services/dashboardService";

import {
    getGithubProfile,
    getGithubAnalytics
} from "../services/githubService";

import { getLeetcodeStats } from "../services/leetcodeService";
import { getCodeforcesProfile } from "../services/codeforcesService";

import { getRoadmap } from "../services/roadmapService";
import { getInsights } from "../services/insightsService";
import { getProgress } from "../services/progressService";

const initialState = {
    loading: true,
    error: null,
    profile: null,
    dashboard: null,
    assessment: null,
    githubProfile: null,
    githubAnalytics: null,
    leetcode: null,
    codeforces: null,
    roadmap: null,
    progress: null,
    insights: null
};

export function useDeveloperData(email) {

    const [state, setState] = useState(initialState);

    const load = useCallback(async () => {

        if (!email) {
            return;
        }

        setState((s) => ({
            ...s,
            loading: true,
            error: null
        }));

        try {

            const [profile, dashboard] = await Promise.all([
                getProfile(email),
                getDashboard(email)
            ]);

            const results = await Promise.allSettled([
                getAssessment(email),
                getGithubProfile(email),
                getGithubAnalytics(email),
                getLeetcodeStats(email),
                getCodeforcesProfile(email),
                getRoadmap(email),
                getProgress(email),
                getInsights(email)
            ]);

            const [
                assessmentR,
                githubProfileR,
                githubAnalyticsR,
                leetcodeR,
                codeforcesR,
                roadmapR,
                progressR,
                insightsR
            ] = results;

            setState({
                loading: false,
                error: null,
                profile,
                dashboard,
                assessment:
                    assessmentR.status === "fulfilled"
                        ? assessmentR.value
                        : null,

                githubProfile:
                    githubProfileR.status === "fulfilled"
                        ? githubProfileR.value
                        : null,

                githubAnalytics:
                    githubAnalyticsR.status === "fulfilled"
                        ? githubAnalyticsR.value
                        : null,

                leetcode:
                    leetcodeR.status === "fulfilled"
                        ? leetcodeR.value
                        : null,

                codeforces:
                    codeforcesR.status === "fulfilled"
                        ? codeforcesR.value
                        : null,

                roadmap:
                    roadmapR.status === "fulfilled"
                        ? roadmapR.value
                        : null,

                progress:
                    progressR.status === "fulfilled"
                        ? progressR.value
                        : null,

                insights:
                    insightsR.status === "fulfilled"
                        ? insightsR.value
                        : null
            });

        } catch (err) {

            setState((s) => ({
                ...s,
                loading: false,
                error:
                    err?.response?.data?.message ||
                    err.message ||
                    "Failed to load data"
            }));

        }

    }, [email]);

    useEffect(() => {
        load();
    }, [load]);

    return {
        ...state,
        reload: load
    };
}