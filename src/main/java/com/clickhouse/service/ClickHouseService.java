package com.clickhouse.service;

import com.clickhouse.config.ClickHouseConfig;
import com.clickhouse.model.Earthquake;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class ClickHouseService {

    public void saveEarthquakes(List<Earthquake> earthquakes) {

        String sql = """
            INSERT INTO earthquakes
            (id, place, magnitude, event_time, latitude, longitude)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (
                Connection connection =
                        ClickHouseConfig.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            for (Earthquake eq : earthquakes) {

                statement.setString(1, eq.getId());
                statement.setString(2, eq.getPlace());
                statement.setDouble(3, eq.getMagnitude());
                statement.setString(4, eq.getEventTime());
                statement.setDouble(5, eq.getLatitude());
                statement.setDouble(6, eq.getLongitude());

                statement.addBatch();
            }

            statement.executeBatch();

            System.out.println(
                    "Inserted: " + earthquakes.size() + " earthquakes"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}