package com.moksha.developer_growth_tracker.integration.codeforces.mapper;

import com.moksha.developer_growth_tracker.dto.response.CodeforcesResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import org.springframework.stereotype.Component;

@Component
public class CodeforcesMapper {

    public CodeforcesResponse toResponse(DeveloperMetrics metrics) {

        CodeforcesResponse response = new CodeforcesResponse();

        response.setHandle(metrics.getCodeforcesHandle());
        response.setRating(metrics.getCodeforcesRating());

        response.setRank(metrics.getCodeforcesRank());
        response.setMaxRating(metrics.getCodeforcesMaxRating());

        return response;
    }
}