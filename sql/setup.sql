CREATE DATABASE IF NOT EXISTS sales_analysis;
USE sales_analysis;
CREATE TABLE IF NOT EXISTS sales (sale_id INT PRIMARY KEY, sale_date DATE NOT NULL, product VARCHAR(80) NOT NULL, category VARCHAR(50) NOT NULL, region VARCHAR(20) NOT NULL, quantity INT NOT NULL CHECK(quantity > 0), unit_price DECIMAL(12,2) NOT NULL CHECK(unit_price >= 0));
