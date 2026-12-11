package com.etlproject.extractor;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JSONExtractor
        implements Extractor {

    @Override
    public List<Map<String, Object>>
    extract() {

        try {

            InputStream inputStream =
                    getClass()
                            .getClassLoader()
                            .getResourceAsStream(
                                    "logs.json"
                            );

            if (inputStream == null) {

                throw new RuntimeException(
                        "logs.json not found!"
                );
            }

            ObjectMapper mapper =
                    new ObjectMapper();

            List<Map<String, Object>>
                    extractedData =
                    mapper.readValue(
                            inputStream,
                            new TypeReference<
                                    List<Map<String, Object>>
                                    >() {}
                    );

            System.out.println(
                    "JSON Data Extracted Successfully"
            );

            return extractedData;

        } catch (Exception e) {

            throw new RuntimeException(
                    "JSON Extraction Failed: "
                            + e.getMessage()
            );
        }
    }
}