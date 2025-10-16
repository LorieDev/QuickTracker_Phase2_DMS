package com.quicktracker;

/*
Class: Item
Represents an item in inventory.
Each item contains 6 fields of mixed data types.
 */
public class Item {
    private int id;
    private String name;
    private int quantity;
    private double price;
    private String category;
    private String supplier;

    public Item(int id, String name, int quantity, double price, String category, String supplier) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.category = category;
        this.supplier = supplier;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getSupplier() { return supplier; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Qty: %d | Price: $%.2f | Category: %s | Supplier: %s",
                id, name, quantity, price, category, supplier);
    }
}
