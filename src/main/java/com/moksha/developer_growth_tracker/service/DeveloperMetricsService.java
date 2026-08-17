package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.CodeforcesResponse;
import com.moksha.developer_growth_tracker.exception.ResourceNotFoundException;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;
import com.moksha.developer_growth_tracker.dto.response.LeetcodeStatsResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.repository.DeveloperMetricsRepository;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import com.moksha.developer_growth_tracker.util.ScoreCalculator;
import org.springframework.stereotype.Service;
import com.moksha.developer_growth_tracker.integration.github.mapper.GithubMapper;
import com.moksha.developer_growth_tracker.integration.leetcode.mapper.LeetcodeMapper;
import com.moksha.developer_growth_tracker.integration.codeforces.mapper.CodeforcesMapper;


import java.time.LocalDateTime;

@Service
public class DeveloperMetricsService {

    private final ScoreCalculator scoreCalculator;

    private final UserRepository userRepository;

    private final DeveloperMetricsRepository developerMetricsRepository;

    private final DeveloperSyncService developerSyncService;

    private final GithubMapper githubMapper;

    private final LeetcodeMapper leetcodeMapper;

    private final CodeforcesMapper codeforcesMapper;

    private final ProgressHistoryService progressHistoryService;

    private final GoalService goalService;

    public DeveloperMetricsService(UserRepository userRepository,
                                   DeveloperMetricsRepository developerMetricsRepository,
                                   DeveloperSyncService developerSyncService,
                                   GithubMapper githubMapper,
                                   LeetcodeMapper leetcodeMapper,
                                   CodeforcesMapper codeforcesMapper,
                                   ScoreCalculator scoreCalculator,
                                   ProgressHistoryService progressHistoryService,
                                   GoalService goalService) {

        this.userRepository = userRepository;
        this.developerMetricsRepository = developerMetricsRepository;
        this.developerSyncService = developerSyncService;
        this.githubMapper = githubMapper;
        this.leetcodeMapper = leetcodeMapper;
        this.codeforcesMapper = codeforcesMapper;
        this.scoreCalculator = scoreCalculator;
        this.progressHistoryService = progressHistoryService;
        this.goalService = goalService;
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

    public DeveloperMetrics refreshUserMetrics(String email) {

        System.out.println("REFRESH REQUEST FOR: " + email);

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        DeveloperMetrics metrics = developerMetricsRepository
                .findByUser(user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Metrics not found"));

        System.out.println("Current Last Updated: " + metrics.getLastUpdated());

        boolean refresh = needsRefresh(metrics);
        System.out.println("Needs Refresh: " + refresh);

//        if (!refresh) {
//            System.out.println("Skipping refresh.");
//            return metrics;
//        }

        System.out.println("CALLING syncAllPlatforms()");

        developerSyncService.syncAllPlatforms(metrics, user);

        calculateDeveloperScore(metrics);

        metrics.setLastUpdated(LocalDateTime.now());

        developerMetricsRepository.save(metrics);

        progressHistoryService.saveHistory(user, metrics);

        goalService.updateGoalProgress(user, metrics);

        System.out.println("Saved successfully.");

        return metrics;
    }

    // =====================================================
    // Cached GitHub Profile
    // =====================================================

    public GithubProfileDto getGithubProfile(String email) {

        return githubMapper.toResponse(
                getMetrics(email)
        );
    }

// =====================================================
// Cached LeetCode Stats
// =====================================================

    public LeetcodeStatsResponse getLeetcodeStats(String email) {

        return leetcodeMapper.toResponse(
                getMetrics(email)
        );
    }

    // =====================================================
    // Cached Codeforces Profile
    // =====================================================

    public CodeforcesResponse getCodeforcesProfile(String email) {

        return codeforcesMapper.toResponse(
                getMetrics(email)
        );
    }

    // =====================================================
    // Overall Developer Score
    // =====================================================

    private void calculateDeveloperScore(
            DeveloperMetrics metrics) {

        metrics.setDeveloperScore(
                scoreCalculator.calculateDeveloperScore(
                        metrics.getGithubScore(),
                        metrics.getLeetcodeScore(),
                        metrics.getCodeforcesScore()
                )
        );
    }

}