# admin-common-starter

<div align="center">

![Version](https://img.shields.io/badge/version-1.0.0-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg)
![JDK](https://img.shields.io/badge/JDK-17-orange.svg)
![License](https://img.shields.io/badge/license-MIT-green.svg)

**基于 Spring Boot 3 的通用后台管理快速开发框架**

开箱即用 · 约定优于配置 · 让 CRUD 开发效率提升 80%

</div>

---

## 📖 项目简介

`admin-common-starter` 是一个面向 Java 后台管理系统的快速开发框架，封装了后台开发中最常用的功能模块，帮助开发者专注于业务逻辑，而非重复造轮子。

### 适用场景

- 🏠 个人项目快速搭建后台
- 🏢 企业内部管理系统
- 📚 毕业设计/课程设计
- 💼 **Java 面试作品展示**（高含金量）

---

## 🚀 技术栈

| 技术 | 版本 | 作用 |
|------|------|------|
| Spring Boot | 3.2.5 | 核心框架 |
| Sa-Token | 1.37.0 | 认证授权（轻量级，比 Spring Security 简单 10 倍） |
| MyBatis-Plus | 3.5.5 | ORM 框架（MyBatis 增强，单表 CRUD 无需写 SQL） |
| MySQL | 8.0+ | 关系型数据库 |
| Redis | 7.0+ | 缓存 + Token 持久化 |
| Maven | 3.8+ | 项目构建管理 |
| Lombok | 1.18+ | 简化 Java 代码 |
| Knife4j | 4.3.0 | API 在线文档（Swagger 增强版） |
| Hutool | 5.8+ | Java 工具类库 |

---

## ✨ 核心功能

### 1. 统一响应体（`Result<T>`）
所有接口返回统一格式 `{code, message, data, timestamp}`，前端无需做差异化处理。

```json
{
  "code": 200,
  "message": "操作成功",
  "data": { "id": 1, "username": "admin" },
  "timestamp": 1717200000000
}
```

### 2. 全局异常处理
自动拦截所有异常并转换为统一响应格式，包括：
- 业务异常（BusinessException）
- 参数校验异常（@Valid 校验失败）
- 认证授权异常（Sa-Token 未登录/无权限）
- 未知异常兜底

### 3. Sa-Token 认证授权
- ✅ 登录/退出接口开箱即用
- ✅ 路由拦截器统一鉴权（无需每个接口加注解）
- ✅ 支持 `@SaCheckPermission` / `@SaCheckRole` 注解鉴权
- ✅ Token 自动续期 + Redis 持久化
- ✅ 相比 Spring Security 学习成本降低 90%

### 4. MyBatis-Plus 通用 CRUD
```java
// 继承 BaseController<UserService, User> 即可获得以下接口：
GET    /api/user/{id}       → 查询单条
GET    /api/user/page       → 分页查询
GET    /api/user/list       → 查询所有
POST   /api/user            → 新增
PUT    /api/user            → 更新
DELETE /api/user/{id}       → 删除（逻辑删除）
```

### 5. 基础设施封装
| 类 | 作用 |
|---|------|
| `BaseEntity` | 通用实体基类（id、createTime、updateTime、deleted） |
| `BaseController<S,T>` | 通用控制器基类（自动获得 CRUD 接口） |
| `MetaObjectHandlerConfig` | 自动填充时间字段 |
| `RedisUtil` | Redis 操作工具（String/Hash/List/Set） |
| `LogAspect` | AOP 请求日志自动记录 |

### 6. API 在线文档
启动项目后访问 `http://localhost:8080/doc.html`，可在线调试所有接口。

---

## 🏗️ 项目结构

```
admin-common-starter/
├── pom.xml                              # Maven 依赖管理
├── README.md                            # 项目文档
├── .gitignore                           # Git 忽略配置
├── sql/
│   └── init.sql                         # 数据库初始化脚本
└── src/main/
    ├── java/com/admincommon/starter/
    │   ├── AdminCommonStarterApplication.java   # 启动类
    │   ├── common/                      # 通用响应类
    │   │   ├── Result.java              # 统一响应体
    │   │   ├── ResultCode.java          # 状态码枚举
    │   │   └── PageResult.java          # 分页响应体
    │   ├── config/                      # 配置类
    │   │   ├── SaTokenConfig.java       # Sa-Token 路由鉴权
    │   │   ├── MyBatisPlusConfig.java   # MyBatis-Plus 分页插件
    │   │   ├── RedisConfig.java         # Redis 序列化配置
    │   │   └── CorsConfig.java          # 跨域配置
    │   ├── exception/                   # 异常处理
    │   │   ├── BusinessException.java   # 业务异常类
    │   │   └── GlobalExceptionHandler.java  # 全局异常处理器
    │   ├── auth/                        # 认证授权
    │   │   ├── AuthController.java      # 登录/退出接口
    │   │   └── StpInterfaceImpl.java    # 权限角色加载
    │   ├── base/                        # 基础设施
    │   │   ├── BaseEntity.java          # 实体基类
    │   │   ├── BaseController.java      # 控制器基类
    │   │   └── MetaObjectHandlerConfig.java  # 字段自动填充
    │   ├── util/
    │   │   └── RedisUtil.java           # Redis 工具类
    │   ├── aspect/
    │   │   └── LogAspect.java           # 请求日志切面
    │   └── module/                      # 业务模块（示例）
    │       └── user/
    │           ├── entity/User.java
    │           ├── mapper/UserMapper.java
    │           ├── service/UserService.java
    │           ├── service/impl/UserServiceImpl.java
    │           └── controller/UserController.java
    └── resources/
        └── application.yml              # 应用配置
```

---

## 🎯 快速开始

### 环境要求

- JDK 17+
- MySQL 8.0+
- Redis 7.0+（或使用 Windows 版 Redis）
- Maven 3.8+

### 第一步：克隆项目

```bash
git clone https://github.com/你的用户名/admin-common-starter.git
cd admin-common-starter
```

### 第二步：初始化数据库

执行 `sql/init.sql` 脚本创建数据库和表。

```bash
mysql -u root -p < sql/init.sql
```

### 第三步：修改配置

编辑 `src/main/resources/application.yml`，修改数据库和 Redis 连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/admin_common?...
    username: root
    password: 你的密码
  data:
    redis:
      host: localhost
      port: 6379
      password: 你的Redis密码
```

### 第四步：启动项目

```bash
# Maven 方式启动
mvn spring-boot:run

# 或者先打包再启动
mvn clean package -DskipTests
java -jar target/admin-common-starter-1.0.0.jar
```

### 第五步：体验功能

| 地址 | 说明 |
|------|------|
| http://localhost:8080/doc.html | API 在线文档（可在线调接口） |
| http://localhost:8080/api/auth/login | 登录接口（POST） |

**登录测试账号**：
```json
{
  "username": "admin",
  "password": "123456"
}
```

---

## 📝 快速开发新模块

只需 **4 个文件**即可完成一个 CRUD 模块，以「角色管理」为例：

### 1. 创建实体类
```java
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_role")
public class Role extends BaseEntity {
    private String roleName;
    private String roleKey;
}
```

### 2. 创建 Mapper
```java
@Mapper
public interface RoleMapper extends BaseMapper<Role> {
}
```

### 3. 创建 Service
```java
public interface RoleService extends IService<Role> {
}
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
}
```

### 4. 创建 Controller
```java
@RestController
@RequestMapping("/api/role")
public class RoleController extends BaseController<RoleService, Role> {
    // 自动拥有增删改查接口，无需写任何代码！
}
```

到此，角色的 CRUD 接口全部就绪，可直接通过 `/api/role/page` 等接口调用。

---

## 🔐 权限控制使用

```java
// 方法级权限控制
@SaCheckPermission("user:delete")   // 需要有 user:delete 权限
@DeleteMapping("/{id}")
public Result<Void> delete(@PathVariable Long id) {
    // ...
}

// 角色级权限控制
@SaCheckRole("admin")               // 需要有 admin 角色
@PostMapping("/reset-password")
public Result<Void> resetPassword(@RequestBody ResetDTO dto) {
    // ...
}

// 登录认证（自动）：除 /api/auth/** 外所有 /api/** 接口都需要登录
```

---

## 🧪 面试角度解读（划重点）

### 这个项目体现了哪些能力？

1. **Spring Boot 3 + JDK 17**：使用了最新版本，紧跟技术潮流
2. **面向对象设计**：BaseController / BaseEntity 体现了继承和泛型的运用
3. **设计模式**：模板方法模式（BaseController）、静态工厂模式（Result）
4. **AOP 编程**：LogAspect 日志切面，理解横切关注点
5. **统一异常处理**：@RestControllerAdvice 全局异常处理器
6. **RBAC 权限模型**：角色-权限的经典后台权限设计
7. **Redis 应用**：Token 持久化 + 数据缓存
8. **RESTful API 设计规范**：URL 命名、HTTP 方法、状态码
9. **代码规范**：注释完善、命名清晰、结构合理

### 面试官可能会问什么？

- ❓ 「BaseController 的泛型是怎么设计的？」
- ❓ 「全局异常处理器如何处理不同类型的异常？」
- ❓ 「Sa-Token 和 Spring Security 的区别？为什么选 Sa-Token？」
- ❓ 「MyBatis-Plus 的分页插件原理？」
- ❓ 「为什么要用逻辑删除？」

> 💡 建议把每个类的作用和设计思想都吃透，面试时能讲清楚 = offer 到手。

---

## 📦 Maven 依赖说明

```xml
<!-- 核心三件套 -->
spring-boot-starter-web          → Web 服务 + Spring MVC
sa-token-spring-boot3-starter    → 认证授权
mybatis-plus-spring-boot3-starter → ORM 框架

<!-- 缓存 -->
spring-boot-starter-data-redis   → Redis 集成

<!-- 工具 -->
lombok                           → 消除样板代码（@Data、@Slf4j 等）
hutool-all                       → 通用工具类
knife4j                          → API 文档
```

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本项目
2. 创建特性分支：`git checkout -b feature/xxx`
3. 提交代码：`git commit -m 'feat: 添加xxx功能'`
4. 推送分支：`git push origin feature/xxx`
5. 提交 Pull Request

---

## 📄 License

MIT License — 可自由用于个人或商业项目。

---

## ⭐ Star 历史

如果这个项目对你有帮助，请给一个 **Star** ⭐，感谢支持！

---

<div align="center">
  <sub>Built with ❤️ for Java learners</sub>
</div>
