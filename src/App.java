import entity.Customer;
import entity.Invoice;
import entity.Service;
import entity.Vehicle;
import services.BillingService;
import services.CustomerServices;
import services.InvoiceService;
import services.ServiceCatalogService;
import services.VehicleService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class App {
    private static final Scanner SCANNER = new Scanner(System.in);

    private static final CustomerServices customerServices = new CustomerServices();
    private static final VehicleService vehicleService = new VehicleService();
    private static final ServiceCatalogService catalogService = new ServiceCatalogService();
    private static final BillingService billingService = new BillingService();
    private static final InvoiceService invoiceService = new InvoiceService();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("       GARAGE BILLING SYSTEM      ");
        System.out.println("==================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            try {
                switch (choice) {
                    case 1:
                        addCustomerWithVehicle();
                        break;
                    case 2:
                        showCustomers();
                        break;
                    case 3:
                        showVehicles();
                        break;
                    case 4:
                        showServices();
                        break;
                    case 5:
                        generateInvoice();
                        break;
                    case 6:
                        showInvoices();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Thank you for using Garage Billing System.");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 1 to 7.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
                System.out.println("Check your MySQL server, database and connection settings.");
            } catch (IllegalArgumentException e) {
                System.out.println("Input error: " + e.getMessage());
            }

            System.out.println();
        }
        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Add customer with vehicle");
        System.out.println("2. View all customers");
        System.out.println("3. View all vehicles");
        System.out.println("4. View available services");
        System.out.println("5. Generate invoice");
        System.out.println("6. Show all invoices");
        System.out.println("7. Exit");
    }

    private static void addCustomerWithVehicle() throws SQLException {
        System.out.println("\n--- Add Customer ---");
        String name = readText("Customer name: ");
        String phone = readText("Phone number: ");

        Customer customer = new Customer(0, name, phone);
        int customerId = customerServices.addCustomer(customer);

        System.out.println("Customer saved. Customer ID: " + customerId);
        System.out.println("\n--- Add Vehicle ---");
        String numberPlate = readText("Vehicle number plate: ").toUpperCase();
        String model = readText("Vehicle model: ");

        Vehicle vehicle = new Vehicle(0, customerId, numberPlate, model);
        int vehicleId = vehicleService.addVehicle(vehicle);

        System.out.println("Vehicle saved. Vehicle ID: " + vehicleId);
    }

    private static void showCustomers() throws SQLException {
        List<Customer> customers = customerServices.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    private static void showVehicles() throws SQLException {
        List<Vehicle> vehicles = vehicleService.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }

//    private static void showServices() throws SQLException {
//        List<Service> services = catalogService.getAllServices();
//        if (services.isEmpty()) {
//            System.out.println("No services found.");
//            return;
//        }
//        for (Service service : services) {
//            System.out.println(service);
//        }
//    }

    private static void showServices() throws SQLException {

        List<Service> services = catalogService.getAllServices();

        System.out.println("\n========== AVAILABLE SERVICES ==========");

        System.out.printf("%-10s %-25s %-15s%n",
                "ID", "SERVICE", "PRICE");

        System.out.println("-----------------------------------------------");

        for (Service service : services) {

            System.out.printf("%-10d %-25s ₹%-14s%n",
                    service.getId(),
                    service.getDescription(),
                    service.getCost());
        }

        System.out.println("-----------------------------------------------");
    }

//    private static void generateInvoice() throws SQLException {
//        System.out.println("\n--- Generate Invoice ---");
//        showCustomers();
//        int customerId = readInt("Enter customer ID: ");
//
//        showVehicles();
//        int vehicleId = readInt("Enter vehicle ID: ");
//
//        System.out.println("\nAvailable services:");
//        showServices();
//
//        List<Integer> serviceIds = new ArrayList<>();
//        List<Integer> quantities = new ArrayList<>();
//
//        System.out.println("Enter service IDs one by one. Enter 0 when finished.");
//        while (true) {
//            int serviceId = readInt("Service ID (0 to finish): ");
//            if (serviceId == 0) {
//                break;
//            }
//            int quantity = readInt("Quantity: ");
//            if (quantity <= 0) {
//                System.out.println("Quantity must be at least 1.");
//                continue;
//            }
//            serviceIds.add(serviceId);
//            quantities.add(quantity);
//        }
//
//        if (serviceIds.isEmpty()) {
//            System.out.println("Invoice cancelled: select at least one service.");
//            return;
//        }
//
//        int invoiceId = billingService.createInvoice(customerId, vehicleId, serviceIds, quantities);
//        System.out.println("Invoice generated successfully. Invoice ID: " + invoiceId);
//    }


    private static void generateInvoice() throws SQLException {

        System.out.println("\n========== GENERATE INVOICE ==========");

        // Step 1: Select customer
        showCustomers();
        int customerId = readInt("Enter customer ID: ");

        // Step 2: Select vehicle
        showVehicles();
        int vehicleId = readInt("Enter vehicle ID: ");

        // Step 3: Fetch available services
        List<Service> availableServices = catalogService.getAllServices();

        if (availableServices.isEmpty()) {
            System.out.println("No services available.");
            return;
        }

        // Store selected service IDs and quantities
        Map<Integer, Integer> selectedServices = new LinkedHashMap<>();

        System.out.println("\n========== SELECT SERVICES ==========");

        for (Service service : availableServices) {
            System.out.printf("%d. %-25s ₹%s%n",
                    service.getId(),
                    service.getDescription(),
                    service.getCost());
        }

        System.out.println("\nEnter 0 when you have finished selecting services.");

        // Step 4: Take service selections
        while (true) {

            int serviceId = readInt("\nEnter service ID: ");

            if (serviceId == 0) {
                break;
            }

            Service selectedService = null;

            for (Service service : availableServices) {
                if (service.getId() == serviceId) {
                    selectedService = service;
                    break;
                }
            }

            if (selectedService == null) {
                System.out.println("Invalid service ID. Try again.");
                continue;
            }

            if (selectedServices.containsKey(serviceId)) {
                System.out.println("This service is already selected.");
                continue;
            }

            int quantity = readInt("Enter quantity: ");

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                continue;
            }

            selectedServices.put(serviceId, quantity);

            System.out.println(selectedService.getDescription()
                    + " added successfully.");
        }

        if (selectedServices.isEmpty()) {
            System.out.println("No services selected. Invoice cancelled.");
            return;
        }

        // Step 5: Calculate and display bill preview
        BigDecimal total = BigDecimal.ZERO;

        System.out.println("\n========== BILL PREVIEW ==========");

        System.out.printf("%-22s %-10s %-12s %-12s%n",
                "SERVICE", "QUANTITY", "PRICE", "TOTAL");

        System.out.println("----------------------------------------------------");

        for (Map.Entry<Integer, Integer> entry : selectedServices.entrySet()) {

            int serviceId = entry.getKey();
            int quantity = entry.getValue();

            for (Service service : availableServices) {

                if (service.getId() == serviceId) {

                    BigDecimal lineTotal = service.getCost()
                            .multiply(BigDecimal.valueOf(quantity));

                    total = total.add(lineTotal);

                    System.out.printf("%-22s %-10d ₹%-11s ₹%-11s%n",
                            service.getDescription(),
                            quantity,
                            service.getCost(),
                            lineTotal);

                    break;
                }
            }
        }

        System.out.println("----------------------------------------------------");
        System.out.println("GRAND TOTAL: ₹" + total);

        // Step 6: Confirm invoice
        String confirmation = readText(
                "\nConfirm invoice generation? (yes/no): "
        );

        if (!confirmation.equalsIgnoreCase("yes")
                && !confirmation.equalsIgnoreCase("y")) {

            System.out.println("Invoice generation cancelled.");
            return;
        }

        // Step 7: Prepare lists for BillingService
        List<Integer> serviceIds = new ArrayList<>();
        List<Integer> quantities = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : selectedServices.entrySet()) {
            serviceIds.add(entry.getKey());
            quantities.add(entry.getValue());
        }

        // Step 8: Save invoice in database
        int invoiceId = billingService.createInvoice(
                customerId,
                vehicleId,
                serviceIds,
                quantities
        );

        System.out.println("\nInvoice generated successfully!");
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("Final Amount: ₹" + total);
    }


    private static void showInvoices() throws SQLException {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        if (invoices.isEmpty()) {
            System.out.println("No invoices found.");
            return;
        }
        for (Invoice invoice : invoices) {
            System.out.println(invoice);
            System.out.println("----------------------------------");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}






//import config.DbConfig;
//import java.sql.Connection;
//
//public class App {
//    public static void main(String[] args) {
//
//        try (Connection conn = DbConfig.getConnection()) {
//            System.out.println("MySQL Connected Successfully!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
