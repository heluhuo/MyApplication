package com.example.myapplication;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

/**
 * 第五周 第3课：Service 基础
 * 模拟一个后台监控服务，用于定期检查账目或整理数据。
 */
public class ExpenseMonitorService extends Service {
    private static final String TAG = "ExpenseMonitorService";
    
    // 用于执行周期性任务的 Handler
    private Handler handler = new Handler();
    private Runnable monitorRunnable = new Runnable() {
        @Override
        public void run() {
            // 模拟后台任务逻辑：例如检查异常支出或提醒记账
            Log.d(TAG, "后台任务正在运行：正在模拟检查当日账目数据...");
            
            // 每隔 10 秒执行一次
            handler.postDelayed(this, 10000);
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "onCreate: 后台服务已创建");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand: 后台服务已启动，开始执行任务");
        
        // 1. 启动周期性任务
        handler.post(monitorRunnable);
        
        // 2. 如果系统内存不足杀死了服务，内存足够后自动尝试重启服务
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: 后台服务已停止，清理任务资源");
        
        // 3. 停止所有正在运行的任务
        handler.removeCallbacks(monitorRunnable);
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        // 本课为基础入门，不涉及 Activity 绑定 Service 的复杂逻辑，故返回 null
        return null;
    }
}
