package com.admincommon.starter.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Sa-Token 路由拦截器配置
 *
 * <p>配置哪些接口需要登录才能访问，哪些接口可以匿名访问。
 * 通过路由拦截器实现统一鉴权，避免在每个 Controller 方法上加注解。</p>
 *
 * <p>鉴权规则：
 * <ul>
 *   <li>/api/auth/** — 认证接口，放行（否则无法登录）</li>
 *   <li>/doc.html, /v3/api-docs/** — API 文档，放行</li>
 *   <li>/api/** — 业务接口，需要登录</li>
 * </ul></p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Configuration
public class SaTokenConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册 Sa-Token 拦截器
        registry.addInterceptor(new SaInterceptor(handle -> {

                    // 放行：认证接口（/api/auth/**）
                    SaRouter.match("/api/auth/**")
                            .stop();  // 停止匹配，不再往后执行

                    // 放行：API 文档
                    SaRouter.match("/doc.html", "/v3/api-docs/**", "/swagger-ui/**")
                            .stop();

                    // 需登录：所有 /api/** 业务接口
                    SaRouter.match("/api/**")
                            .check(r -> StpUtil.checkLogin());

                }))
                // 拦截所有路径
                .addPathPatterns("/**");
    }
}
