package com.quicktracker;

/**
 * Represents a single inventory item.
 * Each item has an ID, name, category, supplier, quantity, price, and description.
 */
public class Item {
    private int id;
    private String name;
    private String category;
    private String supplier;
    private int quantity;
    private double price;
    private String description;

    // Constructor (7 parameters)
    public Item(int id, String name, String category, String supplier,
                int quantity, double price, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.quantity = quantity;
        this.price = price;
        this.description = description;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getSupplier() { return supplier; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | %s | %s | Qty: %d | $%.2f | %s",
                id, name, category, supplier, quantity, price, description);
    }
}
