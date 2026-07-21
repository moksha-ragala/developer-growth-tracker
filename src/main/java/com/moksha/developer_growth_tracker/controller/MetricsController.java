package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.service.DeveloperMetricsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metrics")
@CrossOrigin
public class MetricsController {

    private final DeveloperMetricsService developerMetricsService;

    public MetricsController(
            DeveloperMetricsService developerMetricsService) {

        this.developerMetricsService = developerMetricsService;
    }

    @PostMapping("/refresh/{email}")
    public DeveloperMetrics refreshMetrics(
            @PathVariable String email) {

        return developerMetricsService
                .refreshUserMetrics(email);

    }

}