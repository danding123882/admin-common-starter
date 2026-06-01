package com.admincommon.starter.auth;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.admincommon.starter.common.Result;
import com.admincommon.starter.common.ResultCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 登录认证控制器
 *
 * <p>提供登录、退出、Token 校验等认证相关接口。
 * 实际项目中应接入数据库校验用户名和密码。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证管理", description = "登录、退出、Token 校验接口")
public class AuthController {

    /**
     * 用户登录
     *
     * <p>校验用户名和密码，成功后返回 Sa-Token 生成的 Token 信息。</p>
     *
     * @param loginDTO 登录请求体
     * @return Token 信息（tokenName + tokenValue）
     */
    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public Result<SaTokenInfo> login(@RequestBody @jakarta.validation.Valid LoginDTO loginDTO) {
        // TODO: 实际项目应从数据库查询用户并校验密码
        // 这里作为示例：admin / 123456 可以登录成功
        if ("admin".equals(loginDTO.getUsername())
                && "123456".equals(loginDTO.getPassword())) {

            // 登录：将用户 ID 写入 Session
            StpUtil.login(1);

            // 获取 Token 信息并返回
            SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
            log.info("用户登录成功：username={}, token={}", loginDTO.getUsername(), tokenInfo.getTokenValue());
            return Result.success("登录成功", tokenInfo);
        }

        return Result.error(ResultCode.PASSWORD_ERROR);
    }

    /**
     * 用户退出
     *
     * <p>注销当前会话，Token 将立即失效。</p>
     *
     * @return 操作结果
     */
    @PostMapping("/logout")
    @Operation(summary = "用户退出")
    public Result<Void> logout() {
        StpUtil.logout();
        log.info("用户已退出：loginId={}", StpUtil.getLoginIdDefaultNull());
        return Result.success();
    }

    /**
     * 校验当前登录状态
     *
     * <p>前端可在页面初始化时调用此接口，判断用户是否已登录。</p>
     *
     * @return 是否已登录
     */
    @GetMapping("/check")
    @Operation(summary = "校验登录状态")
    public Result<Boolean> checkLogin() {
        boolean isLogin = StpUtil.isLogin();
        return Result.success(isLogin);
    }

    /**
     * 获取当前登录用户 ID
     *
     * @return 当前用户 ID
     */
    @GetMapping("/current-user-id")
    @Operation(summary = "获取当前登录用户ID")
    public Result<String> currentUserId() {
        String loginId = StpUtil.getLoginIdAsString();
        return Result.success(loginId);
    }

    // ==================== 内部 DTO ====================

    /**
     * 登录请求体
     */
    @Data
    static class LoginDTO {
        @NotBlank(message = "用户名不能为空")
        @Parameter(description = "用户名", example = "admin")
        private String username;

        @NotBlank(message = "密码不能为空")
        @Parameter(description = "密码", example = "123456")
        private String password;
    }
}
