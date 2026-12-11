package com.etlproject.ai;

import java.util.List;
import java.util.Map;

public class AIDataProfiler {

    public String analyze(
            List<Map<String,Object>>
                    data
    ){

        StringBuilder sample =
                new StringBuilder();

        int limit =
                Math.min(
                        5,
                        data.size()
                );

        for (
                int i = 0;
                i < limit;
                i++
        ) {

            sample.append(
                    data.get(i)
            ).append("\n");
        }

        BigModelAIService ai =
                new BigModelAIService();

        String result =
                ai.analyzeData(
                        sample.toString()
                );

        System.out.println(
                "\n===== AI DATA UNDERSTANDING ====="
        );

        System.out.println(
                result
        );

        System.out.println(
                "================================="
        );
        return result;
    }
}