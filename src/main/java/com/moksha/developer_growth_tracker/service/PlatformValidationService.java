package com.moksha.developer_growth_tracker.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlatformValidationService {

    private final GithubService githubService;
    private final LeetcodeService leetcodeService;
    private final CodeforcesService codeforcesService;

    public PlatformValidationService(
            GithubService githubService,
            LeetcodeService leetcodeService,
            CodeforcesService codeforcesService) {

        this.githubService = githubService;
        this.leetcodeService = leetcodeService;
        this.codeforcesService = codeforcesService;
    }

    public List<String> validateAccounts(
            String github,
            String leetcode,
            String codeforces) {

        List<String> errors = new ArrayList<>();

        if (!isGithubValid(github)) {
            errors.add("GitHub username does not exist.");
        }

        if (!isLeetcodeValid(leetcode)) {
            errors.add("LeetCode username does not exist.");
        }

        if (!isCodeforcesValid(codeforces)) {
            errors.add("Codeforces handle does not exist.");
        }

        return errors;
    }

    private boolean isGithubValid(String username) {

        if (username == null || username.isBlank()) {
            return true;
        }

        try {

            githubService.getGithubProfile(username);

            return true;

        } catch (Exception e) {

            return false;

        }

    }

    private boolean isLeetcodeValid(String username) {

        if (username == null || username.isBlank()) {
            return true;
        }

        try {

            leetcodeService.getStats(username);

            return true;

        } catch (Exception e) {

            return false;

        }

    }

    private boolean isCodeforcesValid(String handle) {

        if (handle == null || handle.isBlank()) {
            return true;
        }

        try {

            codeforcesService.getProfile(handle);

            return true;

        } catch (Exception e) {

            return false;

        }

    }

}