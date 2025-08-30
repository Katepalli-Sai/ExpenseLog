package com.expensetracker;

public class Expense {
    private String date;
    private String category;
    private double amount;
    private String description; // Added description field

    // Constructor with description
    public Expense(String date, String category, double amount, String description) {
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.description = description;
    }

    // Constructor without description (for backward compatibility)
    public Expense(String date, String category, double amount) {
        this(date, category, amount, ""); // Default empty description
    }

    // Getters and Setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        if (description != null && !description.trim().isEmpty()) {
            return date + " | " + category + " | $" + String.format("%.2f", amount) + " | " + description;
        } else {
            return date + " | " + category + " | $" + String.format("%.2f", amount);
        }
    }
}