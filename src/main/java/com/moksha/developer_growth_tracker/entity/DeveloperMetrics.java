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

    public String getGithubLogin() {
        return githubLogin;
    }

    public void setGithubLogin(String githubLogin) {
        this.githubLogin = githubLogin;
    }

    public String getGithubBio() {
        return githubBio;
    }

    public void setGithubBio(String githubBio) {
        this.githubBio = githubBio;
    }

    public String getGithubProfileUrl() {
        return githubProfileUrl;
    }

    public void setGithubProfileUrl(String githubProfileUrl) {
        this.githubProfileUrl = githubProfileUrl;
    }

    public String getGithubAvatarUrl() {
        return githubAvatarUrl;
    }

    public void setGithubAvatarUrl(String githubAvatarUrl) {
        this.githubAvatarUrl = githubAvatarUrl;
    }

    public String getLeetcodeUsername() {
        return leetcodeUsername;
    }

    public void setLeetcodeUsername(String leetcodeUsername) {
        this.leetcodeUsername = leetcodeUsername;
    }

    public Integer getLeetcodeRanking() {
        return leetcodeRanking;
    }

    public void setLeetcodeRanking(Integer leetcodeRanking) {
        this.leetcodeRanking = leetcodeRanking;
    }

    public Integer getLeetcodeContestRating() {
        return leetcodeContestRating;
    }

    public void setLeetcodeContestRating(Integer leetcodeContestRating) {
        this.leetcodeContestRating = leetcodeContestRating;
    }

    public Integer getLeetcodeBadges() {
        return leetcodeBadges;
    }

    public void setLeetcodeBadges(Integer leetcodeBadges) {
        this.leetcodeBadges = leetcodeBadges;
    }

    public Integer getLeetcodeActiveDays() {
        return leetcodeActiveDays;
    }

    public void setLeetcodeActiveDays(Integer leetcodeActiveDays) {
        this.leetcodeActiveDays = leetcodeActiveDays;
    }

    public Integer getLeetcodeMaxStreak() {
        return leetcodeMaxStreak;
    }

    public void setLeetcodeMaxStreak(Integer leetcodeMaxStreak) {
        this.leetcodeMaxStreak = leetcodeMaxStreak;
    }

    public Integer getLeetcodeSubmissionsLastYear() {
        return leetcodeSubmissionsLastYear;
    }

    public void setLeetcodeSubmissionsLastYear(Integer leetcodeSubmissionsLastYear) {
        this.leetcodeSubmissionsLastYear = leetcodeSubmissionsLastYear;
    }

    public String getCodeforcesHandle() {
        return codeforcesHandle;
    }

    public void setCodeforcesHandle(String codeforcesHandle) {
        this.codeforcesHandle = codeforcesHandle;
    }

    public Integer getCodeforcesMaxRating() {
        return codeforcesMaxRating;
    }

    public void setCodeforcesMaxRating(Integer codeforcesMaxRating) {
        this.codeforcesMaxRating = codeforcesMaxRating;
    }

    public String getCodeforcesMaxRank() {
        return codeforcesMaxRank;
    }

    public void setCodeforcesMaxRank(String codeforcesMaxRank) {
        this.codeforcesMaxRank = codeforcesMaxRank;
    }

    public Integer getCodeforcesContribution() {
        return codeforcesContribution;
    }

    public void setCodeforcesContribution(Integer codeforcesContribution) {
        this.codeforcesContribution = codeforcesContribution;
    }

    public Integer getCodeforcesFriendsOfCount() {
        return codeforcesFriendsOfCount;
    }

    public void setCodeforcesFriendsOfCount(Integer codeforcesFriendsOfCount) {
        this.codeforcesFriendsOfCount = codeforcesFriendsOfCount;
    }

    public String getCodeforcesAvatar() {
        return codeforcesAvatar;
    }

    public void setCodeforcesAvatar(String codeforcesAvatar) {
        this.codeforcesAvatar = codeforcesAvatar;
    }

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