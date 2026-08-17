package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.response.ProgressHistoryResponse;
import com.moksha.developer_growth_tracker.service.ProgressHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressHistoryController {

    private final ProgressHistoryService progressHistoryService;

    public ProgressHistoryController(
            ProgressHistoryService progressHistoryService) {

        this.progressHistoryService = progressHistoryService;
    }

    @GetMapping("/history")
    public List<ProgressHistoryResponse> getHistory(
            @RequestParam String email) {

        return progressHistoryService.getHistory(email);
    }

    @GetMapping("/history/weekly")
    public List<ProgressHistoryResponse> getWeeklyHistory(
            @RequestParam String email) {

        return progressHistoryService.getWeeklyHistory(email);
    }

    @GetMapping("/history/monthly")
    public List<ProgressHistoryResponse> getMonthlyHistory(
            @RequestParam String email) {

        return progressHistoryService.getMonthlyHistory(email);
    }
}