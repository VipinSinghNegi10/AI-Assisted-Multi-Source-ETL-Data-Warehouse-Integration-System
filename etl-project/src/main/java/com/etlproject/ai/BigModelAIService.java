package com.etlproject.ai;

import com.etlproject.ai.model.ChatRequest;
import com.etlproject.ai.model.Message;
import com.etlproject.config.AIConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class BigModelAIService {

    private final ObjectMapper mapper =
            new ObjectMapper();

    public String analyzeData(
            String sampleData
    ) {

        try {

            String prompt =
                    "Analyze this dataset sample.\n\n" +
                            "Identify:\n" +
                            "1. Field meanings\n" +
                            "2. Missing values\n" +
                            "3. Invalid formats\n" +
                            "4. Duplicate risks\n" +
                            "5. Suggested cleaning rules\n\n" +
                            "Dataset:\n\n" +
                            sampleData;

            ChatRequest requestBody =
                    new ChatRequest();

            requestBody.setModel(
                    "glm-4"
            );

            List<Message> messages =
                    new ArrayList<Message>();

            messages.add(
                    new Message(
                            "user",
                            prompt
                    )
            );

            requestBody.setMessages(
                    messages
            );

            String json =
                    mapper.writeValueAsString(
                            requestBody
                    );

            URL url =
                    new URL(
                            AIConfig.API_URL
                    );

            HttpURLConnection connection =
                    (HttpURLConnection)
                            url.openConnection();

            connection.setRequestMethod(
                    "POST"
            );

            connection.setRequestProperty(
                    "Authorization",
                    "Bearer "
                            + AIConfig.API_KEY
            );

            connection.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );

            connection.setDoOutput(
                    true
            );

            OutputStream os =
                    connection.getOutputStream();

            os.write(
                    json.getBytes("UTF-8")
            );

            os.flush();
            os.close();

            int responseCode =
                    connection.getResponseCode();

            BufferedReader reader;

            if (
                    responseCode >= 200
                            &&
                            responseCode < 300
            ) {

                reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        connection.getInputStream()
                                )
                        );

            } else {

                reader =
                        new BufferedReader(
                                new InputStreamReader(
                                        connection.getErrorStream()
                                )
                        );
            }

            StringBuilder response =
                    new StringBuilder();

            String line;

            while (
                    (line = reader.readLine())
                            != null
            ) {

                response.append(
                        line
                );
            }

            reader.close();

            JsonNode root =
                    mapper.readTree(
                            response.toString()
                    );

            if (
                    root.has("choices")
            ) {

                return root
                        .get("choices")
                        .get(0)
                        .get("message")
                        .get("content")
                        .asText();
            }

            return "AI Response Error: "
                    + response.toString();

        } catch (Exception e) {

            e.printStackTrace();

            return "AI Error: "
                    + e.getMessage();
        }
    }
}