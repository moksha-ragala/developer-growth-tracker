package com.moksha.developer_growth_tracker.integration.leetcode.dto;

import java.util.List;

public class SubmitStats {

    private List<SubmissionCount> acSubmissionNum;

    public List<SubmissionCount> getAcSubmissionNum() {
        return acSubmissionNum;
    }

    public void setAcSubmissionNum(List<SubmissionCount> acSubmissionNum) {
        this.acSubmissionNum = acSubmissionNum;
    }
}