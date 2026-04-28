# JavaEE-Sy3

基于 Spring + Spring JDBC + MyBatis + Druid + MySQL 的 JavaEE 实验项目。

项目当前实现了用户、图片、关注关系相关的基础查询与 CRUD 流程，并提供了 JUnit 5 + Spring Test 集成测试。

## 技术栈

- Java 8 语法级别
- Maven
- Spring 5.3.23
- MyBatis 3.5.10
- MyBatis-Spring 2.0.7
- Druid 1.2.23
- MySQL 8.x
- JUnit 5

## 项目功能

- 用户新增、修改、查询、删除
- 用户图片新增与分页查询
- 按时间范围查询用户图片
- 关注 / 取关用户
- 查询粉丝、关注列表
- 查询关注用户发布的图片
- 查询最新图片
- 按用户名、图片名、标签模糊查询
- 查询粉丝数最多的前 10 个用户

## 环境要求

- JDK 8 及以上
- Maven 3.6 及以上
- MySQL 8.x
- IntelliJ IDEA 或其他支持 Maven 的 IDE

说明：

- `pom.xml` 的编译目标是 Java 8，所以使用 JDK 8 到 JDK 17 都可以。
- 默认数据库名配置为 `example`。

## 快速开始

### 1. 创建数据库

先在 MySQL 中创建数据库：

```sql
CREATE DATABASE example DEFAULT CHARACTER SET utf8mb4;
```

### 2. 创建数据表

项目至少依赖 3 张表：`user`、`picture`、`concern`。

可以直接执行下面这份建表 SQL：

```sql
USE example;

DROP TABLE IF EXISTS concern;
DROP TABLE IF EXISTS picture;
DROP TABLE IF EXISTS user;

CREATE TABLE user (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(100) NOT NULL,
    name VARCHAR(50),
    intro VARCHAR(255),
    gender INT,
    province VARCHAR(50),
    city VARCHAR(50),
    regist_time DATETIME,
    type INT,
    email VARCHAR(100),
    mobile VARCHAR(30),
    qq VARCHAR(30),
    status INT
);

CREATE TABLE picture (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    fname VARCHAR(255),
    user_id INT NOT NULL,
    intro VARCHAR(255),
    tags VARCHAR(255),
    upload_time DATETIME,
    click_num INT DEFAULT 0,
    CONSTRAINT fk_picture_user FOREIGN KEY (user_id) REFERENCES user(id)
);

CREATE TABLE concern (
    concerner_id INT NOT NULL,
    concerned_id INT NOT NULL,
    PRIMARY KEY (concerner_id, concerned_id),
    CONSTRAINT fk_concern_concerner FOREIGN KEY (concerner_id) REFERENCES user(id),
    CONSTRAINT fk_concern_concerned FOREIGN KEY (concerned_id) REFERENCES user(id)
);
```

如果你的课程已经提供了实验 SQL，也可以直接导入课程原始 SQL，只要字段名与当前 Mapper 保持一致即可。

## 数据库配置

数据库连接配置文件位置：

`src/main/resources/db.properties`

默认内容如下：

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/example?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai
db.username=root
db.password=123456
```

你至少需要根据自己本机环境修改下面几项：

- `db.url`：数据库地址、端口、数据库名
- `db.username`：MySQL 用户名
- `db.password`：MySQL 密码

如果你的 MySQL 不是本机默认 3306 端口，或者数据库名不是 `example`，这里必须同步修改。

## Spring 配置说明

核心 Spring 配置文件：

`src/main/resources/spring-context.xml`

这里完成了以下配置：

- 加载 `db.properties`
- 注册 Druid 数据源
- 配置 `SqlSessionFactory`
- 扫描 `cn.edu.zust.se.dao` 下的 MyBatis Mapper
- 扫描 `cn.edu.zust.se.service` 下的 Service
- 配置 `DataSourceTransactionManager`
- 开启基于注解的事务支持

## 运行与测试

### 方式 1：在 IDEA 中运行

直接运行测试类：

- `src/test/java/cn/edu/zust/se/SpringContainerTest.java`
- `src/test/java/cn/edu/zust/se/dao/UserMapperTest.java`
- `src/test/java/cn/edu/zust/se/dao/UserAnnotationMapperTest.java`

### 方式 2：使用 Maven

```bash
mvn test
```

## 测试说明

`SpringContainerTest` 中的 `mapperAndServiceCrudFlowWorksInSpringContainer()` 使用了 `@Transactional`。

这意味着：

- 测试执行时会开启事务
- 测试结束后默认回滚
- 数据库里通常不会保留这次测试插入的数据

所以如果你看到日志里有 `Rolled back transaction for test`，这通常是正常现象，不代表测试失败。

## 项目结构

```text
src
├─ main
│  ├─ java/cn/edu/zust/se
│  │  ├─ config     MyBatis/Spring 配置相关代码
│  │  ├─ dao        Mapper 接口
│  │  ├─ demo       简单演示代码
│  │  ├─ model      实体类
│  │  └─ service    业务层接口与实现
│  └─ resources
│     ├─ mappers            MyBatis XML 映射文件
│     ├─ db.properties      数据库配置
│     ├─ mybatis-config.xml MyBatis 配置
│     └─ spring-context.xml Spring 容器配置
└─ test
   └─ java/cn/edu/zust/se
      ├─ SpringContainerTest.java
      └─ dao
```

## 常见问题

### 1. 连接数据库失败

优先检查：

- MySQL 服务是否已启动
- `example` 数据库是否存在
- `db.properties` 中的用户名和密码是否正确
- 3306 端口是否和本机 MySQL 实际端口一致

### 2. 测试通过但数据库里没有新增数据

这是因为 Spring Test 中使用了事务回滚。当前集成测试默认是为了验证功能，不是为了保留测试数据。

### 3. 表不存在或字段不匹配

请确认你导入的建表 SQL 与 `src/main/resources/mappers/UserMapper.xml` 中使用到的表名、字段名一致：

- `user`
- `picture`
- `concern`
- `regist_time`
- `upload_time`
- `click_num`
- `concerner_id`
- `concerned_id`

## 后续建议

- 补充一份单独的 `schema.sql`
- 给 `db.properties` 增加示例文件，例如 `db.properties.example`
- 增加 README 中的接口说明或实验报告说明
