package com.moksha.developer_growth_tracker.integration.leetcode.mapper;

import com.moksha.developer_growth_tracker.dto.response.LeetcodeStatsResponse;
import com.moksha.developer_growth_tracker.entity.DeveloperMetrics;
import com.moksha.developer_growth_tracker.integration.leetcode.dto.GraphQLResponse;
import com.moksha.developer_growth_tracker.integration.leetcode.dto.MatchedUser;
import com.moksha.developer_growth_tracker.integration.leetcode.dto.SubmissionCount;
import com.moksha.developer_growth_tracker.util.ScoreCalculator;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LeetcodeMapper {

    private final ScoreCalculator scoreCalculator;

    public LeetcodeMapper(
            ScoreCalculator scoreCalculator) {

        this.scoreCalculator = scoreCalculator;
    }

    public void toEntity(
            GraphQLResponse response,
            DeveloperMetrics metrics) {

        if (response == null
                || response.getData() == null
                || response.getData().getMatchedUser() == null) {
            return;
        }

        MatchedUser matchedUser = response.getData().getMatchedUser();

        mapSolvedCounts(matchedUser, metrics);
        mapProfile(matchedUser, metrics);
//        mapCalendar(matchedUser, metrics);
        mapBadges(matchedUser, metrics);

        metrics.setLeetcodeScore(
                scoreCalculator.calculateLeetcodeScore(
                        metrics.getLeetcodeEasy(),
                        metrics.getLeetcodeMedium(),
                        metrics.getLeetcodeHard()
                )
        );
    }

    public LeetcodeStatsResponse toResponse(
            DeveloperMetrics metrics) {

        LeetcodeStatsResponse response =
                new LeetcodeStatsResponse();

        response.setTotalSolved(metrics.getLeetcodeTotal());
        response.setEasySolved(metrics.getLeetcodeEasy());
        response.setMediumSolved(metrics.getLeetcodeMedium());
        response.setHardSolved(metrics.getLeetcodeHard());

        response.setBadges(metrics.getLeetcodeBadges());
        response.setActiveDays(metrics.getLeetcodeActiveDays());
        response.setMaxStreak(metrics.getLeetcodeMaxStreak());

        response.setRanking(metrics.getLeetcodeRanking());
        response.setReputation(metrics.getLeetcodeReputation());

        return response;
    }

    private void mapSolvedCounts(
            MatchedUser matchedUser,
            DeveloperMetrics metrics) {

        if (matchedUser.getSubmitStats() == null
                || matchedUser.getSubmitStats().getAcSubmissionNum() == null) {
            return;
        }

        List<SubmissionCount> submissions =
                matchedUser.getSubmitStats().getAcSubmissionNum();

        for (SubmissionCount submission : submissions) {

            switch (submission.getDifficulty()) {

                case "Easy" ->
                        metrics.setLeetcodeEasy(submission.getCount());

                case "Medium" ->
                        metrics.setLeetcodeMedium(submission.getCount());

                case "Hard" ->
                        metrics.setLeetcodeHard(submission.getCount());

                case "All" ->
                        metrics.setLeetcodeTotal(submission.getCount());
            }
        }
    }

    private void mapProfile(
            MatchedUser matchedUser,
            DeveloperMetrics metrics) {

        if (matchedUser.getProfile() == null) {
            return;
        }

        metrics.setLeetcodeRanking(
                matchedUser.getProfile().getRanking());

        metrics.setLeetcodeReputation(
                matchedUser.getProfile().getReputation());
    }

    private void mapCalendar(
            MatchedUser matchedUser,
            DeveloperMetrics metrics) {

        if (matchedUser.getUserCalendar() == null) {
            return;
        }

        metrics.setLeetcodeActiveDays(
                matchedUser.getUserCalendar().getTotalActiveDays());

        metrics.setLeetcodeMaxStreak(
                matchedUser.getUserCalendar().getStreak());
    }

    private void mapBadges(
            MatchedUser matchedUser,
            DeveloperMetrics metrics) {

        if (matchedUser.getBadges() == null) {
            metrics.setLeetcodeBadges(0);
            return;
        }

        metrics.setLeetcodeBadges(
                matchedUser.getBadges().size());
    }

}