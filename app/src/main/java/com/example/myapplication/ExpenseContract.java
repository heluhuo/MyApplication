package com.example.myapplication;

import android.net.Uri;

/**
 * 第五周 第4课：ContentProvider 契约类
 * 定义 URI 和数据表字段名，方便外部通过 Provider 访问数据。
 */
public class ExpenseContract {
    // 1. 定义授权者 (Authority)，通常是包名
    public static final String AUTHORITY = "com.example.myapplication.provider";
    
    // 2. 定义内容 URI (Content URI)
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/expenses");

    // 3. 定义数据列名 (Column Names)
    public static class Columns {
        public static final String ID = "_id";
        public static final String CATEGORY = "category";
        public static final String AMOUNT = "amount";
    }
}
