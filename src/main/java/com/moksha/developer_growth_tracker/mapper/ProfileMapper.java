package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.response.ProfileResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProfileMapper {

    public ProfileResponse toResponse(
            User user,
            DeveloperMetrics metrics,
            List<String> skills) {

        return new ProfileResponse(
                user.getName(),
                user.getEmail(),
                user.getGithubUsername(),
                user.getLeetcodeUsername(),
                user.getCodeforcesHandle(),
                user.getTargetRole(),

                metrics.getDeveloperScore(),
                metrics.getGithubScore(),
                metrics.getLeetcodeScore(),
                metrics.getCodeforcesScore(),

                skills
        );
    }
}