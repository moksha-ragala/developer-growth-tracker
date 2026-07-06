package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.GithubAnalyticsResponse;
import com.moksha.developer_growth_tracker.dto.GithubProfileResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GithubService {

    @Value("${github.token}")
    private String githubToken;

    public GithubProfileResponse getGithubProfile(
            String username) {

        try {

            String url =
                    "https://api.github.com/users/"
                            + username;

            HttpHeaders headers =
                    new HttpHeaders();

            headers.setBearerAuth(
                    githubToken
            );

            headers.set(
                    "Accept",
                    "application/vnd.github+json"
            );

            HttpEntity<String> entity =
                    new HttpEntity<>(headers);

            ResponseEntity<GithubProfileResponse> response =
                    new RestTemplate().exchange(
                            url,
                            HttpMethod.GET,
                            entity,
                            GithubProfileResponse.class
                    );

            return response.getBody();

        } catch (Exception e) {

            System.out.println(
                    "GitHub Profile Error: "
                            + e.getMessage()
            );

            GithubProfileResponse profile =
                    new GithubProfileResponse();

            profile.setLogin(username);
            profile.setFollowers(0);
            profile.setFollowing(0);
            profile.setPublic_repos(0);
            profile.setBio("");

            return profile;
        }
    }

    public GithubAnalyticsResponse getAnalytics(
            String username) {

        GithubProfileResponse profile =
                getGithubProfile(username);

        int score = 0;

        score += Math.min(
                profile.getPublic_repos() * 5,
                40
        );

        score += Math.min(
                profile.getFollowers() * 2,
                30
        );

        if (profile.getBio() != null &&
                !profile.getBio().isBlank()) {

            score += 30;
        }

        score = Math.min(score, 100);

        return new GithubAnalyticsResponse(
                profile.getLogin(),
                profile.getFollowers(),
                profile.getPublic_repos(),
                0,
                score
        );
    }

    public int calculateGithubScore(
            String username) {

        try {

            GithubAnalyticsResponse analytics =
                    getAnalytics(username);

            return analytics.getDeveloperScore();

        } catch (Exception e) {

            System.out.println(
                    "GitHub Analytics Error: "
                            + e.getMessage()
            );

            return 0;
        }
    }
}