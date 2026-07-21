package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.LeetcodeStatsResponse;
import org.springframework.stereotype.Service;

@Service
public class LeetcodeService {

    public LeetcodeStatsResponse getStats(String username) {

        // TODO: Replace with real API integration

        LeetcodeStatsResponse stats = new LeetcodeStatsResponse();

        stats.setEasySolved(0);
        stats.setMediumSolved(0);
        stats.setHardSolved(0);
        stats.setTotalSolved(0);

        stats.setActiveDays(0);
        stats.setMaxStreak(0);
        stats.setSubmissionsLastYear(0);
        stats.setBadges(0);

        return stats;
    }

    public int calculateScore(LeetcodeStatsResponse stats) {

        int score = 0;

        score += stats.getEasySolved();
        score += stats.getMediumSolved() * 2;
        score += stats.getHardSolved() * 5;

        return Math.min(score / 5, 100);
    }
}