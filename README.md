# 图书借阅管理系统

## 数据库配置

连接参数优先从环境变量读取，读不到再回退到 `src/main/resources/db.properties`：

| 环境变量 | 对应 db.properties 键 | 说明 |
|---|---|---|
| `JDBC_URL` | `jdbc.url` | JDBC 连接地址 |
| `JDBC_USERNAME` | `jdbc.username` | 数据库用户名 |
| `JDBC_PASSWORD` | `jdbc.password` | 数据库密码 |

本地开发：复制 `src/main/resources/db.properties.example` 为 `db.properties` 并填入真实值。
`db.properties` 与 `.env` 已被 `.gitignore` 忽略，**请勿提交真实密码**。

## Docker 部署（方案 B：应用容器连接宿主机 MySQL）

容器内的 `localhost` 指容器自身，无法连到宿主机数据库，因此使用 `host.docker.internal`。

1. 复制环境变量文件并填入真实密码：
   ```bash
   cp .env.example .env
   # 编辑 .env，设置 DB_USER / DB_PASSWORD
   ```
2. 确保宿主机 MySQL 已启动，且 `bookdb` 库存在。
3. 构建并启动：
   ```bash
   docker compose up -d --build
   ```
4. 访问 `http://localhost:8080/`

> - Windows / Mac（Docker Desktop）可直接用 `host.docker.internal`。
> - Linux 已通过 `extra_hosts: host.docker.internal:host-gateway` 兼容。
> - 若 MySQL 只监听 `127.0.0.1`，容器将无法访问，需让 MySQL 监听 `0.0.0.0` 或 `bind-address = 0.0.0.0`。
    本项目基于 JavaEE8 (javax.*) + Tomcat9 + MySQL8 开发
> - ## 配对部署验证
本项目已由搭档 [输入你搭档的姓名] 在 Windows 11 + Docker 环境中成功独立部署。
## 课程总结
通过本学期的 JavaEE 实验，我掌握了从基础 Servlet 到 Docker 容器化部署的完整开发链路，并学会了如何正确使用 AI 辅助编程而不迷失技术基线。