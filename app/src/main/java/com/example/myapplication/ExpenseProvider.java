package com.example.myapplication;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * 第五周 第4课：自定义 ContentProvider (教学简化版)
 * 提供一个标准的账目数据访问接口，不直接暴露底层 SQLite 数据库。
 */
public class ExpenseProvider extends ContentProvider {

    // 1. 模拟底层存储 (为了演示，暂时使用内存列表)
    private static List<ExpenseData> mockData = new ArrayList<>();

    static {
        mockData.add(new ExpenseData(1, "餐饮", 58.50));
        mockData.add(new ExpenseData(2, "工资", 5000.00));
        mockData.add(new ExpenseData(3, "交通", 25.00));
    }

    @Override
    public boolean onCreate() {
        // 2. 初始化 Provider 资源
        return true;
    }

    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder) {
        // 3. 实现查询逻辑：这里返回一个包含模拟数据的 MatrixCursor
        MatrixCursor cursor = new MatrixCursor(new String[]{
                ExpenseContract.Columns.ID,
                ExpenseContract.Columns.CATEGORY,
                ExpenseContract.Columns.AMOUNT
        });

        for (ExpenseData item : mockData) {
            cursor.addRow(new Object[]{item.id, item.category, item.amount});
        }
        return cursor;
    }

    @Nullable
    @Override
    public String getType(@NonNull Uri uri) {
        // 4. 返回数据的 MIME 类型
        return "vnd.android.cursor.dir/vnd.com.example.myapplication.expenses";
    }

    // 5. 以下 insert, delete, update 暂不实现，以简化教学流程
    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues values) {
        return null;
    }

    @Override
    public int delete(@NonNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(@NonNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) {
        return 0;
    }

    // 内部数据类
    private static class ExpenseData {
        int id;
        String category;
        double amount;

        ExpenseData(int id, String category, double amount) {
            this.id = id;
            this.category = category;
            this.amount = amount;
        }
    }
}
