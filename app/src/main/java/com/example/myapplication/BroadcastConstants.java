package com.example.myapplication;

/**
 * 第五周 第2课：广播常量类
 * 统一管理自定义广播的 Action 字符串，方便在不同 Activity 和 Receiver 间共用。
 */
public class BroadcastConstants {
    // 自定义广播的动作：账目更新
    public static final String ACTION_EXPENSE_UPDATED = "com.example.myapplication.ACTION_EXPENSE_UPDATED";
}
