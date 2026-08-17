package com.moksha.developer_growth_tracker.mapper;

import com.moksha.developer_growth_tracker.dto.request.UserSkillRequest;
import com.moksha.developer_growth_tracker.dto.response.UserSkillResponse;
import com.moksha.developer_growth_tracker.entity.User;
import com.moksha.developer_growth_tracker.entity.UserSkill;
import org.springframework.stereotype.Component;

@Component
public class UserSkillMapper {

    public UserSkill toEntity(
            UserSkillRequest request,
            User user) {

        return new UserSkill(
                request.getSkill(),
                request.getLevel(),
                user
        );
    }

    public UserSkillResponse toResponse(
            UserSkill userSkill) {

        return new UserSkillResponse(
                userSkill.getId(),
                userSkill.getSkill(),
                userSkill.getLevel()
        );
    }
}