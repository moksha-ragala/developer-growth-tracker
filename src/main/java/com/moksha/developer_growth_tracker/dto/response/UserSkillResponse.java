package com.moksha.developer_growth_tracker.dto.response;

public class UserSkillResponse {

    private Long id;
    private String skill;
    private String level;

    public UserSkillResponse(
            Long id,
            String skill,
            String level) {

        this.id = id;
        this.skill = skill;
        this.level = level;
    }

    public Long getId() {
        return id;
    }

    public String getSkill() {
        return skill;
    }

    public String getLevel() {
        return level;
    }
}