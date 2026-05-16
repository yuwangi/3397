# YWMyBatis 管理系统

本项目致力于演示 SpringBoot 3 与 MyBatis 的深度整合，重点展示一对一（1:1）与一对多（1:N）的多表联查技术。系统采用纯后端架构，提供稳健的 RESTful API，并实现 100% 容器化部署。

## 🛠 技术栈
- **Backend**: Spring Boot 3.2, MyBatis 3.0, Lombok, Validation
- **Database**: MySQL 8.0
- **Container**: Docker, Docker Compose

## 🚀 启动指南 (How to Run)
1. 确保已安装并启动 **Docker Desktop**。
2. 在项目根目录下执行以下命令：
   ```bash
   docker compose up --build
   ```
3. 等待容器启动完成（数据库初始化可能需要几秒钟）。

## 🔗 服务地址 (Services)
- **后端 API 基地址**: `http://localhost:8207/api`
- **数据库连接**: `localhost:3306` (用户: `root` / 密码: `root`)

## 🧪 核心功能验证 (curl 调试)

### 1. 获取所有员工（一对一联查验证）
```bash
curl -X GET http://localhost:8207/api/employees
```
**期待结果**: 返回包含员工及其对应部门名称与地点的 JSON 数组。

### 2. 获取所有部门（一对多联查验证）
```bash
curl -X GET http://localhost:8207/api/departments
```
**期待结果**: 返回包含部门及下属所有员工列表的 JSON 数组。

### 3. 添加员工（验证与提示测试）
#### A. 正确提交
```bash
curl -X POST http://localhost:8207/api/employees \
     -H "Content-Type: application/json" \
     -d '{"name": "赵云", "age": 25, "gender": "男", "deptId": 1}'
```
**期待结果**: 返回成功消息提示。

#### B. 触发校验错误（年龄小于18）
```bash
curl -X POST http://localhost:8207/api/employees \
     -H "Content-Type: application/json" \
     -d '{"name": "小乔", "age": 10, "gender": "女", "deptId": 1}'
```
**期待结果**: 返回 `400 Bad Request` 及具体的校验错误信息。

---

## 📂 项目结构
- `/backend`: Spring Boot 后端源码及 Dockerfile
- `mybatis_test.sql`: 数据库初始化脚本
- `prompt.md`: 原始需求文档
