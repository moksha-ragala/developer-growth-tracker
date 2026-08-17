package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.DeveloperAssessmentResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import com.moksha.developer_growth_tracker.mapper.AssessmentMapper;
import com.moksha.developer_growth_tracker.service.UserSkillService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AssessmentService {

    private final UserRepository userRepository;

    private final SkillMatrixService skillMatrixService;

    private final DeveloperMetricsService developerMetricsService;

    private final AssessmentMapper assessmentMapper;

    private final UserSkillService userSkillService;

    public AssessmentService(
            UserRepository userRepository,
            SkillMatrixService skillMatrixService,
            DeveloperMetricsService developerMetricsService,
            AssessmentMapper assessmentMapper,
            UserSkillService userSkillService) {

        this.userRepository = userRepository;
        this.skillMatrixService = skillMatrixService;
        this.developerMetricsService = developerMetricsService;
        this.assessmentMapper = assessmentMapper;
        this.userSkillService = userSkillService;
    }

    private List<String> getCurrentSkills(User user) {

        return List.of(
                "Java",
                "Spring Boot",
                "MySQL"
        );
    }

    private List<String> getMissingSkills(
            List<String> requiredSkills,
            List<String> currentSkills) {

        List<String> missing =
                new ArrayList<>(requiredSkills);

        missing.removeAll(currentSkills);

        return missing;
    }

    private int calculateSkillCoverage(
            List<String> requiredSkills,
            List<String> currentSkills) {

        if (requiredSkills.isEmpty()) {
            return 100;
        }

        return (currentSkills.size() * 100)
                / requiredSkills.size();
    }

    private int calculateDeveloperScore(
            int github,
            int leetcode,
            int codeforces) {

        int total = github + leetcode + codeforces;

        int sources = 0;

        if (github > 0) sources++;
        if (leetcode > 0) sources++;
        if (codeforces > 0) sources++;

        return sources > 0 ? total / sources : 0;
    }

    private String determineLevel(
            int skillCoverage) {

        if (skillCoverage < 40) {
            return "Beginner";
        }

        if (skillCoverage < 75) {
            return "Intermediate";
        }

        return "Advanced";
    }

    private String determineNextLevel(
            String level) {

        return switch (level) {
            case "Beginner" -> "Intermediate";
            case "Intermediate" -> "Advanced";
            default -> "Expert";
        };
    }

    private String determineDeveloperType(
            int githubScore,
            int leetcodeScore) {

        if (githubScore >= 70 &&
                leetcodeScore >= 70) {
            return "Full Stack Problem Solver";
        }

        if (leetcodeScore >= 70) {
            return "DSA Specialist";
        }

        if (githubScore >= 70) {
            return "Project Builder";
        }

        return "Java Full Stack Builder";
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
        List<String> currentSkills =
                userSkillService.getUserSkills(user);

        List<String> missingSkills =
                getMissingSkills(requiredSkills, currentSkills);

        int skillCoverage =
                calculateSkillCoverage(requiredSkills, currentSkills);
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
                calculateDeveloperScore(
                        githubScore,
                        leetcodeScore,
                        codeforcesScore
                );

        String level =
                determineLevel(skillCoverage);

        String nextLevel =
                determineNextLevel(level);

        String developerType =
                determineDeveloperType(
                        githubScore,
                        leetcodeScore
                );

        return assessmentMapper.toResponse(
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