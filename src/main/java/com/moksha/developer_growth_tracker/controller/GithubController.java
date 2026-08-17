package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.integration.github.dto.GithubAnalyticsDto;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.service.DeveloperMetricsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/github")
public class GithubController {

    private final DeveloperMetricsService developerMetricsService;

    public GithubController(
            DeveloperMetricsService developerMetricsService) {

        this.developerMetricsService = developerMetricsService;
    }

    @GetMapping("/{email}")
    public GithubProfileDto getProfile(
            @PathVariable String email) {

        return developerMetricsService
                .getGithubProfile(email);
    }

    @GetMapping("/analytics/{email}")
    public GithubAnalyticsDto analytics(
            @PathVariable String email) {

        DeveloperMetrics metrics =
                developerMetricsService.getMetrics(email);

        return new GithubAnalyticsDto(
                metrics.getGithubLogin(),
                metrics.getGithubFollowers(),
                metrics.getGithubRepositories(),
                0,
                metrics.getGithubScore()
        );
    }
}