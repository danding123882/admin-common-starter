package com.admincommon.starter.auth;

import cn.dev33.satoken.stp.StpInterface;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Sa-Token 权限与角色加载接口实现
 *
 * <p>Sa-Token 每次鉴权时会调用此类获取当前用户的权限码和角色列表。
 * 实际项目中应从数据库查询，此处给出标准实现骨架。</p>
 *
 * <p>接入步骤：
 * <ol>
 *   <li>替换 getPermissionList 中的模拟数据为数据库查询</li>
 *   <li>替换 getRoleList 中的模拟数据为数据库查询</li>
 * </ol></p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Component
public class StpInterfaceImpl implements StpInterface {

    /**
     * 获取用户权限码列表
     *
     * <p>示例返回：["user:list", "user:add", "user:edit", "user:delete"]</p>
     *
     * @param loginId   登录 ID（即登录时传入的 userId）
     * @param loginType 登录类型
     * @return 权限码列表
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        // TODO: 实际项目应从数据库查询用户拥有的权限
        // 示例：从 role_menu 关联表查出用户的权限标识
        List<String> permissions = new ArrayList<>();

        // 模拟：超级管理员拥有所有权限
        if ("1".equals(String.valueOf(loginId))) {
            permissions.add("user:list");
            permissions.add("user:add");
            permissions.add("user:edit");
            permissions.add("user:delete");
            permissions.add("role:list");
            permissions.add("role:add");
            permissions.add("role:edit");
            permissions.add("role:delete");
        }

        return permissions;
    }

    /**
     * 获取用户角色列表
     *
     * <p>示例返回：["admin", "user"]</p>
     *
     * @param loginId   登录 ID
     * @param loginType 登录类型
     * @return 角色标识列表
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        // TODO: 实际项目应从数据库查询用户拥有的角色
        List<String> roles = new ArrayList<>();

        // 模拟：ID=1 的用户是超级管理员
        if ("1".equals(String.valueOf(loginId))) {
            roles.add("admin");
        } else {
            roles.add("user");
        }

        return roles;
    }
}
