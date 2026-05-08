package com.example.myapplication;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.Map;

public class ExpenseViewModel extends ViewModel {
    private static final String TAG = "ExpenseViewModel";
    private ExpenseRepository repository;
    private MutableLiveData<Map<String, Object>> latestExpense;
    private MutableLiveData<Double> totalAmount;

    public ExpenseViewModel() {
        Log.d(TAG, "ExpenseViewModel created");
        repository = new ExpenseRepository();
        latestExpense = new MutableLiveData<>();
        totalAmount = new MutableLiveData<>(0.0);
    }

    public LiveData<Map<String, Object>> getLatestExpense() {
        return latestExpense;
    }

    public LiveData<Double> getTotalAmount() {
        return totalAmount;
    }

    public String addExpense(String category, String amountStr, String note) {
        Log.d(TAG, "Adding expense: " + category + ", " + amountStr + ", " + note);

        if (category == null || category.trim().isEmpty()) {
            return "类别不能为空";
        }

        if (amountStr == null || amountStr.trim().isEmpty()) {
            return "金额不能为空";
        }

        try {
            double amount = Double.parseDouble(amountStr.trim());
            if (amount <= 0) {
                return "金额必须大于0";
            }

            repository.addExpense(category.trim(), amount, note != null ? note.trim() : "");

            latestExpense.setValue(repository.getLatestExpense());
            totalAmount.setValue(repository.getTotalAmount());

            Log.d(TAG, "Expense added successfully");
            return null;

        } catch (NumberFormatException e) {
            Log.e(TAG, "Invalid amount format", e);
            return "金额必须是合法数字";
        }
    }
}
