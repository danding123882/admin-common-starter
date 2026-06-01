package com.admincommon.starter.module.user.service;

import com.admincommon.starter.module.user.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户 Service 接口
 *
 * <p>继承 MyBatis-Plus 的 IService，自动获得 CRUD 方法。
 * 业务方法在此定义，实现在 UserServiceImpl 中。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
public interface UserService extends IService<User> {

    /**
     * 根据用户名查询用户
     *
     * @param username 用户名
     * @return 用户实体，不存在返回 null
     */
    User getByUsername(String username);
}
