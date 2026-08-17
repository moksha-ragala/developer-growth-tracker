package com.moksha.developer_growth_tracker.dto.response;

import java.util.List;

public class ProfileResponse {

    private String name;
    private String email;

    private String githubUsername;
    private String leetcodeUsername;
    private String codeforcesHandle;

    private String targetRole;

    private Integer developerScore;

    private Integer githubScore;
    private Integer leetcodeScore;
    private Integer codeforcesScore;

    private List<String> skills;

    public ProfileResponse(
            String name,
            String email,
            String githubUsername,
            String leetcodeUsername,
            String codeforcesHandle,
            String targetRole,
            Integer developerScore,
            Integer githubScore,
            Integer leetcodeScore,
            Integer codeforcesScore,
            List<String> skills) {

        this.name = name;
        this.email = email;
        this.githubUsername = githubUsername;
        this.leetcodeUsername = leetcodeUsername;
        this.codeforcesHandle = codeforcesHandle;
        this.targetRole = targetRole;
        this.developerScore = developerScore;
        this.githubScore = githubScore;
        this.leetcodeScore = leetcodeScore;
        this.codeforcesScore = codeforcesScore;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGithubUsername() {
        return githubUsername;
    }

    public String getLeetcodeUsername() {
        return leetcodeUsername;
    }

    public String getCodeforcesHandle() {
        return codeforcesHandle;
    }

    public String getTargetRole() {
        return targetRole;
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

    public List<String> getSkills() {
        return skills;
    }
}