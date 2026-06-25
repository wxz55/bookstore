# 📚 书店经营管理系统 v2.0

一个基于 **Spring Boot 3** + **Vue 3** 的书店进销存与租赁管理系统，包含销售结算、图书管理、租赁管理、库存预警和经营日报五大模块。

## 🛠 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 3.1 + Maven |
| ORM | MyBatis-Plus 3.5 |
| 数据库 | MySQL 8 |
| 身份认证 | JWT (jjwt 0.11) |
| API 文档 | Knife4j (Swagger 增强版) |
| 工具库 | Hutool 5.8 |
| 前端框架 | Vue 3 + TypeScript |
| 构建工具 | Vite 5 |
| UI 组件库 | Element Plus 2.9 |
| 状态管理 | Pinia |
| HTTP 客户端 | Axios |

## 📦 项目结构

```
Bookstore/
├── src/main/java/com/shiyanke/bookstore/
│   ├── annotation/       # 自定义注解（权限控制）
│   ├── common/           # 工具类（JWT、响应封装）
│   ├── config/           # 配置（拦截器、Swagger、跨域）
│   ├── controller/       # 接口层
│   ├── dto/              # 数据传输对象
│   └── entity/           # 实体类
├── src/main/resources/
│   ├── application-template.yaml  # 配置模板
│   └── mapper/                    # MyBatis XML 映射
├── frontend/              # Vue 3 前端项目
│   └── src/
│       ├── api/          # API 请求层
│       ├── layouts/      # 布局组件
│       ├── router/       # 路由配置
│       ├── stores/       # Pinia 状态管理
│       ├── types/        # TypeScript 类型定义
│       └── views/        # 页面组件
└── doc/
    └── schema.sql        # 数据库建表脚本
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js 18+（前端）

### 1. 初始化数据库

```bash
# 创建数据库
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS bookstore DEFAULT CHARSET utf8mb4;"

# 导入表结构
mysql -u root -p bookstore < doc/schema.sql
```

### 2. 配置数据库连接

```bash
cp src/main/resources/application-template.yaml src/main/resources/application.yaml
# 编辑 application.yaml，填入你的数据库用户名和密码
```

### 3. 启动后端

```bash
mvn spring-boot:run
```

后端启动后访问：
- API 文档：http://localhost:8080/doc.html
- Swagger JSON：http://localhost:8080/v3/api-docs

### 4. 启动前端（可选）

```bash
cd frontend
npm install
npm run dev
```

前端启动后访问：http://localhost:5173

## 🔐 权限设计

| 角色 | 标识 | 权限 |
|------|------|------|
| 收银员 | CASHIER | 销售结算、租赁借阅/归还 |
| 店长 | MANAGER | 所有权限（含图书管理、库存预警、经营日报） |

默认密码：`123456`（登录后建议修改）

## ✨ 功能模块

1. **📊 销售结算** — 购物车式下单，支持多种支付方式
2. **📖 图书管理** — 图书信息 CRUD，库存管理
3. **📚 租赁管理** — 借阅/归还登记，自动计算罚金
4. **⚠️ 库存预警** — 低库存图书实时提醒，减少滞销损失
5. **📈 经营日报** — 按日期统计销售/租赁数据

## 📝 待完善

- [ ] 经营日报数据完善
