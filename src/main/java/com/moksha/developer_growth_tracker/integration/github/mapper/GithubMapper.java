package com.moksha.developer_growth_tracker.integration.github.mapper;

import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubAnalyticsDto;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;
import org.springframework.stereotype.Component;

@Component
public class GithubMapper {

    /**
     * Cached Entity -> Response DTO
     */
    public GithubProfileDto toResponse(
            DeveloperMetrics metrics) {

        GithubProfileDto response =
                new GithubProfileDto();

        response.setLogin(metrics.getGithubLogin());
        response.setBio(metrics.getGithubBio());

        response.setFollowers(metrics.getGithubFollowers());
        response.setFollowing(metrics.getGithubFollowing());

        response.setPublic_repos(
                metrics.getGithubRepositories()
        );

        response.setHtml_url(
                metrics.getGithubProfileUrl()
        );

        return response;
    }

    /**
     * GitHub API -> Entity
     */
    public void toEntity(
            GithubProfileDto profile,
            GithubAnalyticsDto analytics,
            DeveloperMetrics metrics) {

        metrics.setGithubLogin(
                profile.getLogin()
        );

        metrics.setGithubBio(
                profile.getBio()
        );

        metrics.setGithubProfileUrl(
                profile.getHtml_url()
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
    }
}