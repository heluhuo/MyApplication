package com.example.myapplication;

import java.util.Date;

public class Expense {
    private int iconResId;
    private String title;
    private double amount;
    private Date date;
    private boolean isIncome;

    public Expense(int iconResId, String title, double amount, Date date, boolean isIncome) {
        this.iconResId = iconResId;
        this.title = title;
        this.amount = amount;
        this.date = date;
        this.isIncome = isIncome;
    }

    public int getIconResId() {
        return iconResId;
    }

    public void setIconResId(int iconResId) {
        this.iconResId = iconResId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public boolean isIncome() {
        return isIncome;
    }

    public void setIncome(boolean income) {
        isIncome = income;
    }
}
