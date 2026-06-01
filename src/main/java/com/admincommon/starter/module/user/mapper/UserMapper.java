package com.admincommon.starter.module.user.mapper;

import com.admincommon.starter.module.user.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口
 *
 * <p>继承 MyBatis-Plus 的 BaseMapper，自动获得 CRUD 方法。
 * 无需写 XML，除非有复杂联表查询。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    // BaseMapper 已提供：insert, deleteById, updateById, selectById, selectList 等方法
    // 复杂查询可在下面自定义
}
