-- Run this in MySQL to create schema
CREATE DATABASE IF NOT EXISTS car_rental_db;
USE car_rental_db;

CREATE TABLE IF NOT EXISTS branches (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  location VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS vehicles (
  id INT AUTO_INCREMENT PRIMARY KEY,
  model VARCHAR(100),
  type VARCHAR(50),
  price DOUBLE,
  status VARCHAR(20),
  branch_id INT,
  booking_count INT DEFAULT 0,
  FOREIGN KEY (branch_id) REFERENCES branches(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS booking (
  id INT AUTO_INCREMENT PRIMARY KEY,
  car_id INT,
  customer_name VARCHAR(100),
  start_date DATE,
  end_date DATE,
  total_amount DOUBLE,
  FOREIGN KEY (car_id) REFERENCES vehicles(id) ON DELETE CASCADE
);
