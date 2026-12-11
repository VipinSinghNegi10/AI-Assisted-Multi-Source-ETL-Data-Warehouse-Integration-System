package com.etlproject.utils;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class ETLLogger {

    public void logExecution(
            long startTime,
            long endTime,
            int rowsProcessed,
            int successCount,
            int failureCount
    ) {

        String sql =
                "INSERT INTO etl_log " +
                        "(start_time, end_time, " +
                        "rows_processed, success_count, " +
                        "failure_count, execution_time_ms) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection connection =
                        DatabaseConfig.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setTimestamp(
                    1,
                    new Timestamp(startTime)
            );

            statement.setTimestamp(
                    2,
                    new Timestamp(endTime)
            );

            statement.setInt(
                    3,
                    rowsProcessed
            );

            statement.setInt(
                    4,
                    successCount
            );

            statement.setInt(
                    5,
                    failureCount
            );

            statement.setLong(
                    6,
                    endTime - startTime
            );

            statement.executeUpdate();

            System.out.println(
                    "\nETL execution logged successfully"
            );

        } catch (Exception e) {

            System.out.println(
                    "ETL Log Failed: "
                            + e.getMessage()
            );
        }
    }
}