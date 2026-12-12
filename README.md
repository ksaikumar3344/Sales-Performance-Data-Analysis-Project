# Sales Performance Data Analysis

A Java console application using JDBC and MySQL to import and analyze retail sales.

## Dataset
500 synthetic transactions generated with a fixed random seed, January–June 2026. Prices are illustrative INR amounts, not real business data. CSV fields: sale ID, date, product, category, region, quantity, unit price. Revenue = quantity × unit price (gross sales, no discounts or returns).

## Setup
1. Install JDK 17, Maven, MySQL Server 8 and MySQL Workbench.
2. Open `sql/setup.sql` in Workbench and execute all statements.
3. Open a terminal in this project folder. Run `mvn compile exec:java`.
4. Enter your local MySQL username and password. Never commit credentials.
5. Optionally run `sql/analysis.sql` in Workbench after import.

## Expected checks (fresh database)
- Rows: 500
- Revenue: INR 28,206,140
- Units: 2,805

The program imports using prepared statements and skips existing sale IDs; it does not update existing records. The CSV parser supports the simple unquoted format supplied here. Reports cover total revenue, units, top products, regional, category and monthly revenue.

## Limitations
Synthetic dataset; console reports only; no GUI or forecasting.
