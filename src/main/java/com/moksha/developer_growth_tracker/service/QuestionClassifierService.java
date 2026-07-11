package com.moksha.developer_growth_tracker.service;

import org.springframework.stereotype.Service;

@Service
public class QuestionClassifierService {

    public QuestionType classify(String message) {

        String text = message.toLowerCase();

        // Career related
        if (contains(text,
                "career",
                "job",
                "placement",
                "resume",
                "company",
                "interview",
                "salary",
                "roadmap")) {

            return QuestionType.CAREER;
        }

        // Developer profile
        if (contains(text,
                "github",
                "leetcode",
                "codeforces",
                "developer score",
                "skill",
                "project",
                "roast",
                "my profile",
                "my progress",
                "my score",
                "improve me",
                "missing skills")) {

            return QuestionType.DEVELOPER;
        }

        // Technical interview
        if (contains(text,
                "oops",
                "java",
                "spring",
                "spring boot",
                "sql",
                "dbms",
                "operating system",
                "network",
                "interview question",
                "system design")) {

            return QuestionType.INTERVIEW;
        }

        return QuestionType.GENERAL;
    }

    private boolean contains(
            String text,
            String... keywords) {

        for (String keyword : keywords) {

            if (text.contains(keyword)) {

                return true;
            }
        }

        return false;
    }

}