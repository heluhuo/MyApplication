# MyApplication

一个基于 Android Studio 的综合示例应用，展示了 Android 开发中的多种核心技术和组件。

## 功能特性

### 1. 费用管理
- 添加、管理个人费用记录
- 费用列表展示（使用 RecyclerView）
- 费用分类、金额、备注管理

### 2. 新闻请求
- 网络请求新闻数据
- 使用 ExecutorService 进行后台线程管理
- 模拟数据备用方案（当API请求失败时）
- 新闻列表展示

### 3. 通知功能
- 发送本地通知
- 使用 NotificationHelper 管理通知

### 4. 广播机制
- 发送和接收广播
- 广播常量定义

### 5. 服务管理
- 启动和停止服务
- 服务状态监控

### 6. ContentProvider
- 查询费用数据
- 数据共享机制

## 技术栈

- **语言**: Java
- **框架**: Android SDK
- **构建工具**: Gradle
- **UI组件**: RecyclerView, Material Design
- **网络**: HttpURLConnection
- **线程**: ExecutorService

## 项目结构

```
app/src/main/java/com/example/myapplication/
├── BroadcastConstants.java      # 广播常量定义
├── Expense.java                 # 费用数据类
├── ExpenseAdapter.java          # 费用列表适配器
├── ExpenseContract.java         # 数据库契约类
├── ExpenseMonitorService.java   # 费用监控服务
├── ExpenseProvider.java         # ContentProvider实现
├── ExpenseRepository.java       # 数据仓库
├── ExpenseUpdateReceiver.java   # 广播接收器
├── ExpenseViewModel.java        # ViewModel
├── MainActivity.java            # 主活动
├── News.java                    # 新闻数据类
├── NewsAdapter.java             # 新闻列表适配器
└── NotificationHelper.java      # 通知辅助类
```

## 快速开始

### 环境要求
- Android Studio Hedgehog | 2023.1.1 或更高版本
- JDK 11 或更高版本
- Android SDK 34

### 构建运行

1. 克隆项目到本地
2. 使用 Android Studio 打开项目
3. 等待 Gradle 同步完成
4. 连接 Android 设备或启动模拟器
5. 点击运行按钮

### 注意事项

新闻API使用说明：
- 当前使用模拟数据作为备用方案
- 如需使用真实的 NewsAPI，请在 `MainActivity.java` 中替换 API 密钥：
```java
String apiKey = "YOUR_API_KEY"; // 替换为有效的API密钥
```

## 使用说明

1. **添加费用**: 在文本框中输入分类、金额和备注，点击添加按钮
2. **请求新闻**: 点击"请求新闻"按钮获取新闻列表
3. **发送通知**: 点击"发送通知"按钮
4. **发送广播**: 点击"发送广播"按钮
5. **启动服务**: 点击"启动服务"按钮
6. **查询Provider**: 点击"查询Provider"按钮

## License

MIT License
