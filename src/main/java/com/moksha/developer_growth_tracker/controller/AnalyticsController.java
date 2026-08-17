package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.response.AnalyticsResponse;
import com.moksha.developer_growth_tracker.service.AnalyticsService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(
            AnalyticsService analyticsService) {

        this.analyticsService = analyticsService;
    }

    @GetMapping
    public AnalyticsResponse getAnalytics(
            Authentication authentication) {

        return analyticsService.getAnalytics(
                authentication.getName());
    }
}