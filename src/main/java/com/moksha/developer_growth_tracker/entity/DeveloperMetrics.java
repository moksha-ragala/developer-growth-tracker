package com.moksha.developer_growth_tracker.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "developer_metrics")
public class DeveloperMetrics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    /*
     * One metrics row belongs to one user.
     */
    @OneToOne
    @JoinColumn(
            name = "user_id",
            nullable = false,
            unique = true
    )
    private User user;

    // =====================================================
    // GitHub
    // =====================================================

    // Profile Information
    private String githubLogin = "";

    @Column(length = 1000)
    private String githubBio = "";

    private String githubProfileUrl = "";

    private String githubAvatarUrl = "";

    // Metrics
    private Integer githubFollowers = 0;

    private Integer githubFollowing = 0;

    private Integer githubRepositories = 0;

    private Integer githubScore = 0;

    // =====================================================
    // LeetCode
    // =====================================================

    private String leetcodeUsername = "";

    private Integer leetcodeEasy = 0;

    private Integer leetcodeMedium = 0;

    private Integer leetcodeHard = 0;

    private Integer leetcodeTotal = 0;

    private Integer leetcodeScore = 0;

    private Integer leetcodeRanking = 0;

    private Integer leetcodeContestRating = 0;

    private Integer leetcodeBadges = 0;

    private Integer leetcodeActiveDays = 0;

    private Integer leetcodeMaxStreak = 0;

    private Integer leetcodeSubmissionsLastYear = 0;

    // =====================================================
    // Codeforces
    // =====================================================

    private String codeforcesHandle = "";

    private Integer codeforcesRating = 0;

    private String codeforcesRank = "";

    private Integer codeforcesMaxRating = 0;

    private String codeforcesMaxRank = "";

    private Integer codeforcesContribution = 0;

    private Integer codeforcesFriendsOfCount = 0;

    private String codeforcesAvatar = "";

    private Integer codeforcesScore = 0;

    // =====================================================
    // Overall
    // =====================================================

    private Integer developerScore = 0;

    private LocalDateTime lastUpdated;

    public DeveloperMetrics() {
    }

    // -----------------------------------------------------
    // Existing Getters & Setters
    // -----------------------------------------------------

    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Integer getGithubFollowers() {
        return githubFollowers;
    }

    public void setGithubFollowers(Integer githubFollowers) {
        this.githubFollowers = githubFollowers;
    }

    public Integer getGithubFollowing() {
        return githubFollowing;
    }

    public void setGithubFollowing(Integer githubFollowing) {
        this.githubFollowing = githubFollowing;
    }

    public Integer getGithubRepositories() {
        return githubRepositories;
    }

    public void setGithubRepositories(Integer githubRepositories) {
        this.githubRepositories = githubRepositories;
    }

    public Integer getGithubScore() {
        return githubScore;
    }

    public void setGithubScore(Integer githubScore) {
        this.githubScore = githubScore;
    }

    public Integer getLeetcodeEasy() {
        return leetcodeEasy;
    }

    public void setLeetcodeEasy(Integer leetcodeEasy) {
        this.leetcodeEasy = leetcodeEasy;
    }

    public Integer getLeetcodeMedium() {
        return leetcodeMedium;
    }

    public void setLeetcodeMedium(Integer leetcodeMedium) {
        this.leetcodeMedium = leetcodeMedium;
    }

    public Integer getLeetcodeHard() {
        return leetcodeHard;
    }

    public void setLeetcodeHard(Integer leetcodeHard) {
        this.leetcodeHard = leetcodeHard;
    }

    public Integer getLeetcodeTotal() {
        return leetcodeTotal;
    }

    public void setLeetcodeTotal(Integer leetcodeTotal) {
        this.leetcodeTotal = leetcodeTotal;
    }

    public Integer getLeetcodeScore() {
        return leetcodeScore;
    }

    public void setLeetcodeScore(Integer leetcodeScore) {
        this.leetcodeScore = leetcodeScore;
    }

    public Integer getCodeforcesRating() {
        return codeforcesRating;
    }

    public void setCodeforcesRating(Integer codeforcesRating) {
        this.codeforcesRating = codeforcesRating;
    }

    public String getCodeforcesRank() {
        return codeforcesRank;
    }

    public void setCodeforcesRank(String codeforcesRank) {
        this.codeforcesRank = codeforcesRank;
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

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    // -----------------------------------------------------
    // Generate getters & setters for the NEW fields
    // using IntelliJ (Code → Generate → Getter and Setter)
    // -----------------------------------------------------
}