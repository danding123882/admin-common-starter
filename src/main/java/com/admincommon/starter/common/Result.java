package com.admincommon.starter.common;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 统一响应体
 *
 * <p>所有接口返回统一使用此类包装，前端可据此做统一拦截处理。
 * 包含三个核心字段：code（状态码）、message（提示信息）、data（业务数据）。</p>
 *
 * <p>使用示例：
 * <pre>{@code
 * // 成功返回
 * return Result.success(user);
 *
 * // 失败返回
 * return Result.error(ResultCode.PASSWORD_ERROR);
 *
 * // 链式调用
 * return Result.success().message("登录成功").data(tokenInfo);
 * }</pre></p>
 *
 * @param <T> 业务数据类型
 * @author admin-common-starter
 * @since 1.0.0
 */
@Data
@NoArgsConstructor
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 状态码 */
    private Integer code;

    /** 提示信息 */
    private String message;

    /** 业务数据 */
    private T data;

    /** 时间戳 */
    private Long timestamp;

    // ==================== 构造方法 ====================

    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }

    // ==================== 静态工厂方法：成功 ====================

    /** 成功（无数据） */
    public static <T> Result<T> success() {
        return new Result<>(ResultCode.SUCCESS.getCode(),
                ResultCode.SUCCESS.getMessage(), null);
    }

    /** 成功（带数据） */
    public static <T> Result<T> success(T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(),
                ResultCode.SUCCESS.getMessage(), data);
    }

    /** 成功（自定义消息 + 数据） */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(ResultCode.SUCCESS.getCode(), message, data);
    }

    // ==================== 静态工厂方法：失败 ====================

    /** 失败（使用预定义状态码） */
    public static <T> Result<T> error(ResultCode resultCode) {
        return new Result<>(resultCode.getCode(), resultCode.getMessage(), null);
    }

    /** 失败（自定义消息） */
    public static <T> Result<T> error(ResultCode resultCode, String message) {
        return new Result<>(resultCode.getCode(), message, null);
    }

    /** 失败（自定义状态码 + 消息） */
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    // ==================== 链式方法 ====================

    /** 链式设置提示信息 */
    public Result<T> message(String message) {
        this.message = message;
        return this;
    }

    /** 链式设置业务数据 */
    public Result<T> data(T data) {
        this.data = data;
        return this;
    }

    // ==================== 快捷判断 ====================

    /** 是否成功（状态码 200） */
    public boolean isSuccess() {
        return this.code != null
                && this.code.equals(ResultCode.SUCCESS.getCode());
    }
}
