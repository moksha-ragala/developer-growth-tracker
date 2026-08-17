package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.response.LeetcodeStatsResponse;
import com.moksha.developer_growth_tracker.service.DeveloperMetricsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leetcode")
public class LeetcodeController {

    private final DeveloperMetricsService developerMetricsService;

    public LeetcodeController(
            DeveloperMetricsService developerMetricsService) {

        this.developerMetricsService = developerMetricsService;
    }

    @GetMapping("/{email}")
    public LeetcodeStatsResponse profile(
            @PathVariable String email) {

        return developerMetricsService
                .getLeetcodeStats(email);
    }
}