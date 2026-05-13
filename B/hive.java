CREATE DATABASE flight_db;
USE flight_db;

CREATE TABLE flights (
    flight_id INT,
    airline STRING,
    source STRING,
    destination STRING,
    dep_time STRING,
    arr_time STRING,
    dep_delay INT,
    arr_delay INT
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
STORED AS TEXTFILE;

DROP TABLE flights;

ALTER TABLE flights ADD COLUMNS (status STRING);

CREATE EXTERNAL TABLE flights_ext (
    flight_id INT,
    airline STRING,
    source STRING,
    destination STRING,
    dep_time STRING,
    arr_time STRING,
    dep_delay INT,
    arr_delay INT
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
STORED AS TEXTFILE
LOCATION '/user/hadoop/flight_data/';


LOAD DATA INPATH '/user/hadoop/flights.csv'
INTO TABLE flights;

INSERT INTO flights VALUES
(101, 'Indigo', 'Pune', 'Delhi', '10:00', '12:00', 5, 10);

ALTER TABLE flights ADD COLUMNS (gate STRING);

INSERT INTO flights VALUES
(102, 'AirIndia', 'Mumbai', 'Bangalore', '11:00', '13:30', 3, 8, 'OnTime', 'G5');

CREATE TABLE airlines (
    airline STRING,
    country STRING
);

INSERT INTO airlines VALUES ('Indigo', 'India');
INSERT INTO airlines VALUES ('AirIndia', 'India');

#join table
SELECT f.flight_id, f.airline, a.country
FROM flights f
JOIN airlines a
ON f.airline = a.airline;

CREATE INDEX flight_index
ON TABLE flights (flight_id)
AS 'COMPACT'
WITH DEFERRED REBUILD;

#build index
ALTER INDEX flight_index ON flights REBUILD;

SELECT dep_time, AVG(dep_delay) AS avg_delay
FROM flights
GROUP BY dep_time;