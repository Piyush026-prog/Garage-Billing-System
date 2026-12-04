
-- Garage Billing System
-- Database: garage
-- MySQL 8.0+

CREATE DATABASE IF NOT EXISTS garage;
USE garage;

-- 1. Customers
CREATE TABLE IF NOT EXISTS customers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(80) NOT NULL,
    phone VARCHAR(20) NOT NULL
);

-- 2. Vehicles
CREATE TABLE IF NOT EXISTS vehicles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    number_plate VARCHAR(20) NOT NULL UNIQUE,
    model VARCHAR(80) NOT NULL,

    CONSTRAINT fk_vehicles_customer
        FOREIGN KEY (customer_id)
        REFERENCES customers(id)
);

-- 3. Available services
CREATE TABLE IF NOT EXISTS services (
    id INT AUTO_INCREMENT PRIMARY KEY,
    description VARCHAR(100) NOT NULL UNIQUE,
    cost DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_services_cost
        CHECK (cost >= 0)
);

-- 4. Invoices
CREATE TABLE IF NOT EXISTS invoices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    vehicle_id INT NOT NULL,
    invoice_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_invoices_customer
        FOREIGN KEY (customer_id)
        REFERENCES customers(id),

    CONSTRAINT fk_invoices_vehicle
        FOREIGN KEY (vehicle_id)
        REFERENCES vehicles(id)
);

-- 5. Invoice Details
CREATE TABLE IF NOT EXISTS invoice_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id INT NOT NULL,
    service_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    unit_price DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_details_invoice
        FOREIGN KEY (invoice_id)
        REFERENCES invoices(id),

    CONSTRAINT fk_details_service
        FOREIGN KEY (service_id)
        REFERENCES services(id),

    CONSTRAINT chk_details_quantity
        CHECK (quantity > 0),

    CONSTRAINT chk_details_price
        CHECK (unit_price >= 0)
);

-- Insert default services without duplicating them
INSERT IGNORE INTO services (description, cost) VALUES
('Oil Change', 1500.00),
('Engine Repair', 5000.00),
('Tyre Replacement', 3000.00),
('Washing', 500.00);

-- Display tables
SHOW TABLES;

-- Display available services
SELECT * FROM services;
