# WebSocket 实时聊天应用（Spring Boot + Android）

本项目是一个基于 **Spring Boot + WebSocket** 的实时聊天系统，后端使用 **STOMP 协议**进行消息订阅与广播，前端提供 Web 聊天页面，并通过 **Android WebView** 封装为安卓应用，实现多人在线实时文本聊天。

---

## 项目结构
code
├──spring-boot-websocket-chat-demo-master # 后端
├──ChatApplication # 前端

---

## 运行环境要求

### 后端
- JDK 8 或以上  
- Maven 3.x  

### 前端
- Android Studio  
- Android 模拟器或真实安卓设备  

---

## 后端运行方式

⚠️ **必须先启动。**

### 1. 进入后端项目目录

```bash
cd backend

### 2. 使用 Maven 构建项目并运行
``bash
cd spring-boot-websocket-chat-demo
mvn package
java -jar target/websocket-demo-0.0.1-SNAPSHOT.jar
```

同时，可以不进行打包，直接以如下方式运行该应用程序 ——

```bash
mvn spring-boot:run
```

## 前端运行方式
⚠️ **请先启动后端，并保持后端运行状态，再启动 Android 客户端。**

### 1. 构建项目

### 2.启动安卓模拟器或连接真实设备

### 3.点击 Android Studio 中的 Run 按钮

