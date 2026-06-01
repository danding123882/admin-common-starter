package com.admincommon.starter.module.user.entity;

import com.admincommon.starter.base.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户实体类
 *
 * <p>对应数据库 sys_user 表，继承 BaseEntity 获得通用字段。
 * 这是框架使用的最佳实践示例。</p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)  // 包含父类的 equals/hashCode
@TableName("sys_user")
public class User extends BaseEntity {

    /** 用户名 */
    private String username;

    /** 密码（BCrypt 加密存储） */
    private String password;

    /** 昵称 */
    private String nickname;

    /** 手机号 */
    private String phone;

    /** 邮箱 */
    private String email;

    /** 状态：0=禁用, 1=启用 */
    private Integer status;
}
