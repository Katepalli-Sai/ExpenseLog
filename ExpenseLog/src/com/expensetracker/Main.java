package com.expensetracker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("🎉 Welcome to Expense Tracker!");
        System.out.println("💡 Tip: Enter dates in YYYY-MM-DD format (e.g., 2024-01-15)");

        while (true) {
            System.out.println("\n📒 Expense Tracker Menu");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Search by Category");
            System.out.println("6. Search by Date");
            System.out.println("7. Export to CSV");
            System.out.println("8. Export Summary to CSV");
           
            System.out.print("Choose option (1-8): ");
            
            try {
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1: // Add Expense
                        System.out.print("Enter date (YYYY-MM-DD): ");
                        String date = sc.nextLine();
                        System.out.print("Enter category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter amount: $");
                        double amount = sc.nextDouble();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter description (optional, press Enter to skip): ");
                        String description = sc.nextLine();

                        Expense e = new Expense(date, category, amount, description);
                        manager.addExpense(e);
                        System.out.println("✅ Expense added successfully!");
                        break;

                    case 2: // View Expenses
                        System.out.println("\n📋 Your Expenses:");
                        manager.viewExpenses();
                        break;

                    case 3: // Update Expense
                        System.out.println("\n📋 Current Expenses:");
                        manager.viewExpenses();
                        System.out.print("Enter expense number to update: ");
                        int updateIndex = sc.nextInt() - 1;
                        sc.nextLine();

                        System.out.print("Enter new date (YYYY-MM-DD): ");
                        String newDate = sc.nextLine();
                        System.out.print("Enter new category: ");
                        String newCategory = sc.nextLine();
                        System.out.print("Enter new amount: $");
                        double newAmount = sc.nextDouble();
                        sc.nextLine(); // consume newline
                        System.out.print("Enter new description (optional): ");
                        String newDescription = sc.nextLine();

                        Expense updated = new Expense(newDate, newCategory, newAmount, newDescription);
                        manager.updateExpense(updateIndex, updated);
                        break;

                    case 4: // Delete Expense
                        System.out.println("\n📋 Current Expenses:");
                        manager.viewExpenses();
                        System.out.print("Enter expense number to delete: ");
                        int deleteIndex = sc.nextInt() - 1;
                        sc.nextLine(); // consume newline
                        manager.deleteExpense(deleteIndex);
                        break;

                    case 5: // Search by Category
                        System.out.print("Enter category to search: ");
                        String searchCategory = sc.nextLine();
                        System.out.println("\n🔍 Search Results:");
                        manager.searchByCategory(searchCategory);
                        break;

                    case 6: // Search by Date
                        System.out.print("Enter date to search (YYYY-MM-DD): ");
                        String searchDate = sc.nextLine();
                        System.out.println("\n🔍 Search Results:");
                        manager.searchByDate(searchDate);
                        break;

                    case 7: // Download CSV
                        manager.downloadCSV();
                        break;

                    case 8: // Exit
                        System.out.println("👋 Thank you for using Expense Tracker!");
                        sc.close();
                        return;

                    default:
                        System.out.println("❌ Invalid choice. Please enter a number between 1 and 8.");
                }
                
            } catch (Exception ex) {
                System.out.println("❌ Invalid input. Please try again.");
                sc.nextLine(); // Clear invalid input
            }
        }
    }
}