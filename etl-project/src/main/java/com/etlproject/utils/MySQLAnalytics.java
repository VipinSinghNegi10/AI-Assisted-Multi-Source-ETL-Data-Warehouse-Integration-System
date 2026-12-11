package com.etlproject.utils;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class MySQLAnalytics {

    public void runAnalytics() {

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection();

                Statement statement =
                        connection
                                .createStatement()
        ) {

            System.out.println(
                    "\n===== MONTHLY GMV ====="
            );

            ResultSet rs1 =
                    statement.executeQuery(

                            "SELECT d.year,d.month," +
                                    "SUM(f.amount) AS total_sales " +
                                    "FROM fact_order f " +
                                    "JOIN dim_date d " +
                                    "ON f.date_key=d.date_key " +
                                    "GROUP BY d.year,d.month " +
                                    "ORDER BY d.year,d.month"
                    );

            while (rs1.next()) {

                System.out.println(

                        rs1.getInt("year")
                                + "-"
                                + rs1.getInt("month")
                                + " : "
                                + rs1.getDouble(
                                "total_sales"
                        )
                );
            }

            System.out.println(
                    "\n===== PRODUCT SALES ====="
            );

            ResultSet rs2 =
                    statement.executeQuery(

                            "SELECT i.item_name," +
                                    "SUM(f.amount) total_sales " +
                                    "FROM fact_order f " +
                                    "JOIN dim_item i " +
                                    "ON f.item_key=i.item_key " +
                                    "GROUP BY i.item_name " +
                                    "ORDER BY total_sales DESC"
                    );

            while (rs2.next()) {

                System.out.println(

                        rs2.getString(
                                "item_name"
                        )
                                + " : "
                                + rs2.getDouble(
                                "total_sales"
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}