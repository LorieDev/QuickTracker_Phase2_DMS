package com.quicktracker;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/**
 * Class: ItemCatalog
 * Purpose:
 *  - Acts as the "backend" or data manager for the QuickTracker system.
 *  - Stores a list of Item objects and performs CRUD operations:
 *      C → Create (add new items)
 *      R → Read (display all items)
 *      U → Update (modify existing items)
 *      D → Delete (remove items)
 *  - Also calculates total inventory value and loads data from a text file.
 */
public class ItemCatalog {

    // === List that holds all items in memory ===
    private final List<Item> items = new ArrayList<>();

    /**
     * Loads items from a text file.
     * Each line of the file must follow this format:
     * name,category,supplier,quantity,price,description
     *
     * @param filename name or path of the file to load
     * @return true if loaded successfully, false if file not found or invalid
     */
    public boolean loadFromFile(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            items.clear(); // Remove any old data
            int id = 1;

            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                if (parts.length == 6) {
                    String name = parts[0].trim();
                    String category = parts[1].trim();
                    String supplier = parts[2].trim();
                    int quantity = Integer.parseInt(parts[3].trim());
                    double price = Double.parseDouble(parts[4].trim());
                    String description = parts[5].trim();

                    items.add(new Item(id++, name, category, supplier, quantity, price, description));
                }
            }
            return true;
        } catch (FileNotFoundException e) {
            return false; // File not found
        } catch (Exception e) {
            System.out.println("⚠ Error reading file: " + e.getMessage());
            return false;
        }
    }

    /**
     * Adds a new item to the list.
     *
     * @return message describing the result (used by GUI to display feedback)
     */
    public String addItem(String name, String category, String supplier, int quantity, double price) {
        int id = items.size() + 1;
        String description = "Newly added item";
        items.add(new Item(id, name, category, supplier, quantity, price, description));
        return "✅ Item added successfully: " + name;
    }

    /**
     * Updates an item name by its ID.
     *
     * @return message describing success or failure
     */
    public String updateItemName(int id, String newName) {
        for (Item item : items) {
            if (item.getId() == id) {
                item.setName(newName);
                return "✅ Item ID " + id + " updated to: " + newName;
            }
        }
        return "⚠ Item with ID " + id + " not found.";
    }

    /**
     * Removes an item from the list by ID.
     *
     * @return message describing success or failure
     */
    public String removeItem(int id) {
        boolean removed = items.removeIf(item -> item.getId() == id);
        if (removed) {
            return "✅ Item with ID " + id + " removed.";
        }
        return "⚠ Item with ID " + id + " not found.";
    }

    /**
     * Displays all items in a formatted list.
     *
     * @return formatted string of all items
     */
    public String getAllItems() {
        if (items.isEmpty()) return "No items found in the catalog.";
        StringBuilder sb = new StringBuilder();
        for (Item item : items) {
            sb.append(item).append("\n");
        }
        return sb.toString();
    }

    /**
     * Calculates the total dollar value of all inventory items.
     *
     * @return total inventory value
     */
    public double calculateTotalValue() {
        double total = 0;
        for (Item item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }
}
