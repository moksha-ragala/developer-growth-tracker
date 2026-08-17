package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.response.ProgressHistoryResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.ProgressHistory;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ProgressHistoryMapper {

    public ProgressHistory toEntity(
            User user,
            DeveloperMetrics metrics) {

        return new ProgressHistory(
                user,
                metrics.getGithubScore(),
                metrics.getLeetcodeScore(),
                metrics.getCodeforcesScore(),
                metrics.getDeveloperScore(),
                LocalDateTime.now()
        );
    }

    public ProgressHistoryResponse toResponse(
            ProgressHistory history) {

        return new ProgressHistoryResponse(
                history.getId(),
                history.getGithubScore(),
                history.getLeetcodeScore(),
                history.getCodeforcesScore(),
                history.getDeveloperScore(),
                history.getCreatedAt()
        );
    }
}