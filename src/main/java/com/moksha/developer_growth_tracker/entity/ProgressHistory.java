package com.moksha.developer_growth_tracker.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "progress_history")
public class ProgressHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer githubScore;

    private Integer leetcodeScore;

    private Integer codeforcesScore;

    private Integer developerScore;

    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public ProgressHistory() {
    }

    public ProgressHistory(
            User user,
            Integer githubScore,
            Integer leetcodeScore,
            Integer codeforcesScore,
            Integer developerScore,
            LocalDateTime createdAt) {

        this.user = user;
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

    public void setGithubScore(Integer githubScore) {
        this.githubScore = githubScore;
    }

    public Integer getLeetcodeScore() {
        return leetcodeScore;
    }

    public void setLeetcodeScore(Integer leetcodeScore) {
        this.leetcodeScore = leetcodeScore;
    }

    public Integer getCodeforcesScore() {
        return codeforcesScore;
    }

    public void setCodeforcesScore(Integer codeforcesScore) {
        this.codeforcesScore = codeforcesScore;
    }

    public Integer getDeveloperScore() {
        return developerScore;
    }

    public void setDeveloperScore(Integer developerScore) {
        this.developerScore = developerScore;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}