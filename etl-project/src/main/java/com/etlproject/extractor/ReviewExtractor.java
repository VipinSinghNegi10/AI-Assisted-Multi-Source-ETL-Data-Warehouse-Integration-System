package com.etlproject.extractor;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class ReviewExtractor
        implements Extractor {

    @Override
    public List<Map<String, Object>>
    extract() {

        try {

            InputStream inputStream =
                    getClass()
                            .getClassLoader()
                            .getResourceAsStream(
                                    "reviews.json"
                            );

            if (inputStream == null) {

                throw new RuntimeException(
                        "reviews.json not found!"
                );
            }

            ObjectMapper mapper =
                    new ObjectMapper();

            List<Map<String, Object>>
                    data =
                    mapper.readValue(
                            inputStream,
                            new TypeReference<
                                    List<Map<String, Object>>
                                    >() {}
                    );

            System.out.println(
                    "Review Data Extracted Successfully"
            );

            return data;

        } catch (Exception e) {

            throw new RuntimeException(
                    e.getMessage()
            );
        }
    }
}