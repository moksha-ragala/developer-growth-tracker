package com.moksha.developer_growth_tracker.service;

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

    private void calculateDeveloperScore(
            DeveloperMetrics metrics) {

        int score =
                metrics.getGithubScore()
                        + metrics.getLeetcodeScore()
                        + metrics.getCodeforcesScore();

        metrics.setDeveloperScore(score / 3);
    }

}