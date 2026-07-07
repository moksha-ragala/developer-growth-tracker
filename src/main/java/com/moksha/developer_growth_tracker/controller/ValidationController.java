package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.service.CodeforcesService;
import com.moksha.developer_growth_tracker.service.GithubService;
import com.moksha.developer_growth_tracker.service.LeetcodeService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/validate")
@CrossOrigin
public class ValidationController {

    private final GithubService githubService;
    private final LeetcodeService leetcodeService;
    private final CodeforcesService codeforcesService;

    public ValidationController(
            GithubService githubService,
            LeetcodeService leetcodeService,
            CodeforcesService codeforcesService) {

        this.githubService = githubService;
        this.leetcodeService = leetcodeService;
        this.codeforcesService = codeforcesService;
    }

    @GetMapping("/github/{username}")
    public Map<String, Boolean> validateGithub(
            @PathVariable String username) {

        try {

            githubService.getGithubProfile(username);

            return Map.of("valid", true);

        } catch (Exception e) {

            return Map.of("valid", false);

        }

    }

    @GetMapping("/leetcode/{username}")
    public Map<String, Boolean> validateLeetcode(
            @PathVariable String username) {

        // Temporary because LeetCode is mocked
        return Map.of("valid", true);

    }

    @GetMapping("/codeforces/{handle}")
    public Map<String, Boolean> validateCodeforces(
            @PathVariable String handle) {

        try {

            codeforcesService.getProfile(handle);

            return Map.of("valid", true);

        } catch (Exception e) {

            return Map.of("valid", false);

        }

    }

}