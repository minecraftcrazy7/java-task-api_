# Task API

任务管理后端练习项目。

## 技术栈
Spring Boot, Spring Web, Spring Validation, Spring Data JPA, H2, MySQL, Swagger, Lombok

## 功能
- 新增任务
- 查询任务列表
- 按状态筛选任务
- 分页查询
- 查询任务详情
- 修改任务
- 修改任务状态
- 删除任务

## 运行
```bash
mvn spring-boot:run
```

## 接口文档
```text
http://localhost:8080/swagger-ui/index.html
```

## 接口
- GET /api/tasks
- GET /api/tasks/{id}
- POST /api/tasks
- PUT /api/tasks/{id}
- PATCH /api/tasks/{id}/status
- DELETE /api/tasks/{id}
