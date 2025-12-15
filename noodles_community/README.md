# Noodles Community

基于SpringBoot的DDD+MVC架构社区项目

## 项目架构

本项目采用经典的DDD（领域驱动设计）分层架构，结合MVC模式：

```
├── domain              # 领域层（核心业务逻辑）
│   └── user
│       ├── entity      # 领域实体
│       ├── repository  # 仓储接口
│       └── service     # 领域服务
├── application         # 应用层（应用服务编排）
│   └── user
│       ├── command     # 命令对象
│       ├── dto         # 数据传输对象
│       └── service     # 应用服务
├── infrastructure      # 基础设施层（技术实现）
│   ├── config          # 配置类
│   └── persistence     # 持久化实现
│       ├── mapper      # MyBatis Mapper
│       ├── po          # 持久化对象
│       └── repository  # 仓储实现
└── interfaces          # 接口层（对外接口，MVC的Controller）
    ├── common          # 通用组件
    │   ├── exception   # 异常处理
    │   └── response    # 响应封装
    └── user
        └── controller  # 控制器
```

## 技术栈

- **SpringBoot 3.2.0** - 基础框架
- **JDK 17** - Java版本
- **MyBatis Plus 3.5.5** - ORM框架
- **MySQL 8.0+** - 数据库
- **Lombok** - 代码简化工具
- **Hutool** - Java工具库

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 2. 数据库初始化

执行 `src/main/resources/sql/init.sql` 文件初始化数据库

### 3. 修改配置

修改 `src/main/resources/application-dev.yml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/noodles_community
    username: your_username
    password: your_password
```

### 4. 启动项目

```bash
mvn spring-boot:run
```

或在IDE中直接运行 `NoodlesCommunityApplication` 主类

### 5. 访问接口

项目启动后，访问：http://localhost:8080/api

示例接口：
- POST `/api/user/create` - 创建用户
- PUT `/api/user/{userId}/activate` - 激活用户
- PUT `/api/user/{userId}/disable` - 禁用用户

## DDD分层说明

### Domain层（领域层）
- **职责**：核心业务逻辑和规则
- **特点**：不依赖外部框架，纯粹的业务代码
- **包含**：实体(Entity)、值对象(ValueObject)、领域服务(DomainService)、仓储接口(Repository)

### Application层（应用层）
- **职责**：编排领域对象完成业务用例
- **特点**：薄薄的一层，协调领域层对象
- **包含**：应用服务(ApplicationService)、DTO、Command/Query对象

### Infrastructure层（基础设施层）
- **职责**：提供技术支撑能力
- **特点**：实现Domain层定义的接口
- **包含**：仓储实现、数据库映射、外部服务调用、配置等

### Interfaces层（接口层）
- **职责**：对外提供服务接口（MVC中的Controller）
- **特点**：处理请求响应、参数校验
- **包含**：Controller、VO、异常处理等

## 开发规范

1. **严格遵守分层架构**，上层依赖下层，下层不依赖上层
2. **Domain层保持纯净**，不引入Spring等框架注解
3. **使用统一响应格式**，所有接口返回Result封装
4. **参数校验**使用Validation注解
5. **异常处理**统一在GlobalExceptionHandler处理

## License

MIT License
