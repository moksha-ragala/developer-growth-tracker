package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.request.GoalRequest;
import com.moksha.developer_growth_tracker.dto.response.GoalResponse;
import com.moksha.developer_growth_tracker.entity.*;
import com.moksha.developer_growth_tracker.exception.ResourceAlreadyExistsException;
import com.moksha.developer_growth_tracker.exception.ResourceNotFoundException;
import com.moksha.developer_growth_tracker.mapper.GoalMapper;
import com.moksha.developer_growth_tracker.repository.GoalRepository;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import com.moksha.developer_growth_tracker.util.GoalProgressCalculator;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GoalService {

    private final GoalRepository goalRepository;
    private final UserRepository userRepository;
    private final GoalMapper goalMapper;
    private final GoalProgressCalculator goalProgressCalculator;

    public GoalService(GoalRepository goalRepository,
                       UserRepository userRepository,
                       GoalMapper goalMapper,
                       GoalProgressCalculator goalProgressCalculator) {

        this.goalRepository = goalRepository;
        this.userRepository = userRepository;
        this.goalMapper = goalMapper;
        this.goalProgressCalculator = goalProgressCalculator;
    }

    public GoalResponse createGoal(String email, GoalRequest request) {

        User user = getUser(email);

        if (goalRepository.existsByUserAndTitle(user, request.getTitle())) {
            throw new ResourceAlreadyExistsException(
                    "Goal with this title already exists."
            );
        }

        Goal goal = goalMapper.toEntity(request, user);

        goal = goalRepository.save(goal);

        return goalMapper.toResponse(goal);
    }

    public List<GoalResponse> getGoals(String email) {

        User user = getUser(email);

        return goalRepository.findByUser(user)
                .stream()
                .map(goalMapper::toResponse)
                .collect(Collectors.toList());
    }

    public GoalResponse updateGoal(Long id,
                                   String email,
                                   GoalRequest request) {

        User user = getUser(email);

        Goal goal = goalRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Goal not found."));

        goal.setTitle(request.getTitle());
        goal.setDescription(request.getDescription());
        goal.setGoalType(request.getGoalType());
        goal.setTargetValue(request.getTargetValue());
        goal.setDeadline(request.getDeadline());
        goal.setUpdatedAt(LocalDateTime.now());

        goal = goalRepository.save(goal);

        return goalMapper.toResponse(goal);
    }

    public void deleteGoal(Long id, String email) {

        User user = getUser(email);

        Goal goal = goalRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Goal not found."));

        goalRepository.delete(goal);
    }

    public void updateGoalProgress(User user,
                                   DeveloperMetrics metrics) {

        List<Goal> goals = goalRepository.findByUser(user);

        for (Goal goal : goals) {

            int currentValue = goalProgressCalculator.calculateCurrentValue(
                    goal.getGoalType(),
                    metrics
            );

            goal.setCurrentValue(currentValue);

            if (goal.getTargetValue() <= 0) {

                goal.setProgress(0);

            } else {

                int progress =
                        (currentValue * 100) / goal.getTargetValue();

                goal.setProgress(Math.min(progress, 100));
            }

            if (currentValue <= 0) {

                goal.setStatus(GoalStatus.NOT_STARTED);

            } else if (currentValue >= goal.getTargetValue()) {

                goal.setStatus(GoalStatus.COMPLETED);

            } else {

                goal.setStatus(GoalStatus.IN_PROGRESS);
            }

            goal.setUpdatedAt(LocalDateTime.now());

            goalRepository.save(goal);
        }
    }

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));
    }
}