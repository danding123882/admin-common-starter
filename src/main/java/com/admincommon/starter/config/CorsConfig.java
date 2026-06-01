package com.admincommon.starter.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 跨域配置
 *
 * <p>解决前后端分离场景下的跨域请求问题。
 * 开发环境允许所有来源，生产环境应限制为具体域名。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许携带 Cookie（配合 Sa-Token 使用）
        config.setAllowCredentials(true);
        // 开发环境：允许所有来源（生产环境应限制为具体域名）
        config.addAllowedOriginPattern(CorsConfiguration.ALL);
        // 允许所有请求头
        config.addAllowedHeader(CorsConfiguration.ALL);
        // 允许所有请求方法
        config.addAllowedMethod(CorsConfiguration.ALL);
        // 预检请求缓存时间：1 小时
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有路径应用跨域配置
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
