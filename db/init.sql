SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS `testdb` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `testdb`;

CREATE TABLE departments (
    id int NOT NULL AUTO_INCREMENT COMMENT '主键',
    name varchar(45) NOT NULL COMMENT '部门名称',
    PRIMARY KEY(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE employees (
    id int NOT NULL AUTO_INCREMENT COMMENT '主键',
    emp_number varchar(45) NOT NULL COMMENT '员工编号',
    name varchar(45) NOT NULL COMMENT '员工姓名',
    department_id int NOT NULL COMMENT '员工所属部门ID',
    PRIMARY KEY(id),
    KEY FK_DepId_idx (department_id),
    CONSTRAINT FK_DepId FOREIGN KEY(department_id) REFERENCES departments (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- 插入测试数据包含中文以验证无乱码
INSERT INTO departments (name) VALUES ('研发部'), ('市场部');
INSERT INTO employees (emp_number, name, department_id) VALUES 
('E001', '张三', 1),
('E002', '李四', 1),
('E003', '王五', 2);
