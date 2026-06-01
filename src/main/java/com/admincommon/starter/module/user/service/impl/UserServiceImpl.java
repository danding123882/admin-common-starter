package com.admincommon.starter.module.user.service.impl;

import com.admincommon.starter.module.user.entity.User;
import com.admincommon.starter.module.user.mapper.UserMapper;
import com.admincommon.starter.module.user.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 用户 Service 实现类
 *
 * <p>继承 MyBatis-Plus 的 ServiceImpl，自动获得 CRUD 实现。
 * 只写 MyBatis-Plus 无法自动生成的业务方法。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getByUsername(String username) {
        // LambdaQueryWrapper：类型安全的查询条件构造器
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return this.getOne(wrapper);
    }
}
