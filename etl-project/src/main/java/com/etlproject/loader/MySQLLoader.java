package com.etlproject.loader;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;

public class MySQLLoader
        implements Loader {

    @Override
    public void load(
            List<Map<String, Object>> data
    ) {

        String sql =
                "INSERT INTO users_cleaned " +
                        "(id, name, email, phone, salary, updated_at) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection();

                PreparedStatement statement =
                        connection
                                .prepareStatement(
                                        sql
                                )
        ) {

            for (
                    Map<String, Object>
                            row : data
            ) {

                statement.setInt(
                        1,
                        Integer.parseInt(
                                row.get("id")
                                        .toString()
                        )
                );

                statement.setString(
                        2,
                        row.get("name")
                                .toString()
                );

                statement.setString(
                        3,
                        row.get("email")
                                .toString()
                );

                statement.setString(
                        4,
                        row.get("phone")
                                .toString()
                );

                statement.setDouble(
                        5,
                        Double.parseDouble(
                                row.get("salary")
                                        .toString()
                        )
                );

                statement.setDate(
                        6,
                        java.sql.Date.valueOf(
                                row.get(
                                        "updated_at"
                                ).toString()
                        )
                );

                statement.addBatch();
            }

            int[] results =
                    statement.executeBatch();

            System.out.println(
                    "\n" +
                            results.length +
                            " records inserted into MySQL successfully"
            );

        } catch (Exception e) {

            System.out.println(
                    "MySQL Load Failed: "
                            + e.getMessage()
            );
        }
    }
}