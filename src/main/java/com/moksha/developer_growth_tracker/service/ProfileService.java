package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.ProfileResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.mapper.ProfileMapper;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {

    private final UserRepository userRepository;

    private final DeveloperMetricsService developerMetricsService;

    private final ProfileMapper profileMapper;

    public ProfileService(
            UserRepository userRepository,
            DeveloperMetricsService developerMetricsService,
            ProfileMapper profileMapper) {

        this.userRepository = userRepository;
        this.developerMetricsService = developerMetricsService;
        this.profileMapper = profileMapper;
    }

    public ProfileResponse getProfile(String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        DeveloperMetrics metrics =
                developerMetricsService.getMetrics(email);

        // Temporary until UserSkill module is implemented
        List<String> skills = List.of(
                "Java",
                "Spring Boot",
                "MySQL"
        );

        return profileMapper.toResponse(
                user,
                metrics,
                skills
        );
    }
}