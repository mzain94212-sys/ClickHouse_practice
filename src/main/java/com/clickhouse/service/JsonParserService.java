package com.clickhouse.service;

import com.clickhouse.model.Earthquake;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public class JsonParserService {

    public List<Earthquake> parse(String json) {

        List<Earthquake> earthquakes = new ArrayList<>();

        try {

            ObjectMapper mapper = new ObjectMapper();

            JsonNode root = mapper.readTree(json);

            JsonNode features = root.get("features");

            for (JsonNode feature : features) {

                String id = feature.get("id").asText();

                JsonNode properties = feature.get("properties");

                String place = properties.get("place").asText();

                double magnitude = properties.get("mag").asDouble();

                long timeMillis = properties.get("time").asLong();

                String eventTime =
                        java.time.Instant.ofEpochMilli(timeMillis)
                                .toString()
                                .replace("T", " ")
                                .replace("Z", "");

                JsonNode coordinates =
                        feature.get("geometry").get("coordinates");

                double longitude = coordinates.get(0).asDouble();
                double latitude = coordinates.get(1).asDouble();

                earthquakes.add(
                        new Earthquake(
                                id,
                                place,
                                magnitude,
                                eventTime,
                                latitude,
                                longitude
                        )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return earthquakes;
    }
}