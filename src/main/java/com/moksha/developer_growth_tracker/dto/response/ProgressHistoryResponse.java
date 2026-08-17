package com.moksha.developer_growth_tracker.dto.response;

import java.time.LocalDateTime;

public class ProgressHistoryResponse {

    private Long id;

    private Integer githubScore;

    private Integer leetcodeScore;

    private Integer codeforcesScore;

    private Integer developerScore;

    private LocalDateTime createdAt;

    public ProgressHistoryResponse(
            Long id,
            Integer githubScore,
            Integer leetcodeScore,
            Integer codeforcesScore,
            Integer developerScore,
            LocalDateTime createdAt) {

        this.id = id;
        this.githubScore = githubScore;
        this.leetcodeScore = leetcodeScore;
        this.codeforcesScore = codeforcesScore;
        this.developerScore = developerScore;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Integer getGithubScore() {
        return githubScore;
    }

    public Integer getLeetcodeScore() {
        return leetcodeScore;
    }

    public Integer getCodeforcesScore() {
        return codeforcesScore;
    }

    public Integer getDeveloperScore() {
        return developerScore;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}