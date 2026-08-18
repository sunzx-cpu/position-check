

# 人脸识别和定位签到系统

## 项目简介
本项目是一套基于 **Spring Boot** 后端与 **uni-app (Vue)** 前端的人脸识别与定位签到系统。系统实现了人脸特征提取、活体检测、GPS 定位打卡以及用户轨迹追踪等功能，适用于企业考勤、活动签到等场景。

## 技术栈

### 后端技术
*   **核心框架**: Spring Boot 2.5, Spring Security
*   **安全框架**: JWT (JSON Web Token) + Redis Session
*   **数据库**: MyBatis (集成 Druid 连接池)
*   **人工智能**: ArcSoft Face SDK (人脸识别引擎)
*   **文档工具**: Swagger (Knife4j) API 文档

### 前端技术 (App端)
*   **框架**: uni-app (跨平台移动应用框架)
*   **UI 库**: ColorUI + uni-ui 组件库
*   **状态管理**: Vuex
*   **网络请求**: 自定义封装 Request 模块

## 核心功能

### 后台管理功能
*   **用户管理**: 管理员对系统用户进行增删改查及权限分配。
*   **签到活动管理**: 配置签到活动名称、地址、电子围栏范围 (距离)、起止时间。
*   **人脸库管理**: 维护用户人脸特征数据，支持人脸信息的增删改。
*   **用户轨迹管理**: 查看用户的定位打卡记录与行动轨迹。
*   **系统监控**: 服务状态监控、缓存监控、操作日志等。

### App 移动端功能
*   **登录认证**: 支持账号密码登录，获取 JWT Token。
*   **人脸注册**: 用户上传照片，系统调用后端 ArcSoft 引擎提取特征码。
*   **智能签到**:
    *   **定位校验**: 判断用户 GPS 坐标是否在活动设定的围栏范围内。
    *   **人脸比对**: 实时人脸捕捉与特征库进行相似度比对，校验身份。
*   **轨迹查看**: 在地图上展示用户的签到与移动路线。
*   **个人中心**: 修改密码、查看个人信息、登出等。

## 项目结构

```
position-check/
├── position-check-boot/                 # 后端 Spring Boot 父项目
│   ├── position-check-admin/            # 后台管理模块 (启动入口, Controller层)
│   │   └── src/main/java/com/ruoyi/web/controller
│   ├── position-check-framework/        # 核心框架 (配置, 拦截器, Security)
│   ├── position-check-common/           # 通用工具与常量
│   ├── position-check-gps/              # 业务核心模块 (人脸识别/GPS Service, Entity)
│   │   ├── domain/                      # 实体类 (PcCheck, PcFace, PcGps...)
│   │   └── service/                     # 业务逻辑实现
│   └── position-check-generator/        # 代码生成器
│
└── position-check-app/                  # 前端 uni-app 项目
    ├── pages/                           # 业务页面 (登录, 签到, 我的)
    │   ├── login.vue                    # 登录页
    │   ├── check/index.vue              # 签到主页
    │   ├── check/compareFace/index.vue  # 人脸比对页
    │   └── mine/                        # 个人中心页面
    ├── api/                             # 接口请求封装 (gps, login, system)
    ├── static/                          # 静态资源 (图片, 图标, CSS)
    └── utils/                           # 工具函数 (Auth, Request)
```

## 快速开始

### 环境要求
*   JDK 1.8+
*   Maven 3.6+
*   MySQL 5.7+ 或 8.0+
*   Redis 3.0+
*   Node.js (用于前端开发环境)

### 1. 数据库配置
1.  在 MySQL 中创建数据库 `position_check`。
2.  导入项目提供的 SQL 初始化脚本（通常位于后端项目 sql 目录下或需自行根据 Entity 生成）。
3.  修改后端配置文件 `application-druid.yml`，配置数据库连接信息。

### 2. 后端启动
确保 Redis 正常启动。
```bash
cd position-check-boot
mvn clean package -DskipTests
java -jar position-check-admin/target/position-check-admin.jar
```
*   访问地址: `http://localhost:8080`
*   API 文档: `http://localhost:8080/swagger-ui.html`

### 3. 前端启动
```bash
cd position-check-app
# 使用 HBuilderX 直接运行，或使用命令行
npm install
npm run dev
```

## 在线体验

*   **后台账号**: `admin`
*   **后台密码**: `admin123`

## 许可证
本项目基于开源协议发布。