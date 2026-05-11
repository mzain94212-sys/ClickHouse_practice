package com.clickhouse;

import com.clickhouse.service.ApiService;
import com.clickhouse.service.ClickHouseService;
import com.clickhouse.service.JsonParserService;

public class Main {

    public static void main(String[] args) {

        ApiService apiService = new ApiService();

        JsonParserService parserService = new JsonParserService();

        ClickHouseService clickHouseService = new ClickHouseService();

        System.out.println("Fetching API data...");

        String json = apiService.fetchEarthquakeData();

        var earthquakes = parserService.parse(json);

        clickHouseService.saveEarthquakes(earthquakes);

        System.out.println("Data stored successfully.");
    }
}