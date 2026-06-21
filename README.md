# 拾光集市 · 校园二手交易 App

<p align="center">
  <img src="https://img.shields.io/badge/Android-Java-3FA66B?style=flat-square" alt="Android Java" />
  <img src="https://img.shields.io/badge/Database-SQLite-4C8EDA?style=flat-square" alt="SQLite" />
  <img src="https://img.shields.io/badge/Cloud-Bmob-5CB85C?style=flat-square" alt="Bmob" />
  <img src="https://img.shields.io/badge/Gradle-4.5-2E7D32?style=flat-square" alt="Gradle 4.5" />
</p>

## 项目简介

**拾光集市** 是一款面向校园场景的 Android 二手交易 App，主要用于帮助学生发布、浏览、搜索和管理闲置物品。系统围绕“校园闲置交易”这一核心需求，提供用户登录、商品展示、商品发布、购物车、聊天、个人中心等功能，适合作为 Android 课程设计、移动应用开发实践或校园交易平台原型项目。

项目采用 **Java + XML + SQLite** 完成本地端功能开发，并结合 **Bmob 后端云** 实现聊天消息的上传、查询与同步。整体界面采用清新的绿色风格，贴合校园、环保、二手循环利用的应用定位。

## 功能特性

- **用户登录与注册**：支持账号登录，进入系统后展示个性化首页。
- **首页商品浏览**：展示校园二手商品，支持分类入口、搜索入口和推荐/最新商品切换。
- **商品发布**：支持填写商品标题、类别、价格、联系方式和商品描述。
- **购物车管理**：展示已加入购物车的商品，可查看商品价格、卖家联系方式等信息。
- **聊天消息**：支持用户之间进行商品咨询和沟通，消息通过云端服务进行同步。
- **个人中心**：提供个人信息、我的发布、我的收藏、修改密码、关于系统和退出登录等入口。
- **本地数据存储**：使用 SQLite 保存用户、商品、评论、购物车、订单等核心数据。
- **云端数据交互**：使用 Bmob 后端云完成聊天消息的上传、查询和同步。

## 界面预览

| 登录界面 | 首页 | 购物车 |
| :---: | :---: | :---: |
| <img src="images/1.jpg" width="220"/> | <img src="images/2.jpg" width="220"/> | <img src="images/3.jpg" width="220"/> |

| 发布商品 | 聊天 | 个人中心 |
| :---: | :---: | :---: |
| <img src="images/4.jpg" width="220"/> | <img src="images/6.jpg" width="220"/> | <img src="images/5.jpg" width="220"/> |

## 技术栈

| 模块 | 技术 |
| :--- | :--- |
| 客户端开发 | Android 原生开发 |
| 开发语言 | Java |
| 页面布局 | XML |
| 本地数据库 | SQLite |
| 云端服务 | Bmob 后端云 |
| 构建工具 | Gradle |
| 调试工具 | Logcat |
| 运行环境 | Android 真机 |

## 开发与运行环境

| 项目 | 配置内容 | 说明 |
| :--- | :--- | :--- |
| 操作系统 | Windows 10 | 安装开发工具并运行 Android Studio |
| 开发工具 | Android Studio 3.3 | Android 项目开发与调试 |
| 开发语言 | Java | 编写 Activity、Fragment、Adapter 和数据库操作逻辑 |
| 页面布局语言 | XML | 编写 Android 页面布局文件 |
| JDK 环境 | JDK 1.8 | 支持 Java 程序编译与运行 |
| Android SDK | Android SDK Platform 28 | 提供 Android 系统 API 支持 |
| 构建工具 | Gradle 4.5 | 项目构建、编译和依赖管理 |
| 本地数据库 | SQLite | 保存用户、商品、评论、购物车、订单等数据 |
| 云端服务 | Bmob 后端云 | 聊天消息上传、查询与同步 |
| 调试工具 | Logcat | 查看系统运行日志和定位异常 |
| 运行设备 | Android 真机 | 系统运行测试与功能验证 |

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/你的用户名/你的仓库名.git
```

### 2. 使用 Android Studio 打开项目

推荐使用 **Android Studio 3.3** 打开项目，等待 Gradle 自动同步完成。

### 3. 检查开发环境

确认本地环境满足以下要求：

- JDK 1.8
- Android SDK Platform 28
- Gradle 4.5
- Android 真机或模拟器

### 4. 运行项目

连接 Android 真机，点击 Android Studio 中的 **Run** 按钮即可安装并运行项目。

## 项目结构示例

```text
app/
├── src/main/
│   ├── java/                  # Java 业务代码
│   │   ├── activity/           # 页面 Activity
│   │   ├── fragment/           # 底部导航 Fragment
│   │   ├── adapter/            # 列表适配器
│   │   ├── bean/               # 实体类
│   │   ├── db/                 # SQLite 数据库相关逻辑
│   │   └── utils/              # 工具类
│   ├── res/
│   │   ├── layout/             # XML 页面布局
│   │   ├── drawable/           # 图片与图标资源
│   │   ├── mipmap/             # App 图标资源
│   │   └── values/             # 颜色、字符串、样式等配置
│   └── AndroidManifest.xml     # Android 应用配置文件
└── build.gradle                # 模块级 Gradle 配置
```

> 具体目录名称可能会根据实际代码略有差异，可根据项目结构进行调整。

## 核心模块说明

### 用户模块

负责用户登录、注册、个人信息展示、修改密码和退出登录等功能，是系统使用流程的入口。

### 商品模块

负责商品发布、商品浏览、商品分类、商品搜索和商品详情展示等功能，是校园二手交易业务的核心模块。

### 购物车模块

负责保存用户感兴趣的商品，展示商品价格、联系方式和商品基本信息，为后续购买流程提供支持。

### 聊天模块

负责买家与卖家之间的沟通，结合 Bmob 后端云实现聊天消息的上传、查询和同步。

### 数据存储模块

系统使用 SQLite 保存本地数据，包括用户信息、商品信息、评论信息、购物车信息和订单信息等，提高离线可用性和数据访问效率。

## 项目亮点

- 界面风格统一，采用绿色主题，符合校园二手交易和环保循环利用的产品定位。
- 功能模块完整，覆盖登录、首页、发布、购物车、聊天和个人中心等典型 App 页面。
- 使用 SQLite 完成本地数据持久化，便于课程设计展示数据库设计与数据操作能力。
- 结合 Bmob 后端云实现聊天消息同步，具备一定的云端交互能力。
- 项目结构清晰，适合 Android 初学者学习 Activity、Fragment、Adapter、XML 布局和 SQLite 数据库操作。

## 后续优化方向

- 增加校园邮箱认证或学号认证，提高用户身份可信度。
- 优化密码存储方式，使用哈希加密替代明文存储。
- 增加图片识别、智能分类和个性化推荐功能。
- 优化聊天体验，支持未读消息提醒和消息状态显示。

## 适用场景

- Android 移动应用开发课程设计
- Java + SQLite 项目实践
- 校园二手交易平台原型设计
- Android App UI 与功能模块展示
- 移动端毕业设计/课程报告配套项目

## 说明

本项目主要用于学习、课程设计和校园应用原型展示。如需上线使用，还需要进一步完善身份认证、数据安全、权限管理、支付流程和内容审核机制。
