# Spring Boot Bootstrap Demo

这是一个基于Spring Boot的示例项目，演示了如何使用bootstrap.properties进行外部化配置管理。

## 项目概述

本项目是一个简单的Web应用程序，展示了Spring Boot与Spring Cloud Bootstrap的集成。通过bootstrap上下文，应用程序可以在启动时从外部配置源加载配置属性。

## 技术栈

- Java 8
- Spring Boot 2.2.5.SNAPSHOT
- Spring Cloud Hoxton.SR5
- Maven 3.x

## 项目结构

```
src/
├── main/
│   ├── java/com/lq/
│   │   ├── controller/
│   │   │   └── HelloController.java
│   │   └── SpringBootBootstrapDemoApplication.java
│   └── resources/
│       ├── application.properties
│       └── bootstrap.properties
└── test/
    └── java/com/lq/
        └── SpringBootBootstrapDemoApplicationTests.java
```

## 功能特性

- 使用@RestController创建RESTful端点
- 通过bootstrap.properties配置外部属性
- 集成Spring Cloud Bootstrap Starter实现配置管理

## 快速开始

### 环境要求

- JDK 8或更高版本
- Maven 3.6或更高版本

### 构建项目

```bash
mvn clean package
```

### 运行应用

```bash
mvn spring-boot:run
```

或者

```bash
java -jar target/spring-boot-bootstrap-demo-0.0.1-SNAPSHOT.jar
```

### 访问接口

应用启动后，可以通过以下URL访问：

```
GET http://localhost:8080/hello
```

该接口会返回在[bootstrap.properties](src/main/resources/bootstrap.properties)中配置的用户名和年龄信息。

## 配置说明

### bootstrap.properties

[bootstrap.properties](src/main/resources/bootstrap.properties)文件包含了应用程序的初始配置：

```properties
user.lq.name=lq
user.lq.age=18
```

这些属性在应用启动时被注入到[HelloController](src/main/java/com/lq/controller/HelloController.java)中。

## 依赖管理

项目使用Maven进行依赖管理，主要依赖包括：

- `spring-boot-starter-web`: 用于构建Web应用程序
- `spring-cloud-starter-bootstrap`: 提供Bootstrap上下文支持
- `spring-boot-starter-test`: 用于单元测试

## 许可证

本项目仅供学习和参考使用。