package com.moksha.developer_growth_tracker.util;

import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.GoalType;
import org.springframework.stereotype.Component;

@Component
public class GoalProgressCalculator {

    public int calculateCurrentValue(
            GoalType goalType,
            DeveloperMetrics metrics) {

        if (metrics == null) {
            return 0;
        }

        switch (goalType) {

            case GITHUB:
                return metrics.getGithubRepositories() != null
                        ? metrics.getGithubRepositories()
                        : 0;

            case LEETCODE:
                return metrics.getLeetcodeTotal() != null
                        ? metrics.getLeetcodeTotal()
                        : 0;

            case CODEFORCES:
                return metrics.getCodeforcesRating() != null
                        ? metrics.getCodeforcesRating()
                        : 0;

            case DEVELOPER_SCORE:
                return metrics.getDeveloperScore() != null
                        ? metrics.getDeveloperScore()
                        : 0;

            case CUSTOM:
            default:
                return 0;
        }
    }
}