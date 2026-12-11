package com.etlproject.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfig {

    private static final String URL =
            "jdbc:mysql://localhost:3306/etl_project";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "root";

    public static Connection
    getConnection() {

        try {

            return DriverManager
                    .getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Database Connection Failed: "
                            + e.getMessage()
            );
        }
    }
}