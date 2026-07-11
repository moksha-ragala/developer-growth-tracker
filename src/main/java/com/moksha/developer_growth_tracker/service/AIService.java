package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.*;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final DashboardService dashboardService;
    private final UserService userService;
    private final GithubService githubService;
    private final LeetcodeService leetcodeService;
    private final ProgressService progressService;
    private final InsightsService insightsService;
    private final RoadmapService roadmapService;
    private final PromptBuilderService promptBuilderService;
    private final GeminiService geminiService;
    private final ChatHistoryService chatHistoryService;
    private final QuestionClassifierService classifierService;

    public AIService(
            DashboardService dashboardService,
            UserService userService,
            GithubService githubService,
            LeetcodeService leetcodeService,
            ProgressService progressService,
            InsightsService insightsService,
            RoadmapService roadmapService,
            PromptBuilderService promptBuilderService,
            GeminiService geminiService, ChatHistoryService chatHistoryService, QuestionClassifierService classifierService) {

        this.dashboardService = dashboardService;
        this.userService = userService;
        this.githubService = githubService;
        this.leetcodeService = leetcodeService;
        this.progressService = progressService;
        this.insightsService = insightsService;
        this.roadmapService = roadmapService;
        this.promptBuilderService = promptBuilderService;
        this.geminiService = geminiService;
        this.chatHistoryService = chatHistoryService;
        this.classifierService = classifierService;
    }

    public String chat(
            String email,
            String message) {

        chatHistoryService
                .saveUserMessage(
                        email,
                        message
                );

        QuestionType type =
                classifierService.classify(message);

        DeveloperContext context =
                buildContext(email);

        String prompt =
                promptBuilderService.buildPrompt(
                        type,
                        context,
                        message
                );

        String reply =
                geminiService
                        .askGemini(prompt);

        chatHistoryService
                .saveAIMessage(
                        email,
                        reply
                );

        return reply;
    }

    private DeveloperContext buildContext(
            String email) {

        DeveloperContext context =
                new DeveloperContext();

        DashboardResponse dashboard =
                dashboardService.getDashboard(email);

        context.setDashboard(dashboard);

        try {

            RoadmapResponse roadmap =
                    roadmapService.generateRoadmap(email);

            context.setRoadmap(roadmap);

        } catch (Exception ignored) {
        }

        try {

            ProgressResponse progress =
                    progressService.getProgress(email);

            context.setProgress(progress);

        } catch (Exception ignored) {
        }

        try {

            InsightsResponse insights =
                    insightsService.getInsights(email);

            context.setInsights(insights);

        } catch (Exception ignored) {
        }

        try {

            ProfileResponse profile =
                    userService.getProfile(email);

            if (profile.getGithubUsername() != null) {

                context.setGithubProfile(

                        githubService.getGithubProfile(
                                profile.getGithubUsername()
                        )
                );

                context.setGithubAnalytics(

                        githubService.getAnalytics(
                                profile.getGithubUsername()
                        )
                );
            }

            if (profile.getLeetcodeUsername() != null) {

                context.setLeetcode(

                        leetcodeService.getStats(
                                profile.getLeetcodeUsername()
                        )
                );
            }

        } catch (Exception ignored) {
        }

        context.setChatHistory(

                chatHistoryService
                        .getRecentMessages(email)
        );

        return context;
    }

}