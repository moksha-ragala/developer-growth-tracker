package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.DeveloperAssessmentResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AssessmentService {

    private final UserRepository userRepository;

    private final SkillMatrixService skillMatrixService;

    private final DeveloperMetricsService developerMetricsService;

    public AssessmentService(
            UserRepository userRepository,
            SkillMatrixService skillMatrixService,
            DeveloperMetricsService developerMetricsService) {

        this.userRepository = userRepository;
        this.skillMatrixService = skillMatrixService;
        this.developerMetricsService = developerMetricsService;
    }

    public DeveloperAssessmentResponse assess(
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        DeveloperMetrics metrics =
                developerMetricsService
                        .refreshUserMetrics(email);

        String role = user.getTargetRole();

        List<String> requiredSkills =
                skillMatrixService.getRequiredSkills(role);

        List<String> currentSkills = List.of(
                "Java",
                "Spring Boot",
                "MySQL"
        );

        List<String> missingSkills =
                new ArrayList<>(requiredSkills);

        missingSkills.removeAll(currentSkills);

        int skillCoverage =
                (currentSkills.size() * 100)
                        / requiredSkills.size();

        int githubScore =
                metrics.getGithubScore();

        int leetcodeScore =
                metrics.getLeetcodeScore();

        int codeforcesScore =
                metrics.getCodeforcesScore();

        int hackerrankScore = 50;

        int total =
                githubScore +
                        leetcodeScore +
                        codeforcesScore;

        int sources = 0;

        if (githubScore > 0) {
            sources++;
        }

        if (leetcodeScore > 0) {
            sources++;
        }

        if (codeforcesScore > 0) {
            sources++;
        }

        int developerScore =
                sources > 0
                        ? total / sources
                        : 0;

        String level;
        String nextLevel;

        if (skillCoverage < 40) {

            level = "Beginner";
            nextLevel = "Intermediate";

        } else if (skillCoverage < 75) {

            level = "Intermediate";
            nextLevel = "Advanced";

        } else {

            level = "Advanced";
            nextLevel = "Expert";
        }

        String developerType;

        if (githubScore >= 70 &&
                leetcodeScore >= 70) {

            developerType =
                    "Full Stack Problem Solver";

        } else if (leetcodeScore >= 70) {

            developerType =
                    "DSA Specialist";

        } else if (githubScore >= 70) {

            developerType =
                    "Project Builder";

        } else {

            developerType =
                    "Java Full Stack Builder";
        }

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