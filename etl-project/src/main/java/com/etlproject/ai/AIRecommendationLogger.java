package com.etlproject.ai;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AIRecommendationLogger {

    public void saveRecommendation(
            String recommendation,
            double accuracy
    ) {

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection()
        ) {

            String sql =
                    "INSERT INTO ai_recommendations " +
                            "(recommendation, accuracy_score) " +
                            "VALUES (?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(
                            sql
                    );

            statement.setString(
                    1,
                    recommendation
            );

            statement.setDouble(
                    2,
                    accuracy
            );

            statement.executeUpdate();

            System.out.println(
                    "AI recommendation saved"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}