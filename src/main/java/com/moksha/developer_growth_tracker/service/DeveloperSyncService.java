package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.GithubAnalyticsResponse;
import com.moksha.developer_growth_tracker.dto.GithubProfileResponse;
import com.moksha.developer_growth_tracker.dto.LeetcodeStatsResponse;
import com.moksha.developer_growth_tracker.dto.CodeforcesResponse;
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

        syncGithub(metrics, user);

        syncLeetcode(metrics, user);

        syncCodeforces(metrics, user);
    }

    public void syncGithub(
            DeveloperMetrics metrics,
            User user) {

        if (user.getGithubUsername() == null ||
                user.getGithubUsername().isBlank()) {

            return;

        }

        try {

            GithubProfileResponse profile =
                    githubService.getGithubProfile(
                            user.getGithubUsername()
                    );

            GithubAnalyticsResponse analytics =
                    githubService.getAnalytics(
                            user.getGithubUsername()
                    );

            metrics.setGithubFollowers(
                    profile.getFollowers()
            );

            metrics.setGithubFollowing(
                    profile.getFollowing()
            );

            metrics.setGithubRepositories(
                    profile.getPublic_repos()
            );

            metrics.setGithubScore(
                    analytics.getDeveloperScore()
            );

        } catch (Exception e) {

            System.out.println(
                    "GitHub Sync Failed : "
                            + e.getMessage()
            );

        }

    }

    public void syncLeetcode(
            DeveloperMetrics metrics,
            User user) {

        if (user.getLeetcodeUsername() == null ||
                user.getLeetcodeUsername().isBlank()) {

            return;

        }

        try {

            LeetcodeStatsResponse stats =
                    leetcodeService.getStats(
                            user.getLeetcodeUsername()
                    );

            metrics.setLeetcodeEasy(
                    stats.getEasySolved()
            );

            metrics.setLeetcodeMedium(
                    stats.getMediumSolved()
            );

            metrics.setLeetcodeHard(
                    stats.getHardSolved()
            );

            metrics.setLeetcodeTotal(
                    stats.getTotalSolved()
            );

            metrics.setLeetcodeScore(
                    leetcodeService.calculateScore(stats)
            );

        } catch (Exception e) {

            System.out.println(
                    "LeetCode Sync Failed : "
                            + e.getMessage()
            );

        }

    }

    public void syncCodeforces(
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

            metrics.setCodeforcesRating(
                    profile.getRating()
            );

            metrics.setCodeforcesRank(
                    profile.getRank()
            );

            metrics.setCodeforcesScore(
                    codeforcesService.calculateScore(
                            user.getCodeforcesHandle()
                    )
            );

        } catch (Exception e) {

            System.out.println(
                    "Codeforces Sync Failed : "
                            + e.getMessage()
            );

        }

    }

}