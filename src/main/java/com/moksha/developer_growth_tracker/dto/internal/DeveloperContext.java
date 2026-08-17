package com.moksha.developer_growth_tracker.dto.internal;

import com.moksha.developer_growth_tracker.dto.response.*;
import com.moksha.developer_growth_tracker.entity.ChatHistory;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubAnalyticsDto;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;

import java.util.List;

public class DeveloperContext {

    private DashboardResponse dashboard;

    private GithubAnalyticsDto githubAnalytics;

    private GithubProfileDto githubProfile;

    private LeetcodeStatsResponse leetcode;

    private CodeforcesResponse codeforces;

    private ProgressResponse progress;

    private InsightsResponse insights;

    private RoadmapResponse roadmap;

    private List<ChatHistory> chatHistory;

    public DashboardResponse getDashboard() {
        return dashboard;
    }

    public void setDashboard(DashboardResponse dashboard) {
        this.dashboard = dashboard;
    }

    public GithubAnalyticsDto getGithubAnalytics() {
        return githubAnalytics;
    }

    public void setGithubAnalytics(GithubAnalyticsDto githubAnalytics) {
        this.githubAnalytics = githubAnalytics;
    }

    public GithubProfileDto getGithubProfile() {
        return githubProfile;
    }

    public void setGithubProfile(GithubProfileDto githubProfile) {
        this.githubProfile = githubProfile;
    }

    public LeetcodeStatsResponse getLeetcode() {
        return leetcode;
    }

    public void setLeetcode(LeetcodeStatsResponse leetcode) {
        this.leetcode = leetcode;
    }

    public CodeforcesResponse getCodeforces() {
        return codeforces;
    }

    public void setCodeforces(CodeforcesResponse codeforces) {
        this.codeforces = codeforces;
    }

    public ProgressResponse getProgress() {
        return progress;
    }

    public void setProgress(ProgressResponse progress) {
        this.progress = progress;
    }

    public InsightsResponse getInsights() {
        return insights;
    }

    public void setInsights(InsightsResponse insights) {
        this.insights = insights;
    }

    public RoadmapResponse getRoadmap() {
        return roadmap;
    }

    public void setRoadmap(RoadmapResponse roadmap) {
        this.roadmap = roadmap;
    }

    public List<ChatHistory> getChatHistory() {
        return chatHistory;
    }

    public void setChatHistory(List<ChatHistory> chatHistory) {
        this.chatHistory = chatHistory;
    }
}