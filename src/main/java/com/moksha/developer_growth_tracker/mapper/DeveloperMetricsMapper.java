package com.moksha.developer_growth_tracker.mapper;

import org.springframework.stereotype.Component;
import com.moksha.developer_growth_tracker.dto.GithubProfileResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;

@Component
public class DeveloperMetricsMapper {

    public DeveloperMetricsMapper() {

    }
    public GithubProfileResponse toGithubProfile(
            DeveloperMetrics metrics) {

        GithubProfileResponse response =
                new GithubProfileResponse();

        return response;

    }

}