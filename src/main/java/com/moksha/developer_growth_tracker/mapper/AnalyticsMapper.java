package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.response.AnalyticsResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import org.springframework.stereotype.Component;

@Component
public class AnalyticsMapper {

    public AnalyticsResponse toResponse(
            DeveloperMetrics metrics,
            Integer weeklyGrowth,
            Integer monthlyGrowth,
            String strongestPlatform,
            String weakestPlatform,
            Integer totalSkills,
            Integer skillCoverage,
            String developerLevel) {

        return new AnalyticsResponse(
                metrics.getDeveloperScore(),
                metrics.getGithubScore(),
                metrics.getLeetcodeScore(),
                metrics.getCodeforcesScore(),
                weeklyGrowth,
                monthlyGrowth,
                strongestPlatform,
                weakestPlatform,
                totalSkills,
                skillCoverage,
                developerLevel
        );
    }
}