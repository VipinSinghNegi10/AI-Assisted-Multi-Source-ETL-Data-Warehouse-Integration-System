package com.etlproject.extractor;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.*;

public class CSVExtractor
        implements Extractor {

    @Override
    public List<Map<String, Object>>
    extract() {

        List<Map<String, Object>>
                extractedData =
                new ArrayList<>();

        try {

            Reader reader =
                    new InputStreamReader(
                            getClass()
                                    .getClassLoader()
                                    .getResourceAsStream(
                                            "users.csv"
                                    )
                    );

            Iterable<CSVRecord>
                    records =
                    CSVFormat.DEFAULT
                            .withFirstRecordAsHeader()
                            .parse(reader);

            for (CSVRecord record
                    : records) {

                Map<String, Object>
                        row =
                        new LinkedHashMap<>();

                row.put(
                        "id",
                        record.get("id")
                );

                row.put(
                        "name",
                        record.get("name")
                );

                row.put(
                        "email",
                        record.get("email")
                );

                row.put(
                        "phone",
                        record.get("phone")
                );

                row.put(
                        "salary",
                        record.get("salary")
                );

                row.put(
                        "updated_at",
                        record.get("updated_at")
                );

                extractedData.add(row);
            }

            System.out.println(
                    "CSV Data Extracted Successfully"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error reading CSV: "
                            + e.getMessage()
            );
        }

        return extractedData;
    }
}