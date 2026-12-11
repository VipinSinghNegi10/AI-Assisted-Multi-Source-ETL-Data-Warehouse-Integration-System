package com.etlproject.loader;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

public class FactOrderLoader
        implements Loader {

    @Override
    public void load(
            List<Map<String, Object>>
                    data
    ) {

        String sql =
                "INSERT INTO fact_order " +
                        "(order_id,user_key,item_key," +
                        "amount,date_key) " +
                        "VALUES (?, ?, ?, ?, ?)";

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
                                        "order_id"
                                ).toString()
                        )
                );

                statement.setInt(
                        2,
                        Integer.parseInt(
                                row.get(
                                        "user_id"
                                ).toString()
                        )
                );

                statement.setInt(
                        3,
                        Integer.parseInt(
                                row.get(
                                        "item_id"
                                ).toString()
                        )
                );

                statement.setDouble(
                        4,
                        Double.parseDouble(
                                row.get(
                                        "amount"
                                ).toString()
                        )
                );

                Timestamp timestamp =
                        (Timestamp)
                                row.get(
                                        "updated_at"
                                );

                java.sql.Date dateKey =
                        new java.sql.Date(
                                timestamp.getTime()
                        );

                statement.setDate(
                        5,
                        dateKey
                );

                statement.addBatch();

            }

            statement.executeBatch();

            System.out.println(
                    "fact_order loaded"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}