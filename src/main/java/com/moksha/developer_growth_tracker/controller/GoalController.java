package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.request.GoalRequest;
import com.moksha.developer_growth_tracker.dto.response.GoalResponse;
import com.moksha.developer_growth_tracker.service.GoalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }

    @PostMapping
    public ResponseEntity<GoalResponse> createGoal(
            @RequestParam String email,
            @Valid @RequestBody GoalRequest request) {

        GoalResponse response =
                goalService.createGoal(email, request);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<GoalResponse>> getGoals(
            @RequestParam String email) {

        List<GoalResponse> response =
                goalService.getGoals(email);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GoalResponse> updateGoal(
            @PathVariable Long id,
            @RequestParam String email,
            @Valid @RequestBody GoalRequest request) {

        GoalResponse response =
                goalService.updateGoal(
                        id,
                        email,
                        request
                );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(
            @PathVariable Long id,
            @RequestParam String email) {

        goalService.deleteGoal(
                id,
                email
        );

        return ResponseEntity.noContent().build();
    }
}