package com.moksha.developer_growth_tracker.integration.github.dto;

public class GithubAnalyticsDto {

    private String username;
    private Integer followers;
    private Integer publicRepos;
    private Integer totalCommits;
    private Integer developerScore;

    public GithubAnalyticsDto(
            String username,
            Integer followers,
            Integer publicRepos,
            Integer totalCommits,
            Integer developerScore) {

        this.username = username;
        this.followers = followers;
        this.publicRepos = publicRepos;
        this.totalCommits = totalCommits;
        this.developerScore = developerScore;
    }

    public String getUsername() {
        return username;
    }

    public Integer getFollowers() {
        return followers;
    }

    public Integer getPublicRepos() {
        return publicRepos;
    }

    public Integer getTotalCommits() {
        return totalCommits;
    }

    public Integer getDeveloperScore() {
        return developerScore;
    }

}