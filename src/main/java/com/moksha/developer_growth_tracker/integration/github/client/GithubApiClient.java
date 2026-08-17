package com.moksha.developer_growth_tracker.integration.github.client;

import com.moksha.developer_growth_tracker.constants.ApiConstants;
import com.moksha.developer_growth_tracker.exception.ExternalApiException;
import com.moksha.developer_growth_tracker.exception.ResourceNotFoundException;
import com.moksha.developer_growth_tracker.integration.github.dto.GithubProfileDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class GithubApiClient {

    private final RestTemplate restTemplate;

    @Value("${integration.github.token:}")
    private String githubToken;

    public GithubApiClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GithubProfileDto fetchUserProfile(String username) {

        String url = ApiConstants.GITHUB_BASE_URL
                + ApiConstants.GITHUB_USER_ENDPOINT
                + username;

        System.out.println("GitHub URL : " + url);

        try {

            HttpHeaders headers = buildHeaders();

            HttpEntity<Void> entity =
                    new HttpEntity<>(headers);

            ResponseEntity<GithubProfileDto> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.GET,
                            entity,
                            GithubProfileDto.class
                    );

            return response.getBody();

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ResourceNotFoundException(
                    "GitHub user not found: " + username
            );

        } catch (RestClientException ex) {

            ex.printStackTrace();

            throw new ExternalApiException(
                    "Failed to fetch GitHub profile: " + username,
                    ex
            );
        }
    }

    private HttpHeaders buildHeaders() {

        HttpHeaders headers = new HttpHeaders();

        headers.set("Accept", "application/vnd.github+json");

        if (githubToken != null &&
                !githubToken.isBlank()) {

            headers.setBearerAuth(githubToken);
        }

        return headers;
    }
}