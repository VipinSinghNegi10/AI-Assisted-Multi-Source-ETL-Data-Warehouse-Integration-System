package com.etlproject.ai;

public class AIAccuracyEvaluator {

    public double evaluate(
            String aiResponse
    ) {

        int expectedIssues = 5;

        int detected = 0;

        String response =
                aiResponse.toLowerCase();

        if(response.contains("email"))
            detected++;

        if(response.contains("phone"))
            detected++;

        if(response.contains("duplicate"))
            detected++;

        if(response.contains("date"))
            detected++;

        if(response.contains("missing"))
            detected++;

        return
                (detected * 100.0)
                        / expectedIssues;
    }
}