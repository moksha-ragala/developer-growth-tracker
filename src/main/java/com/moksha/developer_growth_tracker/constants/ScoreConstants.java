package com.moksha.developer_growth_tracker.constants;

/**
 * Weights and point values used when computing an aggregate developer score
 * across GitHub, LeetCode, and Codeforces profiles.
 */
public final class ScoreConstants {

    private ScoreConstants() {
        // prevent instantiation
    }

    // ---------- Platform weights (should sum to 1.0) ----------
    public static final double GITHUB_WEIGHT = 0.30;
    public static final double LEETCODE_WEIGHT = 0.40;
    public static final double CODEFORCES_WEIGHT = 0.30;

    // ---------- GitHub scoring ----------
    public static final int POINTS_PER_REPO = 5;
    public static final int POINTS_PER_STAR = 2;
    public static final int POINTS_PER_FOLLOWER = 1;

    // ---------- LeetCode scoring ----------
    public static final int POINTS_PER_EASY_SOLVED = 1;
    public static final int POINTS_PER_MEDIUM_SOLVED = 3;
    public static final int POINTS_PER_HARD_SOLVED = 5;

    // ---------- Codeforces scoring ----------
    public static final double CODEFORCES_RATING_DIVISOR = 10.0;
    public static final int POINTS_PER_CONTRIBUTION = 1;
}
