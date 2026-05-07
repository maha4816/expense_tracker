package com.expense_tracker.main;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.expense_tracker.model.Expense;
import com.expense_tracker.service.ExpenseService;

public class ExpenseTrackerApp {

    private static ExpenseService expenseService = new ExpenseService();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        do {

            showMenu();

            try {

                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                handleUserChoice(choice);

            }
            catch(InputMismatchException e) {

                System.out.println("Please enter valid numeric input.");
                scanner.nextLine();
            }

        } while(choice != 5);

        scanner.close();
    }

    // Display menu
    public static void showMenu() {

        System.out.println("\n===== Expense Tracker Menu =====");

        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Expenses by Category");
        System.out.println("4. Calculate Total Expenses");
        System.out.println("5. Exit");
    }

    // Handle menu choices
    public static void handleUserChoice(int choice) {

        switch(choice) {

            case 1:

                addExpense();

                break;

            case 2:

                viewAllExpenses();

                break;

            case 3:

                viewExpensesByCategory();

                break;

            case 4:

                calculateTotalExpenses();

                break;

            case 5:

                System.out.println("Goodbye!");

                break;

            default:

                System.out.println("Invalid choice.");
        }
    }

    // Add expense
    public static void addExpense() {

        try {

            System.out.print("Enter description: ");
            String description = scanner.nextLine();

            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter category: ");
            String category = scanner.nextLine();

            Expense expense = new Expense(description, amount, category);

            expenseService.addExpense(expense);

            System.out.println("Expense added successfully.");

        }
        catch(InputMismatchException e) {

            System.out.println("Invalid amount entered.");
            scanner.nextLine();
        }
        catch(IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    // View all expenses
    public static void viewAllExpenses() {

        List<Expense> expenses = expenseService.getAllExpenses();

        if(expenses.isEmpty()) {

            System.out.println("No expenses found.");
        }
        else {

            System.out.println("\nAll Expenses:");

            for(Expense expense : expenses) {
                System.out.println(expense);
            }
        }
    }

    // View by category
    public static void viewExpensesByCategory() {

        System.out.print("Enter category: ");

        String category = scanner.nextLine();

        List<Expense> filteredExpenses =
                expenseService.getExpensesByCategory(category);

        if(filteredExpenses.isEmpty()) {

            System.out.println("No expenses found.");
        }
        else {

            System.out.println("\nExpenses in category '" + category + "':");

            for(Expense expense : filteredExpenses) {
                System.out.println(expense);
            }
        }
    }

    // Calculate total
    public static void calculateTotalExpenses() {

        double total = expenseService.calculateTotalExpenses();

        System.out.println("Total Expenses: " + total);
    }
}
