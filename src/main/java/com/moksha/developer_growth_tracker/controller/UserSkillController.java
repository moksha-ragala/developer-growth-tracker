package com.moksha.developer_growth_tracker.controller;

import com.moksha.developer_growth_tracker.dto.request.UserSkillRequest;
import com.moksha.developer_growth_tracker.dto.response.UserSkillResponse;
import com.moksha.developer_growth_tracker.service.UserSkillService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class UserSkillController {

    private final UserSkillService userSkillService;

    public UserSkillController(
            UserSkillService userSkillService) {

        this.userSkillService = userSkillService;
    }

    @PostMapping
    public UserSkillResponse addSkill(
            @RequestBody UserSkillRequest request,
            Authentication authentication) {

        return userSkillService.addSkill(
                authentication.getName(),
                request
        );
    }

    @GetMapping
    public List<UserSkillResponse> getSkills(
            Authentication authentication) {

        return userSkillService.getSkills(
                authentication.getName()
        );
    }

    @PutMapping("/{id}")
    public UserSkillResponse updateSkill(
            @PathVariable Long id,
            @RequestBody UserSkillRequest request,
            Authentication authentication) {

        return userSkillService.updateSkill(
                id,
                authentication.getName(),
                request
        );
    }

    @DeleteMapping("/{id}")
    public void deleteSkill(
            @PathVariable Long id,
            Authentication authentication) {

        userSkillService.deleteSkill(
                id,
                authentication.getName()
        );
    }
}