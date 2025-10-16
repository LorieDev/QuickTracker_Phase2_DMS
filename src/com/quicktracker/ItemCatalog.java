package com.quicktracker;

import java.io.*;
import java.util.*;

/**
 * Handles CRUD operations and custom actions on the item list.
 */
public class ItemCatalog {
    private final List<Item> items = new ArrayList<>();

    // Load data from text file
    public boolean loadFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            items.clear();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 6) {
                    Item item = new Item(
                            Integer.parseInt(data[0].trim()),
                            data[1].trim(),
                            Integer.parseInt(data[2].trim()),
                            Double.parseDouble(data[3].trim()),
                            data[4].trim(),
                            data[5].trim());
                    items.add(item);
                }
            }
            return true;
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
            return false;
        }
    }

    // Create
    public boolean addItem(Item newItem) {
        if (items.stream().anyMatch(i -> i.getId() == newItem.getId())) return false;
        items.add(newItem);
        return true;
    }

    // Read
    public void displayAll() {
        if (items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }
        items.forEach(System.out::println);
    }

    // Update
    public boolean updateItem(int id, double newPrice) {
        for (Item item : items) {
            if (item.getId() == id) {
                item.setPrice(newPrice);
                return true;
            }
        }
        return false;
    }

    // Delete
    public boolean removeItem(int id) {
        return items.removeIf(item -> item.getId() == id);
    }

    // Custom Action – Calculate total inventory value
    public double calculateTotalValue() {
        return items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
    }

    // For testing purposes
    public List<Item> getItems() { return items; }
}
