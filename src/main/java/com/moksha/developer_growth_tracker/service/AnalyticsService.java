package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.AnalyticsResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.ProgressHistory;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.mapper.AnalyticsMapper;
import com.moksha.developer_growth_tracker.repository.ProgressHistoryRepository;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

    private final DeveloperMetricsService developerMetricsService;
    private final UserRepository userRepository;
    private final ProgressHistoryRepository progressHistoryRepository;
    private final UserSkillService userSkillService;
    private final AnalyticsMapper analyticsMapper;

    public AnalyticsService(
            DeveloperMetricsService developerMetricsService,
            UserRepository userRepository,
            ProgressHistoryRepository progressHistoryRepository,
            UserSkillService userSkillService,
            AnalyticsMapper analyticsMapper) {

        this.developerMetricsService = developerMetricsService;
        this.userRepository = userRepository;
        this.progressHistoryRepository = progressHistoryRepository;
        this.userSkillService = userSkillService;
        this.analyticsMapper = analyticsMapper;
    }

    public AnalyticsResponse getAnalytics(String email) {

        DeveloperMetrics metrics =
                developerMetricsService.getMetrics(email);

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<ProgressHistory> history =
                progressHistoryRepository.findByUserOrderByCreatedAtDesc(user);

        int weeklyGrowth = calculateGrowth(history, 7);
        int monthlyGrowth = calculateGrowth(history, 30);

        List<String> skills =
                userSkillService.getUserSkills(user);

        int totalSkills = skills.size();

        // Temporary assumption: 20 important developer skills
        int skillCoverage = (totalSkills * 100) / 20;

        return analyticsMapper.toResponse(
                metrics,
                weeklyGrowth,
                monthlyGrowth,
                strongestPlatform(metrics),
                weakestPlatform(metrics),
                totalSkills,
                Math.min(skillCoverage, 100),
                developerLevel(metrics.getDeveloperScore())
        );
    }

    private int calculateGrowth(
            List<ProgressHistory> history,
            int limit) {

        if (history.size() < 2) {
            return 0;
        }

        int index = Math.min(limit - 1, history.size() - 1);

        return history.get(0).getDeveloperScore()
                - history.get(index).getDeveloperScore();
    }

    private String strongestPlatform(
            DeveloperMetrics metrics) {

        int github = metrics.getGithubScore();
        int leetcode = metrics.getLeetcodeScore();
        int codeforces = metrics.getCodeforcesScore();

        if (github >= leetcode && github >= codeforces)
            return "GitHub";

        if (leetcode >= github && leetcode >= codeforces)
            return "LeetCode";

        return "Codeforces";
    }

    private String weakestPlatform(
            DeveloperMetrics metrics) {

        int github = metrics.getGithubScore();
        int leetcode = metrics.getLeetcodeScore();
        int codeforces = metrics.getCodeforcesScore();

        if (github <= leetcode && github <= codeforces)
            return "GitHub";

        if (leetcode <= github && leetcode <= codeforces)
            return "LeetCode";

        return "Codeforces";
    }

    private String developerLevel(int score) {

        if (score >= 80)
            return "Expert";

        if (score >= 60)
            return "Advanced";

        if (score >= 40)
            return "Intermediate";

        return "Beginner";
    }
}