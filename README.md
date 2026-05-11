# ClickHouse Real-Time Earthquake Monitoring System

A real-time data engineering pipeline that fetches live earthquake data from the **USGS API**, processes it in **Java**, and stores it in **ClickHouse** for fast analytical queries.

---

## Architecture

```
USGS Earthquake API
        ↓
Java Ingestion App
        ↓
JSON Parser
        ↓
ClickHouse Database
        ↓
SQL Analytics Queries
```

---

## What This Project Does

- Fetches real-time earthquake data from the USGS API
- Parses JSON responses into structured Java objects
- Stores data in ClickHouse (columnar database)
- Enables fast analytics using SQL
- Supports time-series queries

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core application logic |
| Maven | Build & dependency management |
| ClickHouse | Columnar database for analytics |
| WSL Ubuntu | Local Linux environment |
| USGS Earthquake API | Real-time earthquake data source |

---

## Prerequisites

Install the following before getting started:

```bash
sudo apt update
sudo apt install openjdk-21-jdk -y
sudo apt install maven -y
```

Verify installations:

```bash
java -version
mvn -version
```

---

## ClickHouse Setup (WSL Ubuntu)

### 1. Install ClickHouse

```bash
curl https://clickhouse.com/ | sh
sudo mv clickhouse /usr/local/bin/
```

### 2. Start ClickHouse Server

```bash
clickhouse server
```

> Keep this terminal running

### 3. Open ClickHouse Client (new terminal)

```bash
clickhouse client
```

---

## Database & Table Setup

Run these commands inside the ClickHouse client:

### Create Database

```sql
CREATE DATABASE realtime_monitor;
USE realtime_monitor;
```

### Create Table

```sql
CREATE TABLE earthquakes
(
    id         String,
    place      String,
    magnitude  Float64,
    event_time DateTime,
    latitude   Float64,
    longitude  Float64
)
ENGINE = MergeTree()
ORDER BY event_time;
```

---

## Running the Java Project

### 1. Clone the Repository

```bash
git clone <repo-url>
cd clickhouse-earthquake-monitor
```

Or open directly in VS Code:

```bash
code .
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.clickhouse.Main"
```

---

## Data Flow

```
1. Java sends HTTP GET request to USGS API
2. Receives JSON response
3. Parses earthquake records
4. Converts into Java objects
5. Inserts into ClickHouse via JDBC
```

---

## Querying the Data

Open the ClickHouse client and run any of the queries below:

### View All Records

```sql
SELECT * FROM earthquakes;
```

### Top 5 Strongest Earthquakes

```sql
SELECT *
FROM earthquakes
ORDER BY magnitude DESC
LIMIT 5;
```

### Filter by Location

```sql
SELECT *
FROM earthquakes
WHERE place LIKE '%California%';
```

### Count Total Records

```sql
SELECT count(*) FROM earthquakes;
```

### Time-Based Analysis (Hourly)

```sql
SELECT toHour(event_time) AS hour, count(*) AS total
FROM earthquakes
GROUP BY hour
ORDER BY hour;
```

---

## Project Structure

```
clickhouse-earthquake-monitor/
│
├── pom.xml
├── README.md
│
└── src/
    └── main/
        └── java/com/clickhouse/
            ├── Main.java
            ├── config/
            │   └── ClickHouseConfig.java
            ├── model/
            │   └── Earthquake.java
            └── service/
                ├── ApiService.java
                ├── JsonParserService.java
                └── ClickHouseService.java
```

---

## Real-Time Polling (Optional Upgrade)

To run the ingestion pipeline continuously, add a loop in `Main.java`:

```java
while (true) {
    // Fetch from API
    // Parse JSON
    // Insert into ClickHouse
    Thread.sleep(300000); // Poll every 5 minutes
}
```

---

## Maven Dependency

Add this to your `pom.xml` for ClickHouse JDBC support:

```xml
<dependency>
    <groupId>com.clickhouse</groupId>
    <artifactId>clickhouse-jdbc</artifactId>
    <version>0.6.0</version>
</dependency>
```

---

## Key Concepts Covered

- REST API ingestion in Java
- JSON parsing and object mapping
- JDBC connection to ClickHouse
- Batch inserts for performance
- ClickHouse MergeTree engine
- Time-series analytics with SQL

---

## API Reference

**USGS Earthquake Hazards Program**
- Docs: https://earthquake.usgs.gov/fdsnws/event/1/

---
