package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.response.CodeforcesResponse;
import com.moksha.developer_growth_tracker.service.DeveloperMetricsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/codeforces")
public class CodeforcesController {

    private final DeveloperMetricsService developerMetricsService;

    public CodeforcesController(
            DeveloperMetricsService developerMetricsService) {

        this.developerMetricsService =
                developerMetricsService;
    }

    @GetMapping("/{email}")
    public CodeforcesResponse profile(
            @PathVariable String email) {

        return developerMetricsService
                .getCodeforcesProfile(email);
    }
}