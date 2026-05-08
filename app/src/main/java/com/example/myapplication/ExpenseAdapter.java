package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<Expense> expenseList;
    private SimpleDateFormat dateFormat;

    public ExpenseAdapter(List<Expense> expenseList) {
        this.expenseList = expenseList;
        dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    }

    public void addExpense(Expense expense) {
        expenseList.add(0, expense);
        notifyItemInserted(0);
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = expenseList.get(position);
        
        holder.iconImageView.setImageResource(expense.getIconResId());
        holder.titleTextView.setText(expense.getTitle());
        
        if (expense.isIncome()) {
            holder.amountTextView.setText(String.format("+¥ %.2f", expense.getAmount()));
            holder.amountTextView.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.success));
        } else {
            holder.amountTextView.setText(String.format("-¥ %.2f", expense.getAmount()));
            holder.amountTextView.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.accent));
        }
        
        holder.dateTextView.setText(dateFormat.format(expense.getDate()));
        holder.typeTextView.setText(expense.isIncome() ? "收入" : "支出");
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        ImageView iconImageView;
        TextView titleTextView;
        TextView amountTextView;
        TextView dateTextView;
        TextView typeTextView;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            iconImageView = itemView.findViewById(R.id.iconImageView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            amountTextView = itemView.findViewById(R.id.amountTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            typeTextView = itemView.findViewById(R.id.typeTextView);
        }
    }
}
