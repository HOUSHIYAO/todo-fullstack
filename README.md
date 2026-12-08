# 待办清单（Todo List）

我的第一个全栈项目：从 MySQL 到浏览器完整打通。

## 技术栈

- 后端：Java 25 + Spring Boot 4 + JdbcTemplate + MySQL 8
- 前端：Vue 3 + Vite + Axios

## 功能

- 查看待办列表
- 添加待办
- 标记完成 / 取消完成
- 删除待办

## 接口

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | /api/todos | 查询列表 |
| POST | /api/todos | 新增 |
| PUT | /api/todos/{id} | 更新状态 |
| DELETE | /api/todos/{id} | 删除 |

## 运行

1. 建库建表（见项目内 SQL）
2. 修改 `demo/src/main/resources/application.properties` 里的数据库密码
3. 后端：`cd demo && mvnw spring-boot:run`
4. 前端：`cd todo-web && npm install && npm run dev`
5. 打开 http://localhost:5173
