package com.expense_tracker.service;



import java.util.ArrayList;
import java.util.List;

import com.expense_tracker.model.Expense;
import com.expense_tracker.util.FileUtil;

public class ExpenseService {

    private ArrayList<Expense> expenses;

    private FileUtil fileUtil;

    public ExpenseService() {

        fileUtil = new FileUtil();

        expenses = new ArrayList<>();

        loadExpenses();
    }

    // Add Expense
    public void addExpense(Expense expense) {

        expenses.add(expense);

        saveExpenses();
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return expenses;
    }

    // Filter by category
    public List<Expense> getExpensesByCategory(String category) {

        List<Expense> filteredExpenses = new ArrayList<>();

        for(Expense expense : expenses) {

            if(expense.getCategory().equalsIgnoreCase(category)) {
                filteredExpenses.add(expense);
            }
        }

        return filteredExpenses;
    }

    // Calculate total expenses
    public double calculateTotalExpenses() {

        double total = 0;

        for(Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    // Load expenses
    public void loadExpenses() {

        expenses = new ArrayList<>(fileUtil.readFromFile());
    }

    // Save expenses
    public void saveExpenses() {

        fileUtil.writeToFile(expenses);
    }
}