package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.CodeforcesResponse;
import com.moksha.developer_growth_tracker.integration.codeforces.client.CodeforcesApiClient;
import com.moksha.developer_growth_tracker.integration.codeforces.dto.CodeforcesApiDto;
import org.springframework.stereotype.Service;

@Service
public class CodeforcesService {

    private final CodeforcesApiClient codeforcesApiClient;

    public CodeforcesService(
            CodeforcesApiClient codeforcesApiClient) {

        this.codeforcesApiClient = codeforcesApiClient;
    }

    public CodeforcesResponse getProfile(
            String handle) {

        CodeforcesApiDto.UserInfo user =
                codeforcesApiClient.fetchUserInfo(handle);

        CodeforcesResponse response =
                new CodeforcesResponse();

        response.setHandle(user.getHandle());
        response.setRating(user.getRating());
        response.setRank(user.getRank());
        response.setMaxRating(user.getMaxRating());

        return response;
    }

    public int calculateScore(
            CodeforcesResponse profile) {

        Integer rating = profile.getRating();

        if (rating == null) {
            return 0;
        }

        if (rating < 1200) return 20;
        if (rating < 1400) return 40;
        if (rating < 1600) return 60;
        if (rating < 1900) return 80;

        return 100;
    }

    public int calculateScore(
            String handle) {

        return calculateScore(
                getProfile(handle)
        );
    }
}