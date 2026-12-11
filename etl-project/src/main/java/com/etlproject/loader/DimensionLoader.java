package com.etlproject.loader;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Map;

public class DimensionLoader {

    public void loadUsers(
            List<Map<String, Object>> data
    ) {

        String sql =
                "INSERT IGNORE INTO dim_user " +
                        "(user_key) VALUES (?)";

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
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
                                row.get(
                                        "user_id"
                                ).toString()
                        )
                );

                statement.addBatch();
            }

            statement.executeBatch();

            System.out.println(
                    "dim_user loaded"
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    public void loadItems(
            List<Map<String, Object>> data
    ) {

        String sql =
                "INSERT IGNORE INTO dim_item " +
                        "(item_key,item_name,category) " +
                        "VALUES (?, ?, ?)";

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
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
                                row.get(
                                        "item_id"
                                ).toString()
                        )
                );

                statement.setString(
                        2,
                        row.get(
                                "item_name"
                        ).toString()
                );

                statement.setString(
                        3,
                        row.get(
                                "category"
                        ).toString()
                );

                statement.addBatch();
            }

            statement.executeBatch();

            System.out.println(
                    "dim_item loaded"
            );

        } catch (Exception e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }
    // ==========================
    // Load date Dimension
    // ==========================
    public void loadDates(
            List<Map<String, Object>>
                    data
    ) {

        String sql =
                "INSERT IGNORE INTO dim_date " +
                        "(date_key, year, month, day) " +
                        "VALUES (?, ?, ?, ?)";

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
                                sql
                        )
        ) {

            for (
                    Map<String, Object>
                            row : data
            ) {

                java.sql.Timestamp timestamp =
                        (java.sql.Timestamp)
                                row.get(
                                        "updated_at"
                                );

                java.sql.Date sqlDate =
                        new java.sql.Date(
                                timestamp.getTime()
                        );

                java.time.LocalDate
                        localDate =
                        sqlDate.toLocalDate();

                statement.setDate(
                        1,
                        sqlDate
                );

                statement.setInt(
                        2,
                        localDate.getYear()
                );

                statement.setInt(
                        3,
                        localDate.getMonthValue()
                );

                statement.setInt(
                        4,
                        localDate.getDayOfMonth()
                );

                statement.addBatch();
            }

            statement.executeBatch();

            System.out.println(
                    "dim_date loaded"
            );

        } catch (Exception e) {

            System.out.println(
                    "Date Dimension Load Failed: "
                            + e.getMessage()
            );
        }
    }
}