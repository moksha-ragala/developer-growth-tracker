package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.response.DeveloperAssessmentResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AssessmentMapper {

    public DeveloperAssessmentResponse toResponse(
            String role,
            int skillCoverage,
            String level,
            String developerType,
            int githubScore,
            int leetcodeScore,
            int codeforcesScore,
            int hackerrankScore,
            int developerScore,
            String nextLevel,
            List<String> missingSkills) {

        return new DeveloperAssessmentResponse(
                role,
                skillCoverage,
                level,
                developerType,
                githubScore,
                leetcodeScore,
                codeforcesScore,
                hackerrankScore,
                developerScore,
                nextLevel,
                missingSkills
        );
    }
}