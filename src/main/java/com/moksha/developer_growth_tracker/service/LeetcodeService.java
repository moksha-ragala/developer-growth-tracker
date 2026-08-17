package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.exception.ExternalApiException;
import com.moksha.developer_growth_tracker.integration.leetcode.client.LeetcodeApiClient;
import com.moksha.developer_growth_tracker.integration.leetcode.dto.GraphQLResponse;
import com.moksha.developer_growth_tracker.integration.leetcode.mapper.LeetcodeMapper;
import org.springframework.stereotype.Service;

@Service
public class LeetcodeService {

    private final LeetcodeApiClient leetcodeApiClient;
    private final LeetcodeMapper leetcodeMapper;

    public LeetcodeService(
            LeetcodeApiClient leetcodeApiClient,
            LeetcodeMapper leetcodeMapper) {

        this.leetcodeApiClient = leetcodeApiClient;
        this.leetcodeMapper = leetcodeMapper;
    }

    /**
     * Fetches the latest LeetCode data and updates the cached metrics.
     */
    public void syncLeetcodeProfile(
            DeveloperMetrics metrics) {

        String username = metrics.getLeetcodeUsername();

        if (username == null || username.isBlank()) {
            return;
        }

        GraphQLResponse response =
                leetcodeApiClient.fetchUser(username);

        if (response == null) {
            throw new ExternalApiException(
                    "Failed to fetch LeetCode profile for user: "
                            + username
            );
        }

        leetcodeMapper.toEntity(
                response,
                metrics
        );
    }

    /**
     * Validates whether a LeetCode user exists.
     */
    public void validateUser(String username) {

        if (username == null || username.isBlank()) {
            return;
        }

        GraphQLResponse response =
                leetcodeApiClient.fetchUser(username);

        if (response == null) {
            throw new ExternalApiException(
                    "Failed to fetch LeetCode profile for user: "
                            + username
            );
        }
    }
}