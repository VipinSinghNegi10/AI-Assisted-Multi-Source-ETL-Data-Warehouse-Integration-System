package com.etlproject.utils;

import com.etlproject.config.DatabaseConfig;
import com.etlproject.config.MongoDBConfig;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DataConsistencyValidator {

    public void validateCSVPipeline(
            int sourceCount
    ) {

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection()
        ) {

            String sql =
                    "SELECT COUNT(*) " +
                            "FROM users_cleaned";

            PreparedStatement statement =
                    connection.prepareStatement(
                            sql
                    );

            ResultSet rs =
                    statement.executeQuery();

            rs.next();

            int targetCount =
                    rs.getInt(1);

            validate(
                    "CSV_TO_MYSQL",
                    sourceCount,
                    targetCount
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void validateWarehousePipeline(
            int sourceCount
    ) {

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection()
        ) {

            String sql =
                    "SELECT COUNT(*) " +
                            "FROM fact_order";

            PreparedStatement statement =
                    connection.prepareStatement(
                            sql
                    );

            ResultSet rs =
                    statement.executeQuery();

            rs.next();

            int targetCount =
                    rs.getInt(1);

            validate(
                    "MYSQL_WAREHOUSE",
                    sourceCount,
                    targetCount
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void validateMongoPipeline(
            int sourceCount
    ) {

        MongoCollection<Document>
                collection =
                MongoDBConfig
                        .getDatabase()
                        .getCollection(
                                "user_logs"
                        );

        long targetCount =
                collection.countDocuments();

        validate(
                "JSON_TO_MONGODB",
                sourceCount,
                (int) targetCount
        );
    }

    private void validate(
            String pipelineName,
            int sourceCount,
            int targetCount
    ) {

        System.out.println(
                "\n===== DATA CONSISTENCY ====="
        );

        System.out.println(
                pipelineName
        );

        System.out.println(
                "Source Count: "
                        + sourceCount
        );

        System.out.println(
                "Target Count: "
                        + targetCount
        );

        if (
                sourceCount
                        == targetCount
        ) {

            System.out.println(
                    "VALIDATION SUCCESS"
            );

        } else {

            System.out.println(
                    "VALIDATION FAILED"
            );

            logError(
                    pipelineName,
                    sourceCount,
                    targetCount
            );
        }
    }

    private void logError(
            String pipelineName,
            int sourceCount,
            int targetCount
    ) {

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection()
        ) {

            String sql =
                    "INSERT INTO " +
                            "etl_error_log " +
                            "(pipeline_name," +
                            "source_count," +
                            "target_count," +
                            "error_message) " +
                            "VALUES (?, ?, ?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(
                            sql
                    );

            statement.setString(
                    1,
                    pipelineName
            );

            statement.setInt(
                    2,
                    sourceCount
            );

            statement.setInt(
                    3,
                    targetCount
            );

            statement.setString(
                    4,
                    "Row count mismatch"
            );

            statement.executeUpdate();

            System.out.println(
                    "Error logged"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}