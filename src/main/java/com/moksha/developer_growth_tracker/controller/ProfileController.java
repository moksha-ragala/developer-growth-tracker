package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.response.ProfileResponse;
import com.moksha.developer_growth_tracker.service.ProfileService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ProfileResponse getProfile(
            @RequestParam String email) {

        return profileService.getProfile(email);
    }
}