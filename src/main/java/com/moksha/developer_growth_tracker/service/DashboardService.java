package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.response.DashboardResponse;
import com.moksha.developer_growth_tracker.dto.response.DeveloperAssessmentResponse;
import com.moksha.developer_growth_tracker.dto.response.RoadmapResponse;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.mapper.DashboardMapper;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final UserRepository userRepository;
    private final AssessmentService assessmentService;
    private final RoadmapService roadmapService;
    private final DashboardMapper dashboardMapper;

    public DashboardService(
            UserRepository userRepository,
            AssessmentService assessmentService,
            RoadmapService roadmapService,
            DashboardMapper dashboardMapper) {

        this.userRepository = userRepository;
        this.assessmentService = assessmentService;
        this.roadmapService = roadmapService;
        this.dashboardMapper = dashboardMapper;
    }

    public DashboardResponse getDashboard(
            String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        DeveloperAssessmentResponse assessment =
                assessmentService.assess(email);

        RoadmapResponse roadmap =
                roadmapService.generateRoadmap(email);

        return dashboardMapper.toResponse(
                user,
                assessment,
                roadmap
        );
    }
}