package com.expense_tracker.model;



public class Expense {

    private String description;
    private double amount;
    private String category;

    // Parameterized Constructor
    public Expense(String description, double amount, String category) {

        if(description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }

        if(category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }

        if(amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    // Convert object to CSV format
    public String toCSV() {
        return description + "," + amount + "," + category;
    }

    // Convert CSV line to Expense object
    public static Expense parseExpense(String line) {

        String[] data = line.split(",");

        if(data.length != 3) {
            throw new IllegalArgumentException("Invalid CSV format");
        }

        String description = data[0];
        double amount = Double.parseDouble(data[1]);
        String category = data[2];

        return new Expense(description, amount, category);
    }

    @Override
    public String toString() {
        return description + " - " + amount + " (" + category + ")";
    }
}