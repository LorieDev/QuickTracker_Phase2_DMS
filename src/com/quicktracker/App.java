package com.quicktracker;

/*
Name: Lorvezline Donassaint
Course: CEN3024C-13959
Date: 10-20-2025

Class: App
Main entry point for the QuickTracker application.
Launches the GUI version of the system.
*/

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(QuickTrackerGUI::new);
    }
}
