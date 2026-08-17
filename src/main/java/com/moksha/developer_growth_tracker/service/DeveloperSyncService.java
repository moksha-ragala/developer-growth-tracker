package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.CodeforcesResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.stereotype.Service;

@Service
public class DeveloperSyncService {

    private final GithubService githubService;
    private final LeetcodeService leetcodeService;
    private final CodeforcesService codeforcesService;

    public DeveloperSyncService(
            GithubService githubService,
            LeetcodeService leetcodeService,
            CodeforcesService codeforcesService) {

        this.githubService = githubService;
        this.leetcodeService = leetcodeService;
        this.codeforcesService = codeforcesService;
    }

    public void syncAllPlatforms(
            DeveloperMetrics metrics,
            User user) {

        System.out.println("===== SYNC STARTED =====");

        syncGithub(metrics, user);

        syncLeetcode(metrics, user);

        syncCodeforces(metrics, user);
    }

    // =====================================================
    // GitHub
    // =====================================================

    private void syncGithub(
            DeveloperMetrics metrics,
            User user) {

        if (user.getGithubUsername() == null ||
                user.getGithubUsername().isBlank()) {
            return;
        }

        try {

            githubService.syncGithubProfile(metrics);

        } catch (Exception e) {

            System.out.println(
                    "GitHub Sync Failed : "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================================
    // LeetCode
    // =====================================================

    private void syncLeetcode(
            DeveloperMetrics metrics,
            User user) {

        if (user.getLeetcodeUsername() == null ||
                user.getLeetcodeUsername().isBlank()) {
            return;
        }

        try {

            metrics.setLeetcodeUsername(
                    user.getLeetcodeUsername()
            );

            leetcodeService.syncLeetcodeProfile(metrics);

        } catch (Exception e) {

            System.out.println(
                    "LeetCode Sync Failed : "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =====================================================
    // Codeforces
    // =====================================================

    private void syncCodeforces(
            DeveloperMetrics metrics,
            User user) {

        if (user.getCodeforcesHandle() == null ||
                user.getCodeforcesHandle().isBlank()) {

            return;
        }

        try {

            CodeforcesResponse profile =
                    codeforcesService.getProfile(
                            user.getCodeforcesHandle()
                    );

            metrics.setCodeforcesHandle(
                    profile.getHandle()
            );

            metrics.setCodeforcesRating(
                    profile.getRating()
            );

            metrics.setCodeforcesRank(
                    profile.getRank()
            );

            metrics.setCodeforcesMaxRating(
                    profile.getMaxRating()
            );

            metrics.setCodeforcesScore(
                    codeforcesService.calculateScore(profile)
            );

        } catch (Exception e) {

            System.out.println(
                    "Codeforces Sync Failed : "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}