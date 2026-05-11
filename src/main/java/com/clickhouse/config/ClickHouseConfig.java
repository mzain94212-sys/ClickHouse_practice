package com.clickhouse.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ClickHouseConfig {

    private static final String URL = "jdbc:clickhouse://localhost:8123/realtime_monitor?compress=0&compress_algorithm=none";

    private static final String USER = "default";
    private static final String PASSWORD = "abc321";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}