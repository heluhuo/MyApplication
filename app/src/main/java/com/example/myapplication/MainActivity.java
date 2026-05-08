

package com.example.myapplication;

import android.annotation.SuppressLint;
import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    private RecyclerView expenseRecyclerView;
    private TextView lifecycleText;
    private EditText categoryEditText;
    private EditText amountEditText;
    private EditText noteEditText;
    private Button addButton;
    private ExpenseAdapter adapter;
    private List<Expense> expenseList;

    // 第五周新增变量
    private Button btnSendNotification, btnSendBroadcast, btnStartService, btnStopService, btnQueryProvider;
    private TextView tvServiceStatus;
    private NotificationHelper notificationHelper;
    private ExpenseUpdateReceiver expenseUpdateReceiver;
    
    // 新闻请求相关变量
    private Button btnRequestNews;
    private TextView tvNewsStatus;
    
    // 新闻列表相关变量
    private RecyclerView newsRecyclerView;
    private NewsAdapter newsAdapter;
    private List<News> newsList;
    
    // 第二节课新增：ExecutorService 用于管理后台线程任务
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate");

        initViews();
        setupRecyclerView();
        setupAddButton();
        
        // 第五周功能初始化
        setupWeek5Features();
        
        // 第二节课：初始化ExecutorService，使用单线程线程池
        executorService = Executors.newSingleThreadExecutor();
        
        // 初始化新闻列表
        setupNewsRecyclerView();
        
        // 设置新闻请求功能
        setupNewsRequestFeature();
        
        updateLifecycleStatus("onCreate");
    }

    private void initViews() {
        expenseRecyclerView = findViewById(R.id.expenseRecyclerView);
        lifecycleText = findViewById(R.id.lifecycleText);
        categoryEditText = findViewById(R.id.categoryEditText);
        amountEditText = findViewById(R.id.amountEditText);
        noteEditText = findViewById(R.id.noteEditText);
        addButton = findViewById(R.id.addButton);

        // 第五周：初始化新增按钮和文本框
        btnSendNotification = findViewById(R.id.btnSendNotification);
        btnSendBroadcast = findViewById(R.id.btnSendBroadcast);
        btnStartService = findViewById(R.id.btnStartService);
        btnStopService = findViewById(R.id.btnStopService);
        btnQueryProvider = findViewById(R.id.btnQueryProvider);
        tvServiceStatus = findViewById(R.id.tvServiceStatus);
        
        // 初始化新闻请求相关组件
        btnRequestNews = findViewById(R.id.btnRequestNews);
        tvNewsStatus = findViewById(R.id.tvNewsStatus);
        
        // 初始化新闻列表相关组件
        newsRecyclerView = findViewById(R.id.newsRecyclerView);
    }

    private void setupRecyclerView() {
        expenseList = generateFakeData();
        adapter = new ExpenseAdapter(expenseList);
        expenseRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        expenseRecyclerView.setAdapter(adapter);
    }

    private void setupAddButton() {
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addExpense();
            }
        });
    }
    
    /**
     * 初始化新闻列表RecyclerView
     */
    private void setupNewsRecyclerView() {
        newsList = new ArrayList<>();
        newsAdapter = new NewsAdapter(newsList);
        newsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        newsRecyclerView.setAdapter(newsAdapter);
    }

    /**
     * 第五周：配置新增课程功能的点击事件和逻辑
     */
    private void setupWeek5Features() {
        // 1. 初始化通知辅助类
        notificationHelper = new NotificationHelper(this);
        btnSendNotification.setOnClickListener(v -> {
            // Android 13+ 需要动态申请通知权限
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
                    return;
                }
            }
            notificationHelper.sendReminderNotification();
        });

        // 2. 初始化广播接收器（准备动态注册）
        expenseUpdateReceiver = new ExpenseUpdateReceiver();
        btnSendBroadcast.setOnClickListener(v -> {
            Intent intent = new Intent(BroadcastConstants.ACTION_EXPENSE_UPDATED);
            // 发送自定义广播（使用显式广播方式，避免隐式广播的安全限制）
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        });

        // 3. 服务启动与停止
        btnStartService.setOnClickListener(v -> {
            Intent serviceIntent = new Intent(this, ExpenseMonitorService.class);
            startService(serviceIntent);
            tvServiceStatus.setText("后台任务状态：正在运行");
            Toast.makeText(this, "服务已启动", Toast.LENGTH_SHORT).show();
        });
        btnStopService.setOnClickListener(v -> {
            Intent serviceIntent = new Intent(this, ExpenseMonitorService.class);
            stopService(serviceIntent);
            tvServiceStatus.setText("后台任务状态：已停止");
            Toast.makeText(this, "服务已停止", Toast.LENGTH_SHORT).show();
        });

        // 4. ContentProvider 调用示例
        btnQueryProvider.setOnClickListener(v -> {
            queryExpensesFromProvider();
        });
    }

    /**
     * 第五周 第4课：演示如何通过 ContentResolver 访问 Provider
     */
    private void queryExpensesFromProvider() {
        Cursor cursor = getContentResolver().query(
                ExpenseContract.CONTENT_URI,
                null, null, null, null
        );

        if (cursor != null) {
            StringBuilder builder = new StringBuilder("Provider 数据：\n");
            while (cursor.moveToNext()) {
                String category = cursor.getString(cursor.getColumnIndexOrThrow(ExpenseContract.Columns.CATEGORY));
                double amount = cursor.getDouble(cursor.getColumnIndexOrThrow(ExpenseContract.Columns.AMOUNT));
                builder.append(category).append(": " ).append(amount).append("\n");
            }
            cursor.close();
            Toast.makeText(this, builder.toString(), Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "未能通过 Provider 获取数据", Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * 设置新闻请求功能
     */
    private void setupNewsRequestFeature() {
        btnRequestNews.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 主线程逻辑：处理按钮点击事件
                Log.d(TAG, "点击事件开始，当前在主线程: " + Thread.currentThread().getName());
                
                // 更新UI显示准备请求状态
                tvNewsStatus.setText("已提交后台任务，正在请求中...");
                
                // 主线程：将后台任务提交给ExecutorService
                Log.d(TAG, "主线程已提交后台任务");
                executorService.submit(new Runnable() {
                    @Override
                    public void run() {
                        // 后台线程逻辑：执行网络请求
                        Log.d(TAG, "ExecutorService 正在后台线程中执行任务: " + Thread.currentThread().getName());
                        
                        // 由于NewsAPI需要有效的API密钥，我们使用模拟数据来避免API调用失败
                        // 注意：实际使用时需要注册并获取自己的API密钥
                        String apiKey = "YOUR_API_KEY";
                        String newsUrl = "https://newsapi.org/v2/top-headlines?country=us&apiKey=" + apiKey;
                        
                        try {
                            Log.d(TAG, "后台线程开始请求新闻接口");
                            
                            // 创建URL对象
                            URL url = new URL(newsUrl);
                            
                            // 打开HTTP连接
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            connection.setRequestMethod("GET");
                            connection.setConnectTimeout(10000); // 10秒超时
                            connection.setReadTimeout(10000);
                            
                            // 获取响应码
                            int responseCode = connection.getResponseCode();
                            Log.d(TAG, "收到响应码: " + responseCode);
                            
                            if (responseCode == HttpURLConnection.HTTP_OK) {
                                // 读取响应数据
                                InputStream inputStream = connection.getInputStream();
                                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                                StringBuilder response = new StringBuilder();
                                String line;
                                
                                while ((line = reader.readLine()) != null) {
                                    response.append(line);
                                }
                                
                                reader.close();
                                inputStream.close();
                                
                                // 获取到原始返回结果
                                String responseData = response.toString();
                                Log.d(TAG, "获取到原始返回结果: " + responseData);
                                
                                // 解析新闻数据
                                List<News> parsedNewsList = parseNewsData(responseData);
                                
                                // 切回主线程更新UI
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        // UI更新逻辑：在主线程中更新TextView和新闻列表
                                        Log.d(TAG, "已切回主线程更新界面: " + Thread.currentThread().getName());
                                        tvNewsStatus.setText("请求完成，共获取到 " + parsedNewsList.size() + " 条新闻");
                                        
                                        // 更新新闻列表
                                        newsAdapter.updateNewsList(parsedNewsList);
                                    }
                                });
                            } else {
                                // 请求失败，但仍返回模拟数据
                                Log.w(TAG, "API请求失败，使用模拟数据");
                                List<News> mockNewsList = parseNewsData("");
                                
                                // 切回主线程更新UI
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        tvNewsStatus.setText("API请求失败，使用模拟数据，共获取到 " + mockNewsList.size() + " 条新闻");
                                        newsAdapter.updateNewsList(mockNewsList);
                                    }
                                });
                            }
                            
                            // 关闭连接
                            connection.disconnect();
                            
                        } catch (Exception e) {
                            // 发生异常，使用模拟数据
                            Log.e(TAG, "网络请求异常: " + e.getMessage() + "，使用模拟数据");
                            List<News> mockNewsList = parseNewsData("");
                            
                            // 切回主线程更新UI
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    tvNewsStatus.setText("网络请求异常，使用模拟数据，共获取到 " + mockNewsList.size() + " 条新闻");
                                    newsAdapter.updateNewsList(mockNewsList);
                                }
                            });
                        }
                    }
                });
            }
        });
    }
    
    /**
     * 解析新闻数据
     */
    private List<News> parseNewsData(String responseData) {
        List<News> newsList = new ArrayList<>();
        
        try {
            // 这里使用简单的JSON解析，实际项目中可以使用Gson等库
            // 由于没有引入JSON解析库，这里我们模拟解析过程
            // 实际使用时，应该使用JSON库解析真实的API响应
            
            // 模拟解析结果，创建一些假新闻数据
            for (int i = 1; i <= 5; i++) {
                News news = new News(
                    "新闻标题 " + i,
                    "这是新闻描述 " + i + "，包含了新闻的详细内容和相关信息。",
                    new Date(),
                    "https://example.com/news/" + i
                );
                newsList.add(news);
            }
            
        } catch (Exception e) {
            Log.e(TAG, "解析新闻数据异常: " + e.getMessage());
        }
        
        return newsList;
    }

    private void addExpense() {
        String category = categoryEditText.getText().toString().trim();
        String amountStr = amountEditText.getText().toString().trim();
        String note = noteEditText.getText().toString().trim();

        if (category.isEmpty()) {
            Toast.makeText(this, "类别不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        if (amountStr.isEmpty()) {
            Toast.makeText(this, "金额不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            if (amount <= 0) {
                Toast.makeText(this, "金额必须大于0", Toast.LENGTH_SHORT).show();
                return;
            }

            Expense expense = new Expense(R.drawable.ic_launcher_foreground, category, amount, new Date(), false);
            adapter.addExpense(expense);

            categoryEditText.setText("");
            amountEditText.setText("");
            noteEditText.setText("");

            Toast.makeText(this, "添加成功", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "金额必须是合法数字", Toast.LENGTH_SHORT).show();
        }
    }

    private List<Expense> generateFakeData() {
        List<Expense> list = new ArrayList<>();
        list.add(new Expense(R.drawable.ic_launcher_foreground, "餐饮", 58.50, new Date(System.currentTimeMillis() - 86400000), false));
        list.add(new Expense(R.drawable.ic_launcher_foreground, "工资", 5000.00, new Date(System.currentTimeMillis() - 172800000), true));
        list.add(new Expense(R.drawable.ic_launcher_foreground, "交通", 25.00, new Date(System.currentTimeMillis() - 259200000), false));
        return list;
    }

    private void updateLifecycleStatus(String status) {
        lifecycleText.setText("Activity 生命周期: " + status);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
        updateLifecycleStatus("onStart");
    }

    @Override
    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
        updateLifecycleStatus("onResume");
        
        // 第五周 第2课：动态注册广播接收器
        // 修复 SecurityException / lint Error:
        // Android 13+ 强制要求 RECEIVER_EXPORTED/RECEIVER_NOT_EXPORTED 标志
        // 这里通过运行时版本判断做适配：
        // - Android 13+ 使用 RECEIVER_NOT_EXPORTED 确保广播仅在本应用内接收
        // - 更低版本不需要此标志，但通过该抑制注解避免 lint 报错
        IntentFilter filter = new IntentFilter(BroadcastConstants.ACTION_EXPENSE_UPDATED);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(expenseUpdateReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(expenseUpdateReceiver, filter);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
        updateLifecycleStatus("onPause");
        
        // 第五周 第2课：取消注册广播接收器，防止内存泄漏
        if (expenseUpdateReceiver != null) {
            unregisterReceiver(expenseUpdateReceiver);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
        updateLifecycleStatus("onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
        updateLifecycleStatus("onDestroy");
        
        // 第二节课：关闭ExecutorService，释放资源
        // 为什么要这样做：
        // 1. 防止线程泄漏：如果不关闭ExecutorService，它会一直持有线程，导致内存泄漏
        // 2. 释放系统资源：关闭ExecutorService可以释放它占用的线程和其他资源
        // 3. 避免不必要的后台活动：当Activity销毁后，不应该再执行后台任务
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
            Log.d(TAG, "ExecutorService 已关闭");
        }
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart");
        updateLifecycleStatus("onRestart");
    }
}
