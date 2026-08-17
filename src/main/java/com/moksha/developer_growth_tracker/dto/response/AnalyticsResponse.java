package com.moksha.developer_growth_tracker.dto.response;

public class AnalyticsResponse {

    private Integer developerScore;
    private Integer githubScore;
    private Integer leetcodeScore;
    private Integer codeforcesScore;

    private Integer weeklyGrowth;
    private Integer monthlyGrowth;

    private String strongestPlatform;
    private String weakestPlatform;

    private Integer totalSkills;
    private Integer skillCoverage;

    private String developerLevel;

    public AnalyticsResponse(
            Integer developerScore,
            Integer githubScore,
            Integer leetcodeScore,
            Integer codeforcesScore,
            Integer weeklyGrowth,
            Integer monthlyGrowth,
            String strongestPlatform,
            String weakestPlatform,
            Integer totalSkills,
            Integer skillCoverage,
            String developerLevel) {

        this.developerScore = developerScore;
        this.githubScore = githubScore;
        this.leetcodeScore = leetcodeScore;
        this.codeforcesScore = codeforcesScore;
        this.weeklyGrowth = weeklyGrowth;
        this.monthlyGrowth = monthlyGrowth;
        this.strongestPlatform = strongestPlatform;
        this.weakestPlatform = weakestPlatform;
        this.totalSkills = totalSkills;
        this.skillCoverage = skillCoverage;
        this.developerLevel = developerLevel;
    }

    public Integer getDeveloperScore() {
        return developerScore;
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

    public Integer getWeeklyGrowth() {
        return weeklyGrowth;
    }

    public Integer getMonthlyGrowth() {
        return monthlyGrowth;
    }

    public String getStrongestPlatform() {
        return strongestPlatform;
    }

    public String getWeakestPlatform() {
        return weakestPlatform;
    }

    public Integer getTotalSkills() {
        return totalSkills;
    }

    public Integer getSkillCoverage() {
        return skillCoverage;
    }

    public String getDeveloperLevel() {
        return developerLevel;
    }
}