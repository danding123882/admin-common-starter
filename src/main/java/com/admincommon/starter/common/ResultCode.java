package com.admincommon.starter.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一响应状态码枚举
 *
 * <p>规范项目中所有接口的返回状态码，便于前端统一处理。
 * 状态码设计遵循 HTTP 语义，200 表示成功，4xx 客户端错误，5xx 服务端错误。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    /* ==================== 成功 ==================== */
    SUCCESS(200, "操作成功"),

    /* ==================== 客户端错误 4xx ==================== */
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方式错误"),
    CONFLICT(409, "数据冲突"),

    /* ==================== 服务端错误 5xx ==================== */
    INTERNAL_ERROR(500, "服务器内部错误"),
    SERVICE_UNAVAILABLE(503, "服务暂不可用"),

    /* ==================== 业务错误 1xxx ==================== */
    USER_NOT_EXIST(1001, "用户不存在"),
    PASSWORD_ERROR(1002, "密码错误"),
    ACCOUNT_DISABLED(1003, "账号已被禁用"),
    DUPLICATE_USERNAME(1004, "用户名已存在"),
    ;

    /** 状态码 */
    private final int code;

    /** 状态描述 */
    private final String message;
}
