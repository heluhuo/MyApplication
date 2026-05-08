package com.example.myapplication;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * 第五周 第2课：自定义 BroadcastReceiver
 * 用于接收来自 App 内部的账目更新广播。
 */
public class ExpenseUpdateReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // 1. 判断是否是我们感兴趣的 Action
        if (BroadcastConstants.ACTION_EXPENSE_UPDATED.equals(intent.getAction())) {
            // 2. 模拟响应：显示 Toast 提示，或者刷新 UI
            Toast.makeText(context, "已收到账目更新广播！通知所有页面刷新数据...", Toast.LENGTH_SHORT).show();
        }
    }
}
