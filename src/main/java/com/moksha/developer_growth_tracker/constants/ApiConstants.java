package com.moksha.developer_growth_tracker.constants;

public final class ApiConstants {

    private ApiConstants() {
    }

    // ===========================
    // GitHub
    // ===========================

    public static final String GITHUB_BASE_URL =
            "https://api.github.com";

    public static final String GITHUB_USER_ENDPOINT =
            "/users/";

    public static final String GITHUB_REPOS_ENDPOINT =
            "/repos";

    // ===========================
    // LeetCode
    // ===========================

    public static final String LEETCODE_GRAPHQL_URL =
            "https://leetcode.com/graphql";

    // ===========================
    // Codeforces
    // ===========================

    public static final String CODEFORCES_BASE_URL =
            "https://codeforces.com/api";

    public static final String CODEFORCES_USER_INFO_ENDPOINT =
            "/user.info";

    // ===========================
    // HTTP
    // ===========================

    public static final long DEFAULT_CONNECT_TIMEOUT_MS = 5000;

    public static final long DEFAULT_READ_TIMEOUT_MS = 10000;
}