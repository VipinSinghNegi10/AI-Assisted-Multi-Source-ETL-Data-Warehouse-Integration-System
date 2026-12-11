package com.etlproject.quality;

import java.util.*;

public class DataQualityReporter {

    public void generateReport(
            List<Map<String, Object>> data
    ) {

        int totalRecords =
                data.size();

        int unknownEmails = 0;
        int invalidEmails = 0;
        int invalidPhones = 0;

        Set<String> uniqueUsers =
                new HashSet<>();

        List<Double> salaries =
                new ArrayList<>();

        for (
                Map<String, Object>
                        row : data
        ) {

            String email =
                    row.get("email")
                            .toString();

            String phone =
                    row.get("phone")
                            .toString();

            uniqueUsers.add(
                    row.get("id")
                            .toString()
            );

            salaries.add(
                    Double.parseDouble(
                            row.get("salary")
                                    .toString()
                    )
            );

            if (
                    email.equals(
                            "UNKNOWN"
                    )
            ) {
                unknownEmails++;
            }

            if (
                    email.equals(
                            "INVALID_EMAIL"
                    )
            ) {
                invalidEmails++;
            }

            if (
                    phone.equals(
                            "INVALID_PHONE"
                    )
            ) {
                invalidPhones++;
            }
        }

        double emailMissingRate =
                ((double)
                        unknownEmails
                        / totalRecords)
                        * 100;

        double phoneInvalidRate =
                ((double)
                        invalidPhones
                        / totalRecords)
                        * 100;

        double minSalary =
                Collections.min(
                        salaries
                );

        double maxSalary =
                Collections.max(
                        salaries
                );

        double avgSalary =
                salaries.stream()
                        .mapToDouble(
                                Double::doubleValue
                        )
                        .average()
                        .orElse(0);

        System.out.println(
                "\n========== DATA QUALITY REPORT =========="
        );

        System.out.println(
                "Total Records: "
                        + totalRecords
        );

        System.out.println(
                "\nUnique Users: "
                        + uniqueUsers.size()
        );

        System.out.println(
                "Unknown Emails: "
                        + unknownEmails
        );

        System.out.println(
                "Invalid Emails: "
                        + invalidEmails
        );

        System.out.println(
                "Invalid Phones: "
                        + invalidPhones
        );

        System.out.printf(
                "\nEmail Missing Rate: %.2f%%\n",
                emailMissingRate
        );

        System.out.printf(
                "Phone Invalid Rate: %.2f%%\n",
                phoneInvalidRate
        );

        System.out.println(
                "\nSalary Statistics:"
        );

        System.out.println(
                "Min Salary: "
                        + minSalary
        );

        System.out.println(
                "Max Salary: "
                        + maxSalary
        );

        System.out.printf(
                "Average Salary: %.2f\n",
                avgSalary
        );

        System.out.println(
                "========================================="
        );
    }
}