package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.response.DashboardResponse;
import com.moksha.developer_growth_tracker.dto.response.DeveloperAssessmentResponse;
import com.moksha.developer_growth_tracker.dto.response.RoadmapResponse;
import com.moksha.developer_growth_tracker.entity.User;
import org.springframework.stereotype.Component;

@Component
public class DashboardMapper {

    public DashboardResponse toResponse(
            User user,
            DeveloperAssessmentResponse assessment,
            RoadmapResponse roadmap) {

        return new DashboardResponse(
                user.getName(),
                user.getTargetRole(),
                assessment.getDeveloperScore(),
                assessment.getLevel(),
                assessment.getDeveloperType(),
                assessment.getGithubScore(),
                assessment.getLeetcodeScore(),
                assessment.getCodeforcesScore(),
                assessment.getSkillCoverage(),
                assessment.getMissingSkills(),
                roadmap.getRoadmap()
        );
    }
}