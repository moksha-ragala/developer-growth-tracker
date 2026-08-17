package com.moksha.developer_growth_tracker.util;

import org.springframework.stereotype.Component;

@Component
public class ScoreCalculator {

    // =====================================================
    // GitHub
    // =====================================================

    public int calculateGithubScore(
            int repositories,
            int followers,
            String bio) {

        int score = 0;

        score += Math.min(repositories * 5, 40);

        score += Math.min(followers * 2, 30);

        if (bio != null && !bio.isBlank()) {
            score += 30;
        }

        return Math.min(score, 100);
    }

    // =====================================================
    // LeetCode
    // =====================================================

    public int calculateLeetcodeScore(
            int easy,
            int medium,
            int hard) {

        int score =
                easy +
                        (medium * 2) +
                        (hard * 5);

        return Math.min(score / 5, 100);
    }

    // =====================================================
    // Codeforces
    // =====================================================

    public int calculateCodeforcesScore(
            int rating) {

        return Math.min(rating / 30, 100);
    }

    // =====================================================
    // Overall Developer Score
    // =====================================================

    public int calculateDeveloperScore(
            int github,
            int leetcode,
            int codeforces) {

        return (github * 40
                + leetcode * 40
                + codeforces * 20) / 100;
    }
}