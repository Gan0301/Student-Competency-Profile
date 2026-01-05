# 基于多维能力画像的大学生个人发展服务平台

这是一个使用 Spring Boot + MySQL + 前端单页（纯 JS）的示例工程，用于管理学生信息和能力画像。

快速开始

1. 修改数据库配置：编辑 `src/main/resources/application.properties`，设置 `spring.datasource.username` 和 `spring.datasource.password`，确保 MySQL 在 `localhost:3306` 上运行。

2. 创建数据库并导入示例数据：

```sql
-- 在 MySQL 中执行
SOURCE src/User.sql;
```

3. 构建并运行：

```bash
mvn clean package
mvn spring-boot:run
```

4. 打开浏览器访问：

http://localhost:8080/

项目结构（关键部分）

- `src/main/java/com/example/entity`：实体类 `Student`, `AbilityProfile`。
- `src/main/java/com/example/repository`：JPA 仓库接口。
- `src/main/java/com/example/service`：业务服务层。
- `src/main/java/com/example/controller`：REST API 控制器，接口在 `/api/students`。
- `src/main/resources/static/index.html`：前端单页应用，调用后端 API。

后续改进建议

- 增加用户认证（Spring Security）。
- 提供更丰富的能力维度与可视化（图表）。
- 前端改用 Vue/React 并做路由与状态管理。
