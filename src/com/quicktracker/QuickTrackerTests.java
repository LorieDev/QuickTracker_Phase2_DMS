package com.quicktracker;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/*
Class: Quick Tracker Tests
Unit tests for QuickTracker's core features.
 */
public class QuickTrackerTests {

    private ItemCatalog catalog;

    @BeforeEach
    void setup() {
        catalog = new ItemCatalog();
    }

    @Test
    void testAddItem() {
        Item item = new Item(1, "Phone", 10, 499.99, "Electronics", "TechWorld");
        assertTrue(catalog.addItem(item), "Item should be added successfully");
        assertFalse(catalog.addItem(item), "Duplicate item should not be added");
    }

    @Test
    void testRemoveItem() {
        Item item = new Item(2, "Laptop", 5, 899.99, "Electronics", "TechWorld");
        catalog.addItem(item);
        assertTrue(catalog.removeItem(2), "Item should be removed");
        assertFalse(catalog.removeItem(2), "Cannot remove item twice");
    }

    @Test
    void testUpdateItem() {
        Item item = new Item(3, "Tablet", 8, 299.99, "Electronics", "TechWorld");
        catalog.addItem(item);
        assertTrue(catalog.updateItem(3, 349.99), "Price should be updated");
        assertFalse(catalog.updateItem(9, 100.00), "Updating non-existent item should fail");
    }

    @Test
    void testCalculateTotalValue() {
        catalog.addItem(new Item(4, "Monitor", 2, 150.0, "Office", "ScreenCo"));
        catalog.addItem(new Item(5, "Keyboard", 5, 30.0, "Office", "KeyCo"));
        assertEquals(2 * 150.0 + 5 * 30.0, catalog.calculateTotalValue(), 0.01, "Total value should be correct");
    }

    @Test
    void testLoadFromFile_Invalid() {
        assertFalse(catalog.loadFromFile("wrongfile.txt"), "Invalid file should return false");
    }
}
