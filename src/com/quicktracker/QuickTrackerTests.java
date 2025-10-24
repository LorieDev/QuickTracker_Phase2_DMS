package com.quicktracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for QuickTracker Project.
 * Tests CRUD and total value calculation.
 */
public class QuickTrackerTests {

    private ItemCatalog catalog;

    @BeforeEach
    void setup() {
        catalog = new ItemCatalog();
    }

    @Test
    void testAddItem() {
        catalog.addItem("Laptop", "Electronics", "Dell", 5, 1200.0);
        assertTrue(catalog.getAllItems().contains("Laptop"));
    }

    @Test
    void testRemoveItem() {
        catalog.addItem("Phone", "Electronics", "Apple", 3, 999.0);
        catalog.removeItem(1);
        assertFalse(catalog.getAllItems().contains("Phone"));
    }

    @Test
    void testUpdateItem() {
        catalog.addItem("Tablet", "Electronics", "Samsung", 2, 500.0);
        catalog.updateItemName(1, "Smart Tablet");
        assertTrue(catalog.getAllItems().contains("Smart Tablet"));
    }

    @Test
    void testTotalValue() {
        catalog.addItem("TV", "Electronics", "LG", 2, 1000.0);
        catalog.addItem("Microwave", "Appliances", "Samsung", 1, 300.0);
        assertEquals(2300.0, catalog.calculateTotalValue(), 0.01);
    }
}
