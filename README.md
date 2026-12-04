# Garage Billing System

A console-based Java + JDBC + MySQL garage billing application.

## Features
- Add a customer and their vehicle
- List customers, vehicles and available services
- Generate an invoice with multiple services and quantities
- Save invoice line-item prices at the time of billing
- Display invoice history and totals
- Use JDBC prepared statements and transactions

## Requirements
- JDK 8 or later
- MySQL 8.x (or a compatible MySQL server)
- MySQL Connector/J added to the IntelliJ project dependencies

## Database setup
1. Back up any existing database named `garage`.
2. Open `database.sql` in MySQL Workbench.
3. Read the warning at the top. This script drops and recreates `garage`.
4. Execute the script.

## IntelliJ setup
1. Open the `GarageBillingSystem` folder in IntelliJ IDEA.
2. Make sure `src` is marked as the Sources Root if IntelliJ does not detect it.
3. Add MySQL Connector/J to Project Structure > Modules > Dependencies (or add it as a library).
4. Set database environment variables in Run > Edit Configurations > Environment variables:
   - `GARAGE_DB_URL=jdbc:mysql://localhost:3306/garage`
   - `GARAGE_DB_USER=root`
   - `GARAGE_DB_PASSWORD=your_actual_mysql_password`
5. Run `App.java`.

If your MySQL root account has no password, leave `GARAGE_DB_PASSWORD` empty.

## Important design notes
- `invoices` stores the invoice header.
- `invoice_details` stores one row per service on an invoice.
- `unit_price` is copied into `invoice_details` when the invoice is created, so later service-price changes do not alter old invoices.
- Money is represented with `DECIMAL` in MySQL and `BigDecimal` in Java.
- The database script is for a fresh start and will delete an existing `garage` database if executed.
