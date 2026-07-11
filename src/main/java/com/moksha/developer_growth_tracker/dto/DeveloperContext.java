package com.moksha.developer_growth_tracker.dto;

import com.moksha.developer_growth_tracker.entity.ChatHistory;
import java.util.List;

public class DeveloperContext {

    private DashboardResponse dashboard;

    private GithubAnalyticsResponse githubAnalytics;

    private GithubProfileResponse githubProfile;

    private LeetcodeStatsResponse leetcode;

    private ProgressResponse progress;

    private InsightsResponse insights;

    private RoadmapResponse roadmap;

    public List<ChatHistory> getChatHistory() {
        return chatHistory;
    }

    public void setChatHistory(List<ChatHistory> chatHistory) {
        this.chatHistory = chatHistory;
    }

    private List<ChatHistory> chatHistory;

    public DashboardResponse getDashboard() {
        return dashboard;
    }

    public void setDashboard(DashboardResponse dashboard) {
        this.dashboard = dashboard;
    }

    public GithubAnalyticsResponse getGithubAnalytics() {
        return githubAnalytics;
    }

    public void setGithubAnalytics(
            GithubAnalyticsResponse githubAnalytics) {

        this.githubAnalytics = githubAnalytics;
    }

    public GithubProfileResponse getGithubProfile() {
        return githubProfile;
    }

    public void setGithubProfile(
            GithubProfileResponse githubProfile) {

        this.githubProfile = githubProfile;
    }

    public LeetcodeStatsResponse getLeetcode() {
        return leetcode;
    }

    public void setLeetcode(
            LeetcodeStatsResponse leetcode) {

        this.leetcode = leetcode;
    }

    public ProgressResponse getProgress() {
        return progress;
    }

    public void setProgress(
            ProgressResponse progress) {

        this.progress = progress;
    }

    public InsightsResponse getInsights() {
        return insights;
    }

    public void setInsights(
            InsightsResponse insights) {

        this.insights = insights;
    }

    public RoadmapResponse getRoadmap() {
        return roadmap;
    }

    public void setRoadmap(
            RoadmapResponse roadmap) {

        this.roadmap = roadmap;
    }
}