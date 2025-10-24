package com.quicktracker;

import javax.swing.*;
import java.awt.*;

/**
 * Class: QuickTrackerGUI
 * Purpose:
 *  - Provides the graphical interface for the QuickTracker system.
 *  - Connects user button actions (Add, Update, Remove, etc.)
 *    to the backend logic in ItemCatalog.
 *  - Displays results and messages directly in a text area.
 */
public class QuickTrackerGUI extends JFrame {

    // === Data manager ===
    private final ItemCatalog catalog = new ItemCatalog();

    // === GUI Components ===
    private final JTextArea displayArea = new JTextArea(15, 50);
    private final JTextField idField = new JTextField(5);
    private final JTextField nameField = new JTextField(10);
    private final JTextField categoryField = new JTextField(10);
    private final JTextField supplierField = new JTextField(10);
    private final JTextField quantityField = new JTextField(5);
    private final JTextField priceField = new JTextField(7);

    /**
     * Constructor: builds and displays the entire GUI window.
     */
    public QuickTrackerGUI() {
        super("QuickTracker - Inventory Management System");

        // === Basic window setup ===
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        setSize(900, 600);
        setLocationRelativeTo(null);

        // === Header ===
        JLabel header = new JLabel("📦 QuickTracker System", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(new Color(128, 0, 128)); // Purple title
        add(header, BorderLayout.NORTH);

        // === Display Area (center) ===
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // === Input Fields Panel ===
        JPanel inputPanel = new JPanel(new GridLayout(2, 6, 5, 5));
        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("Category:")); inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Supplier:")); inputPanel.add(supplierField);
        inputPanel.add(new JLabel("Qty:")); inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Price:")); inputPanel.add(priceField);

        // === Buttons Panel ===
        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        JButton loadBtn = new JButton("Load File");
        JButton addBtn = new JButton("Add");
        JButton displayBtn = new JButton("Display");
        JButton updateBtn = new JButton("Update");
        JButton removeBtn = new JButton("Remove");
        JButton totalBtn = new JButton("Total Value");
        JButton clearBtn = new JButton("Clear");
        JButton exitBtn = new JButton("Exit");

        // Add buttons to the panel
        buttonPanel.add(loadBtn); buttonPanel.add(addBtn);
        buttonPanel.add(displayBtn); buttonPanel.add(updateBtn);
        buttonPanel.add(removeBtn); buttonPanel.add(totalBtn);
        buttonPanel.add(clearBtn); buttonPanel.add(exitBtn);

        // Combine input + buttons into one bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        // === Button Actions ===
        loadBtn.addActionListener(e -> loadFile());
        addBtn.addActionListener(e -> addItem());
        displayBtn.addActionListener(e -> displayArea.setText(catalog.getAllItems()));
        updateBtn.addActionListener(e -> updateItem());
        removeBtn.addActionListener(e -> removeItem());
        totalBtn.addActionListener(e -> calculateValue());
        clearBtn.addActionListener(e -> displayArea.setText(""));
        exitBtn.addActionListener(e -> System.exit(0));

        // === Make the GUI visible ===
        setVisible(true);
    }

    // ===================== Helper Methods =====================

    /** Loads item data from a text file into the catalog. */
    private void loadFile() {
        String path = JOptionPane.showInputDialog(this, "Enter file path:", "items.txt");
        if (path != null && !path.isBlank()) {
            boolean loaded = catalog.loadFromFile(path);
            displayArea.setText(loaded
                    ? "✅ File loaded successfully!\n\n" + catalog.getAllItems()
                    : "⚠ Could not load file: " + path);
        }
    }

    /** Adds a new item using data from text fields. */
    private void addItem() {
        try {
            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            String supplier = supplierField.getText().trim();
            int quantity = Integer.parseInt(quantityField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());

            // Validate fields
            if (name.isEmpty() || category.isEmpty() || supplier.isEmpty()) {
                displayArea.setText("⚠ Please fill all text fields.");
                return;
            }

            // Call catalog backend method
            String message = catalog.addItem(name, category, supplier, quantity, price);
            displayArea.setText(message + "\n\n" + catalog.getAllItems());

            // Clear input fields
            nameField.setText("");
            categoryField.setText("");
            supplierField.setText("");
            quantityField.setText("");
            priceField.setText("");

        } catch (NumberFormatException ex) {
            displayArea.setText("⚠ Invalid quantity or price. Please enter numbers only.");
        }
    }

    /** Updates the name of an existing item by ID. */
    private void updateItem() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String newName = JOptionPane.showInputDialog(this, "Enter new name:");
            if (newName == null || newName.isBlank()) {
                displayArea.setText("⚠ Invalid name input.");
                return;
            }

            String message = catalog.updateItemName(id, newName);
            displayArea.setText(message + "\n\n" + catalog.getAllItems());

        } catch (NumberFormatException ex) {
            displayArea.setText("⚠ Invalid ID. Please enter a valid number.");
        }
    }

    /** Removes an item from the catalog by ID. */
    private void removeItem() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String message = catalog.removeItem(id);
            displayArea.setText(message + "\n\n" + catalog.getAllItems());
        } catch (NumberFormatException ex) {
            displayArea.setText("⚠ Invalid ID. Please enter a valid number.");
        }
    }

    /** Calculates and shows total inventory value. */
    private void calculateValue() {
        double total = catalog.calculateTotalValue();
        displayArea.setText("💰 Total Inventory Value: $" + String.format("%.2f", total));
    }
}
