package com.quicktracker;

import java.util.Scanner;

/*
Class: Quick Tracker App
 Controls the main menu and connects user actions
 to the ItemCatalog methods.
 */
public class QuickTrackerApp {
    private final ItemCatalog catalog = new ItemCatalog();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = InputValidator.getInt(scanner, "Enter option: ");

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter file path: ");
                    String path = scanner.nextLine();
                    boolean loaded = catalog.loadFromFile(path);
                    System.out.println(loaded ? "Items loaded successfully." : "Failed to load file.");
                }
                case 2 -> addItemMenu();
                case 3 -> catalog.displayAll();
                case 4 -> updateItemMenu();
                case 5 -> removeItemMenu();
                case 6 -> System.out.println("Total value: $" + catalog.calculateTotalValue());
                case 0 -> {
                    System.out.println("Exiting Quick Tracker. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n===== Quick Tracker Menu =====");
        System.out.println("1. Load Items from File");
        System.out.println("2. Add New Item");
        System.out.println("3. Display All Items");
        System.out.println("4. Update Item");
        System.out.println("5. Remove Item");
        System.out.println("6. Calculate Total Inventory Value");
        System.out.println("0. Exit");
        System.out.println("==============================");
    }

    private void addItemMenu() {
        int id = InputValidator.getInt(scanner, "Enter item ID: ");
        String name = InputValidator.getString(scanner, "Enter item name: ");
        int qty = InputValidator.getInt(scanner, "Enter quantity: ");
        double price = InputValidator.getDouble(scanner, "Enter price: ");
        String category = InputValidator.getString(scanner, "Enter category: ");
        String supplier = InputValidator.getString(scanner, "Enter supplier: ");

        boolean added = catalog.addItem(new Item(id, name, qty, price, category, supplier));
        System.out.println(added ? "Item added successfully." : "Item already exists.");
    }

    private void updateItemMenu() {
        int id = InputValidator.getInt(scanner, "Enter item ID to update: ");
        double newPrice = InputValidator.getDouble(scanner, "Enter new price: ");
        boolean updated = catalog.updateItem(id, newPrice);
        System.out.println(updated ? "Item updated." : "Item not found.");
    }

    private void removeItemMenu() {
        int id = InputValidator.getInt(scanner, "Enter item ID to remove: ");
        boolean removed = catalog.removeItem(id);
        System.out.println(removed ? "Item removed." : "Item not found.");
    }
}
