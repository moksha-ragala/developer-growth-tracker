package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.request.LoginRequest;
import com.moksha.developer_growth_tracker.dto.response.ProfileResponse;
import com.moksha.developer_growth_tracker.dto.request.RegisterRequest;
import com.moksha.developer_growth_tracker.dto.request.UpdateProfileRequest;
import com.moksha.developer_growth_tracker.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        return userService.login(request);
    }

    @GetMapping("/profile/{email}")
    public ProfileResponse getProfile(
            @PathVariable String email) {

        return userService.getProfile(email);
    }

    @PutMapping("/profile/{email}")
    public ProfileResponse updateProfile(
            @PathVariable String email,
            @RequestBody UpdateProfileRequest request) {

        return userService.updateProfile(email, request);
    }
}