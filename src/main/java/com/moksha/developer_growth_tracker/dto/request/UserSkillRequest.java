package com.moksha.developer_growth_tracker.dto.request;

public class UserSkillRequest {

    private String skill;
    private String level;

    public UserSkillRequest() {
    }

    public UserSkillRequest(
            String skill,
            String level) {

        this.skill = skill;
        this.level = level;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}