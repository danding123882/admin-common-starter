package com.admincommon.starter.module.user.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.admincommon.starter.base.BaseController;
import com.admincommon.starter.common.Result;
import com.admincommon.starter.module.user.entity.User;
import com.admincommon.starter.module.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 *
 * <p>继承 BaseController<UserService, User> 自动获得增删改查接口。
 * 使用 @SaCheckPermission 注解实现接口级权限控制。</p>
 *
 * <p>关键注解说明：
 * <ul>
 *   <li>@SaCheckPermission("user:list") — 需要有 user:list 权限</li>
 *   <li>@SaCheckPermission("user:add")  — 需要有 user:add 权限</li>
 *   <li>@SaCheckRole("admin")           — 需要有 admin 角色</li>
 * </ul></p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/user")
@Tag(name = "用户管理", description = "用户增删改查接口")
public class UserController extends BaseController<UserService, User> {

    /**
     * 根据用户名查询用户
     *
     * <p>演示自定义业务接口的写法。需要 user:list 权限。</p>
     *
     * @param username 用户名
     * @return 用户信息
     */
    @GetMapping("/by-username/{username}")
    @SaCheckPermission("user:list")
    @Operation(summary = "根据用户名查询用户")
    public Result<User> getByUsername(@PathVariable String username) {
        User user = baseService.getByUsername(username);
        return Result.success(user);
    }
}
