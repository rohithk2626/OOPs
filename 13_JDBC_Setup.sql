-- Optional database setup for Experiment 13 (JDBC)
CREATE DATABASE IF NOT EXISTS oopsdb;
USE oopsdb;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    marks DOUBLE
);
