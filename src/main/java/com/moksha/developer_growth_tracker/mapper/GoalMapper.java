package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.request.GoalRequest;
import com.moksha.developer_growth_tracker.dto.response.GoalResponse;
import com.moksha.developer_growth_tracker.entity.Goal;
import com.moksha.developer_growth_tracker.entity.GoalStatus;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class GoalMapper {

    public Goal toEntity(GoalRequest request, User user) {

        Goal goal = new Goal();

        goal.setTitle(request.getTitle());
        goal.setDescription(request.getDescription());
        goal.setGoalType(request.getGoalType());
        goal.setTargetValue(request.getTargetValue());
        goal.setDeadline(request.getDeadline());

        goal.setCurrentValue(0);
        goal.setProgress(0);
        goal.setStatus(GoalStatus.NOT_STARTED);

        goal.setCreatedAt(LocalDateTime.now());
        goal.setUpdatedAt(LocalDateTime.now());

        goal.setUser(user);

        return goal;
    }

    public GoalResponse toResponse(Goal goal) {

        GoalResponse response = new GoalResponse();

        response.setId(goal.getId());
        response.setTitle(goal.getTitle());
        response.setDescription(goal.getDescription());
        response.setGoalType(goal.getGoalType());

        response.setTargetValue(goal.getTargetValue());
        response.setCurrentValue(goal.getCurrentValue());
        response.setProgress(goal.getProgress());

        response.setStatus(goal.getStatus());

        response.setDeadline(goal.getDeadline());

        response.setCreatedAt(goal.getCreatedAt());
        response.setUpdatedAt(goal.getUpdatedAt());

        return response;
    }
}