package com.example.myapplication;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;

/**
 * 第五周 第1课：Notification 辅助类
 * 封装了通知渠道的创建和通知的发送逻辑
 */
public class NotificationHelper {

    private static final String CHANNEL_ID = "expense_reminder_channel";
    private static final String CHANNEL_NAME = "记账提醒";
    private static final String CHANNEL_DESC = "用于提醒用户每天记账的通知";
    private static final int NOTIFICATION_ID = 1001;

    private Context context;

    public NotificationHelper(Context context) {
        this.context = context;
        createNotificationChannel();
    }

    /**
     * 创建通知渠道 (Android 8.0+ 必须)
     */
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            channel.setDescription(CHANNEL_DESC);
            
            NotificationManager manager = context.getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    /**
     * 发送记账提醒通知
     */
    public void sendReminderNotification() {
        // 1. 创建点击通知后的跳转 Intent
        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        
        // 2. 封装成 PendingIntent (延迟意图)
        // 注意：Android 12+ 要求必须指定 PendingIntent.FLAG_IMMUTABLE 或 PendingIntent.FLAG_MUTABLE
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            flags |= PendingIntent.FLAG_IMMUTABLE;
        }
        
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, flags);

        // 3. 构建通知内容
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_foreground) // 使用自带图标
                .setContentTitle("记账提醒")
                .setContentText("今天还没有记录支出，点击立即记账")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent) // 设置点击行为
                .setAutoCancel(true); // 点击后自动消失

        // 4. 发送通知
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) {
            manager.notify(NOTIFICATION_ID, builder.build());
        }
    }
}
