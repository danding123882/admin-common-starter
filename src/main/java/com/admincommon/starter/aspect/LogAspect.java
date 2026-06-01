package com.admincommon.starter.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;

/**
 * 请求日志切面
 *
 * <p>使用 AOP 切面统一记录 Controller 层请求日志，
 * 包括请求路径、方法、参数、耗时、返回值等关键信息。
 * 便于问题排查和性能分析。</p>
 *
 * <p>日志格式：
 * <pre>
 * ===> GET /api/user/page?page=1&size=10
 * <=== 200 OK | 耗时 45ms | 返回 10 条数据
 * </pre></p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Slf4j
@Aspect
@Component
public class LogAspect {

    /**
     * 切点：所有 Controller 层的 public 方法
     */
    @Pointcut("execution(public * com.admincommon.starter..controller..*.*(..))")
    public void controllerLog() {
    }

    /**
     * 环绕通知：记录请求和响应日志
     */
    @Around("controllerLog()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        // 获取 HTTP 请求信息
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return joinPoint.proceed();
        }

        HttpServletRequest request = attributes.getRequest();
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String args = Arrays.toString(joinPoint.getArgs());

        // 打印请求日志
        log.info("===> {} {} | 参数: {}", method, uri, args);

        try {
            // 执行目标方法
            Object result = joinPoint.proceed();
            long costTime = System.currentTimeMillis() - startTime;

            // 打印成功响应日志
            log.info("<=== {} {} | 200 OK | 耗时: {}ms", method, uri, costTime);

            return result;
        } catch (Exception e) {
            long costTime = System.currentTimeMillis() - startTime;

            // 打印异常日志
            log.error("<=== {} {} | ERROR {} | 耗时: {}ms | {}", method, uri,
                    e.getClass().getSimpleName(), costTime, e.getMessage());

            throw e;  // 继续抛出，交给 GlobalExceptionHandler 处理
        }
    }
}
