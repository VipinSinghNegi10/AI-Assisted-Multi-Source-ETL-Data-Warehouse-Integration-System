package com.etlproject.transformer;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.regex.Pattern;

public class DataCleaner
        implements Transformer {

    private static final Pattern
            EMAIL_PATTERN =
            Pattern.compile(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
            );

    @Override
    public List<Map<String, Object>>
    transform(
            List<Map<String, Object>> data
    ) {

        System.out.println(
                "Cleaning data..."
        );

        for (
                Map<String, Object>
                        row : data
        ) {

            cleanEmail(row);

            cleanPhone(row);

            normalizeDate(row);
        }

        data =
                removeDuplicates(
                        data
                );

        System.out.println(
                "Data Cleaning Completed"
        );

        return data;
    }

    private void cleanEmail(
            Map<String, Object> row
    ) {

        String email =
                row.get("email")
                        .toString()
                        .trim();

        if (email.isEmpty()) {

            row.put(
                    "email",
                    "UNKNOWN"
            );

            return;
        }

        if (!EMAIL_PATTERN
                .matcher(email)
                .matches()) {

            row.put(
                    "email",
                    "INVALID_EMAIL"
            );
        }
    }

    private void cleanPhone(
            Map<String, Object> row
    ) {

        String phone =
                row.get("phone")
                        .toString()
                        .trim();

        if (!phone.matches(
                "\\d{10}"
        )) {

            row.put(
                    "phone",
                    "INVALID_PHONE"
            );
        }
    }

    private void normalizeDate(
            Map<String, Object> row
    ) {

        String rawDate =
                row.get("updated_at")
                        .toString();

        List<DateTimeFormatter>
                formats =
                Arrays.asList(

                        DateTimeFormatter
                                .ofPattern(
                                        "yyyy-MM-dd"
                                ),

                        DateTimeFormatter
                                .ofPattern(
                                        "dd/MM/yyyy"
                                ),

                        DateTimeFormatter
                                .ofPattern(
                                        "yyyy/MM/dd"
                                ),

                        DateTimeFormatter
                                .ofPattern(
                                        "MMMM d yyyy",
                                        Locale.ENGLISH
                                )
                );

        for (
                DateTimeFormatter format
                : formats
        ) {

            try {

                LocalDate date =
                        LocalDate.parse(
                                rawDate,
                                format
                        );

                row.put(
                        "updated_at",
                        date.toString()
                );

                return;

            } catch (
                    DateTimeParseException e
            ) {

                // try next format
            }
        }

        row.put(
                "updated_at",
                "INVALID_DATE"
        );
    }

    private List<Map<String, Object>>
    removeDuplicates(
            List<Map<String, Object>>
                    data
    ) {

        Map<String, Map<String, Object>>
                latestRecords =
                new LinkedHashMap<>();

        for (
                Map<String, Object>
                        row : data
        ) {

            String id =
                    row.get("id")
                            .toString();

            String updatedAt =
                    row.get(
                            "updated_at"
                    ).toString();

            if (!latestRecords
                    .containsKey(id)) {

                latestRecords.put(
                        id,
                        row
                );

            } else {

                String existingDate =
                        latestRecords
                                .get(id)
                                .get(
                                        "updated_at"
                                )
                                .toString();

                if (
                        updatedAt.compareTo(
                                existingDate
                        ) > 0
                ) {

                    latestRecords.put(
                            id,
                            row
                    );
                }
            }
        }

        return new ArrayList<>(
                latestRecords.values()
        );
    }
}