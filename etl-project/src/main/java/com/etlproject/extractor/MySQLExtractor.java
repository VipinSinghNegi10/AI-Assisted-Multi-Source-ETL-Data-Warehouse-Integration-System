package com.etlproject.extractor;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MySQLExtractor
        implements Extractor {

    @Override
    public List<Map<String, Object>>
    extract() {

        List<Map<String, Object>>
                extractedData =
                new ArrayList<>();

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection()
        ) {

            // Get last sync time
            String syncQuery =
                    "SELECT last_sync_time " +
                            "FROM etl_sync_tracker " +
                            "WHERE id = 1";

            Timestamp lastSyncTime;

            PreparedStatement syncStatement =
                    connection.prepareStatement(
                            syncQuery
                    );

            ResultSet syncResult =
                    syncStatement.executeQuery();

            syncResult.next();

            lastSyncTime =
                    syncResult.getTimestamp(
                            "last_sync_time"
                    );

            // Incremental extraction
            String sql =
                    "SELECT * FROM source_orders " +
                            "WHERE updated_at > ?";

            PreparedStatement statement =
                    connection.prepareStatement(
                            sql
                    );

            statement.setTimestamp(
                    1,
                    lastSyncTime
            );

            ResultSet resultSet =
                    statement.executeQuery();

            while (
                    resultSet.next()
            ) {

                Map<String, Object>
                        row =
                        new LinkedHashMap<>();

                row.put(
                        "order_id",
                        resultSet.getInt(
                                "order_id"
                        )
                );

                row.put(
                        "user_id",
                        resultSet.getInt(
                                "user_id"
                        )
                );

                row.put(
                        "amount",
                        resultSet.getDouble(
                                "amount"
                        )
                );

                row.put(
                        "item_id",
                        resultSet.getInt(
                                "item_id"
                        )
                );

                row.put(
                        "item_name",
                        resultSet.getString(
                                "item_name"
                        )
                );

                row.put(
                        "category",
                        resultSet.getString(
                                "category"
                        )
                );

                row.put(
                        "updated_at",
                        resultSet.getTimestamp(
                                "updated_at"
                        )
                );

                extractedData.add(row);
            }

            System.out.println(
                    extractedData.size()
                            + " incremental records extracted"
            );

        } catch (Exception e) {

            System.out.println(
                    "MySQL Extraction Failed: "
                            + e.getMessage()
            );
        }

        return extractedData;
    }
}