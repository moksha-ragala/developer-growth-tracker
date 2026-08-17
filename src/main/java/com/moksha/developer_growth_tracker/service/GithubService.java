package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.integration.github.client.GithubApiClient;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubAnalyticsDto;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;
import com.moksha.developer_growth_tracker.integration.github.mapper.GithubMapper;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.util.ScoreCalculator;
import org.springframework.stereotype.Service;

@Service
public class GithubService {

    private final GithubMapper githubMapper;

    private final GithubApiClient githubApiClient;

    private final ScoreCalculator scoreCalculator;

    public GithubService(
            GithubApiClient githubApiClient,
            GithubMapper githubMapper,
            ScoreCalculator scoreCalculator) {

        this.githubApiClient = githubApiClient;
        this.githubMapper = githubMapper;
        this.scoreCalculator = scoreCalculator;
    }

    /**
     * Fetches a GitHub profile using GithubApiClient.
     */
    public GithubProfileDto getGithubProfile(String username) {

        return githubApiClient.fetchUserProfile(username);
    }

    /**
     * Calculates analytics from an already fetched GitHub profile.
     */
    public GithubAnalyticsDto calculateAnalytics(
            GithubProfileDto profile) {

        int score = scoreCalculator.calculateGithubScore(
                profile.getPublic_repos(),
                profile.getFollowers(),
                profile.getBio()
        );

        return new GithubAnalyticsDto(
                profile.getLogin(),
                profile.getFollowers(),
                profile.getPublic_repos(),
                0,
                score
        );
    }

    /**
     * Fetches profile and returns calculated analytics.
     */
    public GithubAnalyticsDto getAnalytics(
            String username) {

        GithubProfileDto profile =
                getGithubProfile(username);

        return calculateAnalytics(profile);
    }

    /**
     * Returns only the GitHub score.
     */
    public int calculateGithubScore(
            String username) {

        try {

            return getAnalytics(username)
                    .getDeveloperScore();

        } catch (Exception e) {

            System.out.println(
                    "GitHub Analytics Error: "
                            + e.getMessage()
            );

            return 0;
        }
    }

    public void syncGithubProfile(
            DeveloperMetrics metrics) {

        if (metrics.getUser() == null) {
            return;
        }

        String username =
                metrics.getUser().getGithubUsername();

        if (username == null || username.isBlank()) {
            return;
        }

        GithubProfileDto profile =
                getGithubProfile(username);

        GithubAnalyticsDto analytics =
                calculateAnalytics(profile);

        githubMapper.toEntity(
                profile,
                analytics,
                metrics
        );
    }
}