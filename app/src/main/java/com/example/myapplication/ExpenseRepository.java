package com.example.myapplication;

import android.util.Log;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseRepository {
    private static final String TAG = "ExpenseRepository";
    private List<Map<String, Object>> expenseList;

    public ExpenseRepository() {
        expenseList = new ArrayList<>();
        Log.d(TAG, "ExpenseRepository created");
    }

    public void addExpense(String category, double amount, String note) {
        Map<String, Object> expense = new HashMap<>();
        expense.put("category", category);
        expense.put("amount", amount);
        expense.put("note", note);
        expenseList.add(expense);
        Log.d(TAG, "Expense added: " + category + ", " + amount);
    }

    public Map<String, Object> getLatestExpense() {
        if (expenseList.isEmpty()) {
            return null;
        }
        return expenseList.get(expenseList.size() - 1);
    }

    public double getTotalAmount() {
        double total = 0.0;
        for (Map<String, Object> expense : expenseList) {
            total += (double) expense.get("amount");
        }
        return total;
    }

    public int getExpenseCount() {
        return expenseList.size();
    }
}
