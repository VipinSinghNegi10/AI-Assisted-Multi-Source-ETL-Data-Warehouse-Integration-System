package com.etlproject.ai;

public class AIValidationReport {

    public void generateReport(
            String aiResponse
    ) {

        AIAccuracyEvaluator
                evaluator =
                new AIAccuracyEvaluator();

        double accuracy =
                evaluator.evaluate(
                        aiResponse
                );

        System.out.println(
                "\n===== AI VALIDATION REPORT ====="
        );

        System.out.println(
                "Detected Issues:"
        );

        if(
                aiResponse
                        .toLowerCase()
                        .contains("email")
        ){
            System.out.println(
                    "- Email quality issues"
            );
        }

        if(
                aiResponse
                        .toLowerCase()
                        .contains("phone")
        ){
            System.out.println(
                    "- Phone validation issues"
            );
        }

        if(
                aiResponse
                        .toLowerCase()
                        .contains("duplicate")
        ){
            System.out.println(
                    "- Duplicate records"
            );
        }

        if(
                aiResponse
                        .toLowerCase()
                        .contains("date")
        ){
            System.out.println(
                    "- Date format issues"
            );
        }

        System.out.println();

        System.out.println(
                "AI Accuracy: "
                        + String.format(
                        "%.2f",
                        accuracy
                )
                        + "%"
        );

        if(
                accuracy >= 80
        ){

            System.out.println(
                    "Assessment: HIGH"
            );

        } else if(
                accuracy >= 60
        ){

            System.out.println(
                    "Assessment: MEDIUM"
            );

        } else {

            System.out.println(
                    "Assessment: LOW"
            );
        }

        System.out.println(
                "================================="
        );
    }
}