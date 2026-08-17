package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.internal.DeveloperContext;
import com.moksha.developer_growth_tracker.dto.response.*;
import com.moksha.developer_growth_tracker.entity.ChatHistory;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubAnalyticsDto;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;
import org.springframework.stereotype.Service;

@Service
public class PromptBuilderService {

    public String buildPrompt(
            QuestionType type,
            DeveloperContext context,
            String userMessage) {

        StringBuilder prompt = new StringBuilder();

        DashboardResponse dashboard =
                context.getDashboard();

        GithubAnalyticsDto githubAnalytics =
                context.getGithubAnalytics();

        GithubProfileDto githubProfile =
                context.getGithubProfile();

        LeetcodeStatsResponse leetcode =
                context.getLeetcode();

        ProgressResponse progress =
                context.getProgress();

        InsightsResponse insights =
                context.getInsights();

        RoadmapResponse roadmap =
                context.getRoadmap();

        CodeforcesResponse codeforces =
                context.getCodeforces();

        // =====================================================
        // SYSTEM INSTRUCTIONS
        // =====================================================

        prompt.append("""
                You are DevCoach AI.

                You are the built-in AI mentor inside the
                Developer Growth Tracker application.

                You must use the developer information provided
                below to answer the user's question.

                Never claim that you do not have access to the
                developer's profile when profile information is
                provided below.

                Never mention Gemini, Google, LLM, or internal AI
                implementation details.

                Always personalize the response using the available
                developer information.

                Never invent information that is not present in
                the developer profile.

                If some information is unavailable, simply do not
                make assumptions about it.

                Address the developer by name whenever the name is
                available.

                For career questions, use the target role, skills,
                scores, strengths, weaknesses, and roadmap.

                For coding questions, answer like a Senior Software
                Engineer while considering the developer's current
                level when relevant.

                Keep answers practical, useful, and reasonably concise.

                =====================================================
                DEVELOPER PROFILE
                =====================================================

                """);

        // =====================================================
        // BASIC PROFILE
        // =====================================================

        if (dashboard != null) {

            prompt.append("Name: ")
                    .append(value(dashboard.getName()))
                    .append("\n");

            prompt.append("Target Role: ")
                    .append(value(dashboard.getTargetRole()))
                    .append("\n");

            prompt.append("Developer Score: ")
                    .append(value(dashboard.getDeveloperScore()))
                    .append("/100\n");

            prompt.append("Current Level: ")
                    .append(value(dashboard.getLevel()))
                    .append("\n");

            prompt.append("Developer Type: ")
                    .append(value(dashboard.getDeveloperType()))
                    .append("\n");

            prompt.append("Skill Coverage: ")
                    .append(value(dashboard.getSkillCoverage()))
                    .append("%\n");

            prompt.append("\nMissing Skills:\n");

            if (dashboard.getMissingSkills() != null
                    && !dashboard.getMissingSkills().isEmpty()) {

                for (String skill :
                        dashboard.getMissingSkills()) {

                    prompt.append("- ")
                            .append(skill)
                            .append("\n");
                }

            } else {

                prompt.append("- None\n");
            }

            prompt.append("\n");
        }

        // =====================================================
        // GITHUB
        // =====================================================

        prompt.append("""
                =====================================================
                GITHUB
                =====================================================

                """);

        if (githubProfile != null) {

            prompt.append("Username: ")
                    .append(value(githubProfile.getLogin()))
                    .append("\n");

            prompt.append("Bio: ")
                    .append(value(githubProfile.getBio()))
                    .append("\n");

            prompt.append("Followers: ")
                    .append(value(githubProfile.getFollowers()))
                    .append("\n");

            prompt.append("Following: ")
                    .append(value(githubProfile.getFollowing()))
                    .append("\n");

            prompt.append("Public Repositories: ")
                    .append(value(githubProfile.getPublic_repos()))
                    .append("\n");

            prompt.append("Profile URL: ")
                    .append(value(githubProfile.getHtml_url()))
                    .append("\n");
        }

        if (githubAnalytics != null) {

            prompt.append("GitHub Score: ")
                    .append(value(githubAnalytics.getDeveloperScore()))
                    .append("\n");

            prompt.append("Total Commits: ")
                    .append(value(githubAnalytics.getTotalCommits()))
                    .append("\n");
        }

        prompt.append("\n");

        // =====================================================
        // LEETCODE
        // =====================================================

        prompt.append("""
                =====================================================
                LEETCODE
                =====================================================

                """);

        if (leetcode != null) {

            prompt.append("Total Solved: ")
                    .append(value(leetcode.getTotalSolved()))
                    .append("\n");

            prompt.append("Easy Solved: ")
                    .append(value(leetcode.getEasySolved()))
                    .append("\n");

            prompt.append("Medium Solved: ")
                    .append(value(leetcode.getMediumSolved()))
                    .append("\n");

            prompt.append("Hard Solved: ")
                    .append(value(leetcode.getHardSolved()))
                    .append("\n");

            prompt.append("Ranking: ")
                    .append(value(leetcode.getRanking()))
                    .append("\n");

            prompt.append("Reputation: ")
                    .append(value(leetcode.getReputation()))
                    .append("\n");

            prompt.append("Badges: ")
                    .append(value(leetcode.getBadges()))
                    .append("\n");

            prompt.append("Active Days: ")
                    .append(value(leetcode.getActiveDays()))
                    .append("\n");

            prompt.append("Maximum Streak: ")
                    .append(value(leetcode.getMaxStreak()))
                    .append("\n");
        }

        prompt.append("\n");

        // =====================================================
        // CODEFORCES
        // =====================================================

        prompt.append("""
                =====================================================
                CODEFORCES
                =====================================================

                """);

        if (codeforces != null) {

            prompt.append("Handle: ")
                    .append(value(codeforces.getHandle()))
                    .append("\n");

            prompt.append("Rating: ")
                    .append(value(codeforces.getRating()))
                    .append("\n");

            prompt.append("Rank: ")
                    .append(value(codeforces.getRank()))
                    .append("\n");

            prompt.append("Maximum Rating: ")
                    .append(value(codeforces.getMaxRating()))
                    .append("\n");
        }

        prompt.append("\n");

        // =====================================================
        // PROGRESS
        // =====================================================

        prompt.append("""
                =====================================================
                PROGRESS
                =====================================================

                """);

        if (progress != null) {

            prompt.append("Current Score: ")
                    .append(value(progress.getCurrentScore()))
                    .append("\n");

            prompt.append("Previous Score: ")
                    .append(value(progress.getPreviousScore()))
                    .append("\n");

            prompt.append("Growth: ")
                    .append(value(progress.getGrowth()))
                    .append("\n");

            prompt.append("Status: ")
                    .append(value(progress.getStatus()))
                    .append("\n");
        }

        prompt.append("\n");

        // =====================================================
        // INSIGHTS
        // =====================================================

        prompt.append("""
                =====================================================
                INSIGHTS
                =====================================================

                """);

        if (insights != null) {

            prompt.append("Strengths:\n");

            if (insights.getStrengths() != null) {

                for (String skill :
                        insights.getStrengths()) {

                    prompt.append("- ")
                            .append(skill)
                            .append("\n");
                }
            }

            prompt.append("\nWeaknesses:\n");

            if (insights.getWeaknesses() != null) {

                for (String skill :
                        insights.getWeaknesses()) {

                    prompt.append("- ")
                            .append(skill)
                            .append("\n");
                }
            }

            prompt.append("\nRecommendation:\n")
                    .append(value(insights.getRecommendation()))
                    .append("\n");

            prompt.append("Estimated Months To Next Level: ")
                    .append(value(
                            insights.getEstimatedMonthsToNextLevel()
                    ))
                    .append("\n");
        }

        prompt.append("\n");

        // =====================================================
        // ROADMAP
        // =====================================================

        prompt.append("""
                =====================================================
                ROADMAP
                =====================================================

                """);

        if (roadmap != null
                && roadmap.getRoadmap() != null
                && !roadmap.getRoadmap().isEmpty()) {

            int index = 1;

            for (String step :
                    roadmap.getRoadmap()) {

                prompt.append(index++)
                        .append(". ")
                        .append(step)
                        .append("\n");
            }

        } else {

            prompt.append("No roadmap data available.\n");
        }

        prompt.append("\n");

        // =====================================================
        // PREVIOUS CONVERSATION
        // =====================================================

        prompt.append("""
                =====================================================
                PREVIOUS CONVERSATION
                =====================================================

                """);

        if (context.getChatHistory() != null
                && !context.getChatHistory().isEmpty()) {

            for (ChatHistory chat :
                    context.getChatHistory()) {

                prompt.append(chat.getRole())
                        .append(": ")
                        .append(chat.getMessage())
                        .append("\n");
            }

        } else {

            prompt.append("No previous conversation.\n");
        }

        // =====================================================
        // QUESTION TYPE
        // =====================================================

        prompt.append("""

                =====================================================
                QUESTION TYPE
                =====================================================

                """);

        prompt.append(value(type))
                .append("\n\n");

        // =====================================================
        // USER QUESTION
        // =====================================================

        prompt.append("""
                =====================================================
                USER QUESTION
                =====================================================

                """);

        prompt.append(userMessage);

        // =====================================================
        // ANSWER RULES
        // =====================================================

        prompt.append("""

                =====================================================
                ANSWER RULES
                =====================================================

                1. Directly answer the user's question.

                2. Use the developer profile above whenever relevant.

                3. Do not claim that profile information is unavailable
                   when it is present above.

                4. Do not invent GitHub, LeetCode, Codeforces,
                   skill, or career information.

                5. If discussing career development, relate the
                   answer to the target role.

                6. If discussing weaknesses, use the actual missing
                   skills and available insights.

                7. If recommending technologies, prioritize skills
                   relevant to the target role.

                8. If suggesting projects, suggest projects that
                   address the developer's missing skills.

                9. If discussing coding, provide technically accurate
                   and practical guidance.

                10. Keep the response clear and concise.

                11. Encourage the developer without giving generic
                    motivational filler.

                """);

        return prompt.toString();
    }

    private String value(Object value) {

        return value == null
                ? "Not available"
                : String.valueOf(value);
    }
}