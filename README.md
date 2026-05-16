# 员工部门管理系统

## 🛠 技术栈
- Backend: Spring Boot 3 + MyBatis
- Database: MySQL 8.0

## 🚀 启动指南 (How to Run)
1. 确保 Docker Desktop 已启动。
2. 在项目根目录执行：`docker compose up --build -d`
3. 等待容器启动完成，初次启动可能需要1-2分钟下载依赖。

## 🔗 服务地址 (Services)
- Backend API: http://localhost:8400
- Database: localhost:3306 (user: root / pass: root)

## 🧪 验证指南 (Verification)
1. 验证所有部门及级联的所有员工:
   ```bash
   curl -X GET http://localhost:8400/api/departments
   ```
2. 查询所属为 ID=1 的部门员工列表:
   ```bash
   curl -X GET http://localhost:8400/api/employees/department/1
   ```
3. 测试删除有关联员工的部门（预期拦截失败）:
   ```bash
   curl -X DELETE http://localhost:8400/api/departments/1
   ```
4. 测试添加重复编号的员工（预期拦截失败）:
   ```bash
   curl -X POST http://localhost:8400/api/employees \
   -H "Content-Type: application/json" \
   -d '{"empNumber": "E001", "name": "测重复", "departmentId": 1}'
   ```
