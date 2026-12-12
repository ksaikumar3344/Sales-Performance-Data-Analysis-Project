USE sales_analysis;
-- Total revenue
SELECT SUM(quantity * unit_price) AS revenue FROM sales;

-- Total units
SELECT SUM(quantity) AS units FROM sales;

-- Top products by units
SELECT product, SUM(quantity) AS units FROM sales GROUP BY product ORDER BY units DESC, product LIMIT 5;

-- Regional revenue
SELECT region, SUM(quantity * unit_price) AS revenue FROM sales GROUP BY region ORDER BY revenue DESC;

-- Category revenue
SELECT category, SUM(quantity * unit_price) AS revenue FROM sales GROUP BY category ORDER BY revenue DESC;

-- Monthly revenue
SELECT DATE_FORMAT(sale_date, '%Y-%m') AS month, SUM(quantity * unit_price) AS revenue FROM sales GROUP BY month ORDER BY month;