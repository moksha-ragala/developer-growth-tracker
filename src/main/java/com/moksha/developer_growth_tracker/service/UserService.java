package com.moksha.developer_growth_tracker.service;

import com.moksha.developer_growth_tracker.dto.ProfileResponse;
import com.moksha.developer_growth_tracker.dto.RegisterRequest;
import com.moksha.developer_growth_tracker.dto.UpdateProfileRequest;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;
import com.moksha.developer_growth_tracker.dto.LoginRequest;

import java.time.LocalDateTime;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.repository.DeveloperMetricsRepository;



@Service
public class UserService {

    private final UserRepository userRepository;

    private final DeveloperMetricsRepository developerMetricsRepository;

    private final PasswordEncoder passwordEncoder;

    private final PlatformValidationService platformValidationService;

    public UserService(UserRepository userRepository, DeveloperMetricsRepository developerMetricsRepository,
                       PasswordEncoder passwordEncoder, PlatformValidationService platformValidationService) {
        this.userRepository = userRepository;
        this.developerMetricsRepository = developerMetricsRepository;
        this.passwordEncoder = passwordEncoder;
        this.platformValidationService = platformValidationService;
    }


    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        var errors = platformValidationService.validateAccounts(
                request.getGithubUsername(),
                request.getLeetcodeUsername(),
                request.getCodeforcesHandle()
        );

        if (!errors.isEmpty()) {

            return String.join("\n", errors);

        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setGithubUsername(
                request.getGithubUsername()
        );

        user.setLeetcodeUsername(
                request.getLeetcodeUsername()
        );

        user.setCodeforcesHandle(
                request.getCodeforcesHandle()
        );

        user.setTargetRole(
                request.getTargetRole()
        );

        user.setCreatedAt(
                LocalDateTime.now()
        );

        User savedUser = userRepository.save(user);

        DeveloperMetrics metrics =
                new DeveloperMetrics();

        metrics.setUser(savedUser);

        developerMetricsRepository.save(metrics);

        return "User registered successfully";
    }

    public String login(LoginRequest request) {

        Optional<User> optionalUser =
                userRepository.findByEmail(request.getEmail());

        if (optionalUser.isEmpty()) {
            return "User not found";
        }

        User user = optionalUser.get();

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!matches) {
            return "Invalid password";
        }

        return "Login successful";
    }

    public ProfileResponse getProfile(String email) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow();

        return new ProfileResponse(
                user.getName(),
                user.getEmail(),
                user.getGithubUsername(),
                user.getLeetcodeUsername(),
                user.getCodeforcesHandle(),
                user.getTargetRole()
        );
    }

    public ProfileResponse updateProfile(
            String email,
            UpdateProfileRequest request) {

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setName(request.getName());
        user.setGithubUsername(request.getGithubUsername());
        user.setLeetcodeUsername(request.getLeetcodeUsername());
        user.setCodeforcesHandle(request.getCodeforcesHandle());
        user.setTargetRole(request.getTargetRole());

        userRepository.save(user);

        return getProfile(email);
    }
}