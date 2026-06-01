package com.admincommon.starter.exception;

import com.admincommon.starter.common.ResultCode;
import lombok.Getter;

/**
 * 业务异常类
 *
 * <p>用于在业务代码中主动抛出异常，由全局异常处理器统一捕获并转换为前端可识别的响应格式。
 * 继承 RuntimeException，不强制 try-catch，保持代码简洁。</p>
 *
 * <p>使用示例：
 * <pre>{@code
 * if (user == null) {
 *     throw new BusinessException(ResultCode.USER_NOT_EXIST);
 * }
 * }</pre></p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Getter
public class BusinessException extends RuntimeException {

    /** 错误码 */
    private final Integer code;

    /**
     * 使用预定义状态码构造
     *
     * @param resultCode 预定义状态码
     */
    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }

    /**
     * 使用预定义状态码 + 自定义消息构造
     *
     * @param resultCode 预定义状态码
     * @param message    自定义错误消息
     */
    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
    }

    /**
     * 使用自定义状态码 + 消息构造
     *
     * @param code    自定义状态码
     * @param message 自定义错误消息
     */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
