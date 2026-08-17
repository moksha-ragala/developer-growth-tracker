package com.moksha.developer_growth_tracker.integration.leetcode.dto;

import java.util.List;

public class UserCalendar {

    private Integer streak;

    private Integer totalActiveDays;

    private List<Integer> activeYears;

    public Integer getStreak() {
        return streak;
    }

    public void setStreak(Integer streak) {
        this.streak = streak;
    }

    public Integer getTotalActiveDays() {
        return totalActiveDays;
    }

    public void setTotalActiveDays(Integer totalActiveDays) {
        this.totalActiveDays = totalActiveDays;
    }

    public List<Integer> getActiveYears() {
        return activeYears;
    }

    public void setActiveYears(List<Integer> activeYears) {
        this.activeYears = activeYears;
    }
}