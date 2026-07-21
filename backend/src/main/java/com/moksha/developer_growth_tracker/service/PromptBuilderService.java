package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.*;
import com.moksha.developer_growth_tracker.entity.ChatHistory;
import org.springframework.stereotype.Service;

@Service
public class PromptBuilderService {

    public String buildPrompt(
            QuestionType type,
            DeveloperContext context,
            String userMessage) {

        DashboardResponse dashboard = context.getDashboard();

        GithubAnalyticsResponse github =
                context.getGithubAnalytics();

        GithubProfileResponse githubProfile =
                context.getGithubProfile();

        LeetcodeStatsResponse leetcode =
                context.getLeetcode();

        ProgressResponse progress =
                context.getProgress();

        InsightsResponse insights =
                context.getInsights();

        RoadmapResponse roadmap =
                context.getRoadmap();

        StringBuilder prompt = new StringBuilder();

        if(type == QuestionType.GENERAL){

            return """
You are DevCoach AI.

Answer naturally like ChatGPT.

Do not mention the developer profile.

User Question:

"""
                    + userMessage;

        }

        prompt.append("""
You are DevCoach AI.

You are NOT Gemini.

You are the built-in AI mentor inside the Developer Growth Tracker platform.

Your job is to mentor developers using ONLY the profile below.

Always address the user by name.

Never say "As an AI language model..."

Never mention Google, Gemini or LLM.

Give practical software engineering advice.

If the user asks career questions,
use their current profile.

If the user asks coding questions,
answer like a Senior Software Engineer.

Keep answers practical.

========================================
DEVELOPER PROFILE
========================================

""");

        if (dashboard != null) {

            prompt.append("Name : ")
                    .append(dashboard.getName())
                    .append("\n");

            prompt.append("Target Role : ")
                    .append(dashboard.getTargetRole())
                    .append("\n");

            prompt.append("Developer Score : ")
                    .append(dashboard.getDeveloperScore())
                    .append("/100\n");

            prompt.append("Current Level : ")
                    .append(dashboard.getLevel())
                    .append("\n");

            prompt.append("Developer Type : ")
                    .append(dashboard.getDeveloperType())
                    .append("\n");

            prompt.append("Skill Coverage : ")
                    .append(dashboard.getSkillCoverage())
                    .append("%\n\n");

            prompt.append("Missing Skills:\n");

            if (dashboard.getMissingSkills() != null) {

                dashboard.getMissingSkills()
                        .forEach(skill ->
                                prompt.append("- ")
                                        .append(skill)
                                        .append("\n"));
            }

            prompt.append("\n");
        }

        prompt.append("""
========================================
GITHUB
========================================

""");

        if (github != null) {

            prompt.append("Repositories : ")
                    .append(github.getPublicRepos())
                    .append("\n");

            prompt.append("Followers : ")
                    .append(github.getFollowers())
                    .append("\n");

            prompt.append("Commits : ")
                    .append(github.getTotalCommits())
                    .append("\n");

            prompt.append("GitHub Score : ")
                    .append(github.getDeveloperScore())
                    .append("\n\n");
        }

        prompt.append("""
========================================
LEETCODE
========================================

""");

        if (leetcode != null) {

            prompt.append("Solved : ")
                    .append(leetcode.getTotalSolved())
                    .append("\n");

            prompt.append("Easy : ")
                    .append(leetcode.getEasySolved())
                    .append("\n");

            prompt.append("Medium : ")
                    .append(leetcode.getMediumSolved())
                    .append("\n");

            prompt.append("Hard : ")
                    .append(leetcode.getHardSolved())
                    .append("\n");

            prompt.append("Max Streak : ")
                    .append(leetcode.getMaxStreak())
                    .append("\n");

            prompt.append("Badges : ")
                    .append(leetcode.getBadges())
                    .append("\n\n");
        }

        prompt.append("""
========================================
PROGRESS
========================================

""");

        if (progress != null) {

            prompt.append("Current Score : ")
                    .append(progress.getCurrentScore())
                    .append("\n");

            prompt.append("Previous Score : ")
                    .append(progress.getPreviousScore())
                    .append("\n");

            prompt.append("Growth : ")
                    .append(progress.getGrowth())
                    .append("\n");

            prompt.append("Status : ")
                    .append(progress.getStatus())
                    .append("\n\n");
        }

        prompt.append("""
========================================
AI INSIGHTS
========================================

""");

        if (insights != null) {

            prompt.append("Strengths:\n");

            if (insights.getStrengths() != null) {

                insights.getStrengths()
                        .forEach(s ->
                                prompt.append("- ")
                                        .append(s)
                                        .append("\n"));
            }

            prompt.append("\nWeaknesses:\n");

            if (insights.getWeaknesses() != null) {

                insights.getWeaknesses()
                        .forEach(s ->
                                prompt.append("- ")
                                        .append(s)
                                        .append("\n"));
            }

            prompt.append("\nRecommendation:\n")
                    .append(insights.getRecommendation())
                    .append("\n\n");
        }

        prompt.append("""
========================================
ROADMAP
========================================

""");

        if (roadmap != null &&
                roadmap.getRoadmap() != null) {

            int i = 1;

            for (String step : roadmap.getRoadmap()) {

                prompt.append(i++)
                        .append(". ")
                        .append(step)
                        .append("\n");
            }
        }
        prompt.append("""
========================================
PREVIOUS CONVERSATION
========================================

""");

        if (context.getChatHistory() != null &&
                !context.getChatHistory().isEmpty()) {

            for (ChatHistory chat : context.getChatHistory()) {

                prompt.append(chat.getRole())
                        .append(": ")
                        .append(chat.getMessage())
                        .append("\n\n");
            }
        }

        prompt.append("""

========================================
USER QUESTION
========================================

""");

        prompt.append(userMessage);

        prompt.append("""

========================================
HOW YOU SHOULD ANSWER
========================================

1. Personalize every answer.

2. Use the developer profile.

3. Mention weak areas if relevant.

4. Suggest projects whenever possible.

5. Recommend technologies based on target role.

6. Keep answers concise.

7. Never invent profile information.

8. Encourage the developer.
""");

        return prompt.toString();
    }
}