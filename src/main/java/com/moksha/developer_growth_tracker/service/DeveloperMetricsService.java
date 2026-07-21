package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.CodeforcesResponse;
import com.moksha.developer_growth_tracker.dto.GithubProfileResponse;
import com.moksha.developer_growth_tracker.dto.LeetcodeStatsResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.repository.DeveloperMetricsRepository;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DeveloperMetricsService {

    private final UserRepository userRepository;

    private final DeveloperMetricsRepository developerMetricsRepository;

    private final DeveloperSyncService developerSyncService;

    public DeveloperMetricsService(
            UserRepository userRepository,
            DeveloperMetricsRepository developerMetricsRepository,
            DeveloperSyncService developerSyncService) {

        this.userRepository = userRepository;
        this.developerMetricsRepository = developerMetricsRepository;
        this.developerSyncService = developerSyncService;
    }

    public DeveloperMetrics getMetrics(String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return developerMetricsRepository
                .findByUser(user)
                .orElseThrow(() ->
                        new RuntimeException("Metrics not found"));
    }

    public boolean needsRefresh(
            DeveloperMetrics metrics) {

        if (metrics.getLastUpdated() == null) {
            return true;
        }

        return metrics.getLastUpdated()
                .isBefore(
                        LocalDateTime.now().minusHours(24)
                );
    }

    public boolean needsRefresh(
            String email) {

        DeveloperMetrics metrics =
                getMetrics(email);

        return needsRefresh(metrics);
    }

    public DeveloperMetrics refreshUserMetrics(
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        DeveloperMetrics metrics =
                developerMetricsRepository
                        .findByUser(user)
                        .orElseThrow(() ->
                                new RuntimeException("Metrics not found"));

        if (!needsRefresh(metrics)) {
            return metrics;
        }

        developerSyncService.syncAllPlatforms(
                metrics,
                user
        );

        calculateDeveloperScore(metrics);

        metrics.setLastUpdated(
                LocalDateTime.now()
        );

        developerMetricsRepository.save(metrics);

        return metrics;
    }

    // =====================================================
    // Cached GitHub Profile
    // =====================================================

    public GithubProfileResponse getGithubProfile(
            String email) {

        DeveloperMetrics metrics =
                getMetrics(email);

        GithubProfileResponse response =
                new GithubProfileResponse();

        response.setLogin(
                metrics.getGithubLogin()
        );

        response.setBio(
                metrics.getGithubBio()
        );

        response.setFollowers(
                metrics.getGithubFollowers()
        );

        response.setFollowing(
                metrics.getGithubFollowing()
        );

        response.setPublic_repos(
                metrics.getGithubRepositories()
        );

        response.setHtml_url(
                metrics.getGithubProfileUrl()
        );

        return response;
    }

    // =====================================================
    // Cached LeetCode Stats
    // =====================================================

    public LeetcodeStatsResponse getLeetcodeStats(
            String email) {

        DeveloperMetrics metrics =
                getMetrics(email);

        LeetcodeStatsResponse response =
                new LeetcodeStatsResponse();

        response.setTotalSolved(
                metrics.getLeetcodeTotal()
        );

        response.setEasySolved(
                metrics.getLeetcodeEasy()
        );

        response.setMediumSolved(
                metrics.getLeetcodeMedium()
        );

        response.setHardSolved(
                metrics.getLeetcodeHard()
        );

        response.setBadges(
                metrics.getLeetcodeBadges()
        );

        response.setActiveDays(
                metrics.getLeetcodeActiveDays()
        );

        response.setMaxStreak(
                metrics.getLeetcodeMaxStreak()
        );

        response.setSubmissionsLastYear(
                metrics.getLeetcodeSubmissionsLastYear()
        );

        return response;
    }

    // =====================================================
    // Cached Codeforces Profile
    // =====================================================

    public CodeforcesResponse getCodeforcesProfile(
            String email) {

        DeveloperMetrics metrics =
                getMetrics(email);

        CodeforcesResponse response =
                new CodeforcesResponse();

        response.setHandle(
                metrics.getCodeforcesHandle()
        );

        response.setRating(
                metrics.getCodeforcesRating()
        );

        response.setMaxRating(
                metrics.getCodeforcesMaxRating()
        );

        response.setRank(
                metrics.getCodeforcesRank()
        );

        return response;
    }

    // =====================================================
    // Overall Developer Score
    // =====================================================

    private void calculateDeveloperScore(
            DeveloperMetrics metrics) {

        int score =
                metrics.getGithubScore()
                        + metrics.getLeetcodeScore()
                        + metrics.getCodeforcesScore();

        metrics.setDeveloperScore(
                score / 3
        );
    }

}