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
                case 1 -> catalog.loadFromFile("items.txt");
                case 2 -> addItem();
                case 3 -> System.out.println(catalog.getAllItems());
                case 4 -> updateItem();
                case 5 -> removeItem();
                case 6 -> System.out.println("Total Inventory Value: $" + catalog.calculateTotalValue());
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

    private void addItem() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter category: ");
        String category = scanner.nextLine();
        System.out.print("Enter supplier: ");
        String supplier = scanner.nextLine();
        int quantity = InputValidator.getInt(scanner, "Enter quantity: ");
        double price = InputValidator.getDouble(scanner, "Enter price: ");

        catalog.addItem(name, category, supplier, quantity, price);
    }

    private void updateItem() {
        int id = InputValidator.getInt(scanner, "Enter ID to update: ");
        System.out.print("Enter new name: ");
        String newName = scanner.nextLine();
        catalog.updateItemName(id, newName);
    }

    private void removeItem() {
        int id = InputValidator.getInt(scanner, "Enter ID to remove: ");
        catalog.removeItem(id);
    }

    public static void main(String[] args) {
        QuickTrackerApp app = new QuickTrackerApp();
        app.run();
    }
}