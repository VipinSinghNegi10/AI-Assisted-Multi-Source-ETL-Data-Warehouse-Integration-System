package com.etlproject.utils;

import com.etlproject.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SyncTrackerUpdater {

    public void updateSyncTime() {

        String sql =
                "UPDATE etl_sync_tracker " +
                        "SET last_sync_time = NOW() " +
                        "WHERE id = 1";

        try (
                Connection connection =
                        DatabaseConfig
                                .getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
                                sql
                        )
        ) {

            statement.executeUpdate();

            System.out.println(
                    "Sync timestamp updated"
            );

        } catch (Exception e) {

            System.out.println(
                    "Sync Update Failed: "
                            + e.getMessage()
            );
        }
    }
}