package com.techforge.jdbc;

import java.sql.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

  
    private static final Scanner sc = new Scanner(System.in);
    private static final VehicleDAO vehicle = new VehicleDAO();

    

    public static void main(String[] args) {
        try (Connection c = DBConnection.getConnection()) {
            System.out.println("Connected to database: " + c.getCatalog());
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            System.out.println("Check MySQL service, database and db.properties.");
            return;
        }
        boolean run = true;
        while (run) {
            System.out.println("\n===== Vehicle Management =====");
            System.out.println("1. Display all vehicle data\n2. Add vehicle data\n3. Update vehicle data\n4. Delete vehicle data");
            System.out.println("0. Exit");
            int choice = readInt("Choice: ");
            switch (choice) {
                case 1 -> vehicle.displayAll();
                
                case 2 -> {
                    int id = readInt("Vehicle ID: ");
                    String brand = readText("Brand: ");
                    BigDecimal total_chalans = new BigDecimal(readText("Total Challans: "));
                    int challan_no = readInt("Challan No: ");
                    String challan_category = readText("Challan Category: ");
                    BigDecimal amount = new BigDecimal(readText("Amount: "));
                    String owner_name = readText("Owner Name: ");
                    BigDecimal owner_mobile = new BigDecimal(readText("Owner Mobile: "));

                    vehicle.add(id, brand, total_chalans, challan_no, challan_category, amount, owner_name, owner_mobile);
                }
                case 3 -> {
                    System.out.println("The Update will be done on the basis of vehicle ID. Please provide the new details for the vehicle.");
                    System.out.println("Enter the vehicle ID to update:");
                    int id = readInt("Vehicle ID: ");
                    String brand = readText("New Brand: ");
                    BigDecimal total_chalans = new BigDecimal(readText("New Total Challans: "));
                    int challan_no = readInt("New Challan No: ");
                    String challan_category = readText("New Challan Category: ");
                    BigDecimal amount = new BigDecimal(readText("New Amount: "));
                    String owner_name = readText("New Owner Name: ");
                    BigDecimal owner_mobile = new BigDecimal(readText("New Owner Mobile: "));
                    
                    vehicle.updateVehicle(id, brand, total_chalans, challan_no, challan_category, amount, owner_name, owner_mobile);
                
                }
                case 4 -> vehicle.delete(readInt("Vehicle  ID to delete: "));
               
                case 0 -> {
                    run = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid menu choice.");
            }
        }
        sc.close();
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                double v = Double.parseDouble(readText(prompt));
                if (v >= 0 && Double.isFinite(v))
                    return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Enter a valid non-negative number.");
        }
    }
}