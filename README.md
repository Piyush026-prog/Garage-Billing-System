# Garage Billing System

A console-based Garage Billing System developed using Java, JDBC and MySQL.

This project helps garage operators manage customers, vehicles, available services and billing operations through a menu-driven console application.

## Features

- Add customers with their vehicle details
- View registered customers and vehicles
- Display available garage services
- Select multiple services for a vehicle
- Specify service quantities
- Preview invoice and calculate the total bill
- Confirm and save invoices in MySQL
- View previously generated invoices

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- MySQL Connector/J
- IntelliJ IDEA

## Project Structure

```text
GarageBillingSystem/
├── src/
│   ├── config/
│   │   └── DbConfig.java
│   ├── entity/
│   │   ├── Customer.java
│   │   ├── Vehicle.java
│   │   ├── Service.java
│   │   ├── Invoice.java
│   │   └── InvoiceDetail.java
│   ├── services/
│   │   ├── CustomerServices.java
│   │   ├── VehicleService.java
│   │   ├── ServiceCatalogService.java
│   │   ├── InvoiceService.java
│   │   └── BillingService.java
│   └── App.java
├── database.sql
└── README.md
```

## Database Design

The application uses five MySQL tables:

1. `customers`
2. `vehicles`
3. `services`
4. `invoices`
5. `invoice_details`

The invoice and invoice-details relationship allows one invoice to contain multiple services.

## Setup Instructions

1. Clone the repository.
2. Create the MySQL database using `database.sql`.
3. Add MySQL Connector/J to your Java project.
4. Configure the database environment variables:

```text
GARAGE_DB_URL=jdbc:mysql://localhost:3306/garage
GARAGE_DB_USER=root
GARAGE_DB_PASSWORD=your_mysql_password
```

5. Run `App.java` from IntelliJ IDEA.

## Concepts Practiced

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Collections and Maps
- JDBC connectivity
- PreparedStatement
- SQL queries and foreign keys
- Database transactions
- Exception handling
- BigDecimal for monetary calculations

## Future Improvements

- Customer-wise invoice history
- Search customers by phone number
- Update and delete customer records
- Generate printable PDF invoices
- Add a graphical user interface

## Author

Piyush Paswan

Java Backend Development Learner
