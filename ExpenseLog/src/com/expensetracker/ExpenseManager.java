package com.expensetracker;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses;
    private final String fileName = "expenses.json";
    private Gson gson = new Gson();

    public ExpenseManager() {
        expenses = loadExpenses();
    }

    // ✅ CREATE
    public void addExpense(Expense e) {
        expenses.add(e);
        saveExpenses();
    }

    // ✅ READ
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
        } else {
            for (int i = 0; i < expenses.size(); i++) {
                System.out.println((i + 1) + ". " + expenses.get(i));
            }
        }
    }

    // ✅ UPDATE
    public void updateExpense(int index, Expense newExpense) {
        if (index >= 0 && index < expenses.size()) {
            expenses.set(index, newExpense);
            saveExpenses();
            System.out.println("✅ Expense updated.");
        } else {
            System.out.println("❌ Invalid index.");
        }
    }

    // ✅ DELETE
    public void deleteExpense(int index) {
        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
            saveExpenses();
            System.out.println("✅ Expense deleted.");
        } else {
            System.out.println("❌ Invalid index.");
        }
    }

    // ✅ SEARCH by Category
    public void searchByCategory(String category) {
        boolean found = false;
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) System.out.println("❌ No expenses found for category: " + category);
    }

    // ✅ SEARCH by Date
    public void searchByDate(String date) {
        boolean found = false;
        for (Expense e : expenses) {
            if (e.getDate().equals(date)) {
                System.out.println(e);
                found = true;
            }
        }
        if (!found) System.out.println("❌ No expenses found for date: " + date);
    }

    // ✅ EXPORT to CSV with automatic file location display
    public void exportToCSV(String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            // Write header
            writer.println("Date,Category,Amount,Description");
            
            // Write data rows
            for (Expense e : expenses) {
                String date = escapeCSV(e.getDate());
                String category = escapeCSV(e.getCategory());
                String amount = String.format("%.2f", e.getAmount());
                String description = escapeCSV(e.getDescription() != null ? e.getDescription() : "");
                
                writer.printf("%s,%s,%s,%s%n", date, category, amount, description);
            }
            
            // Get absolute path
            File file = new File(filePath);
            String absolutePath = file.getAbsolutePath();
            
            System.out.println("✅ Exported to CSV: " + filePath);
            System.out.println("📂 Full path: " + absolutePath);
            System.out.println("📄 File can be opened in Excel, Google Sheets, or any spreadsheet application!");
            System.out.println("💾 You can copy this file to USB, email it, or upload to cloud storage!");
            
        } catch (IOException e) {
            System.out.println("❌ Error exporting to CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ✅ DOWNLOAD - Saves CSV to Downloads folder
    public void downloadCSV() {
        String userHome = System.getProperty("user.home");
        String downloadsPath = userHome + File.separator + "Downloads" + File.separator;
        
        String timestamp = java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String fileName = downloadsPath + "expenses_" + timestamp + ".csv";
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Date,Category,Amount,Description");
            
            for (Expense e : expenses) {
                String date = escapeCSV(e.getDate());
                String category = escapeCSV(e.getCategory());
                String amount = String.format("%.2f", e.getAmount());
                String description = escapeCSV(e.getDescription() != null ? e.getDescription() : "");
                
                writer.printf("%s,%s,%s,%s%n", date, category, amount, description);
            }
            
            System.out.println("✅ Downloaded to: " + fileName);
            System.out.println("📁 Check your Downloads folder!");
            
        } catch (IOException e) {
            System.out.println("❌ Error downloading CSV: " + e.getMessage());
        }
    }

    // Helper method to properly escape CSV fields
    private String escapeCSV(String field) {
        if (field == null) return "";
        
        if (field.contains(",") || field.contains("\n") || field.contains("\"")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }

    // ✅ EXPORT summary statistics to CSV
    public void exportSummaryToCSV(String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("Category,Total Amount,Count,Average");
            
            Map<String, Double> categoryTotals = new HashMap<>();
            Map<String, Integer> categoryCounts = new HashMap<>();
            
            for (Expense e : expenses) {
                String cat = e.getCategory();
                categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + e.getAmount());
                categoryCounts.put(cat, categoryCounts.getOrDefault(cat, 0) + 1);
            }
            
            double grandTotal = 0.0;
            int totalCount = 0;
            
            for (String category : categoryTotals.keySet()) {
                double categoryTotal = categoryTotals.get(category);
                int categoryCount = categoryCounts.get(category);
                double average = categoryTotal / categoryCount;
                
                writer.printf("%s,%.2f,%d,%.2f%n", 
                    escapeCSV(category), 
                    categoryTotal, 
                    categoryCount,
                    average);
                
                grandTotal += categoryTotal;
                totalCount += categoryCount;
            }
            
            // Add summary row
            double overallAverage = totalCount > 0 ? grandTotal / totalCount : 0.0;
            writer.printf("%s,%.2f,%d,%.2f%n", "TOTAL", grandTotal, totalCount, overallAverage);
            
            File file = new File(filePath);
            System.out.println("✅ Summary exported to CSV: " + filePath);
            System.out.println("📂 Full path: " + file.getAbsolutePath());
            System.out.println("📊 Total expenses: $" + String.format("%.2f", grandTotal) + " across " + totalCount + " transactions");
            
        } catch (IOException e) {
            System.out.println("❌ Error exporting summary: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Save to JSON file
    private void saveExpenses() {
        try (Writer writer = new FileWriter(fileName)) {
            gson.toJson(expenses, writer);
        } catch (IOException e) {
            System.out.println("❌ Error saving expenses: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Load from JSON file
    private List<Expense> loadExpenses() {
        try (Reader reader = new FileReader(fileName)) {
            List<Expense> loadedExpenses = gson.fromJson(reader, new TypeToken<List<Expense>>(){}.getType());
            return loadedExpenses != null ? loadedExpenses : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}