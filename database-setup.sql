-- MySQL Database Setup Script for Hibernate HQL Project
-- Database: fsadendexam

-- Create database
CREATE DATABASE IF NOT EXISTS fsadendexam;

-- Use the database
USE fsadendexam;

-- Create Transport table (will be auto-created by Hibernate, but here's the DDL for reference)
CREATE TABLE IF NOT EXISTS transport (
    transport_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    transport_name VARCHAR(100) NOT NULL,
    transport_date DATE,
    transport_status VARCHAR(50),
    origin VARCHAR(100),
    destination VARCHAR(100),
    vehicle_type VARCHAR(50),
    driver_name VARCHAR(100),
    capacity INT,
    current_load INT,
    cost DOUBLE,
    description TEXT,
    UNIQUE KEY unique_transport (transport_id)
);

-- Create index on status for better query performance
CREATE INDEX idx_status ON transport(transport_status);

-- Create index on destination for better query performance
CREATE INDEX idx_destination ON transport(destination);

-- Create index on date for better query performance
CREATE INDEX idx_date ON transport(transport_date);

-- View the table structure
SHOW TABLES;
DESC transport;

-- Insert sample data (optional - will be done by ClientDemo)
/*
INSERT INTO transport (transport_name, transport_date, transport_status, origin, destination, vehicle_type, driver_name, capacity, current_load, cost, description)
VALUES 
('Express Cargo', '2026-05-02', 'In Transit', 'Mumbai', 'Delhi', 'Truck', 'Rajesh Kumar', 5000, 4500, 2500.00, 'High-priority freight shipment'),
('Local Delivery', '2026-05-01', 'Completed', 'Bangalore', 'Hyderabad', 'Van', 'Priya Singh', 2000, 1800, 1200.00, 'Regular city logistics'),
('International Freight', '2026-04-30', 'Pending', 'Chennai', 'Pune', 'Container', 'Vikram Patel', 8000, 7500, 3500.00, 'International shipment via container'),
('Cold Storage', '2026-05-03', 'In Transit', 'Kolkata', 'Gujarat', 'Refrigerated Van', 'Anita Desai', 3000, 2800, 2000.00, 'Temperature-controlled cargo');

-- Verify data
SELECT * FROM transport;
*/
