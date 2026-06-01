package com.admincommon.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目启动类
 *
 * <p>admin-common-starter：基于 Spring Boot 的通用后台管理快速开发框架。
 * 集成 Sa-Token 认证授权、MyBatis-Plus 数据持久化、Redis 缓存等常用功能，
 * 提供开箱即用的后台管理系统基础能力。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@SpringBootApplication
public class AdminCommonStarterApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdminCommonStarterApplication.class, args);
        System.out.println("""

                ╔══════════════════════════════════════════════════╗
                ║   admin-common-starter 启动成功！               ║
                ║   API 文档：http://localhost:8080/doc.html     ║
                ╚══════════════════════════════════════════════════╝
                """);
    }
}
