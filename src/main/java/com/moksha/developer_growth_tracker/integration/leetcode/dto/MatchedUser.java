package com.moksha.developer_growth_tracker.integration.leetcode.dto;

import java.util.List;

public class MatchedUser {

    private SubmitStats submitStats;

    private Profile profile;

    private UserCalendar userCalendar;

    private List<Badge> badges;

    public SubmitStats getSubmitStats() {
        return submitStats;
    }

    public void setSubmitStats(SubmitStats submitStats) {
        this.submitStats = submitStats;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public UserCalendar getUserCalendar() {
        return userCalendar;
    }

    public void setUserCalendar(UserCalendar userCalendar) {
        this.userCalendar = userCalendar;
    }

    public List<Badge> getBadges() {
        return badges;
    }

    public void setBadges(List<Badge> badges) {
        this.badges = badges;
    }
}