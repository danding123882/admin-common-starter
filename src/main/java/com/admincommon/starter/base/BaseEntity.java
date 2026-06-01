package com.admincommon.starter.base;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 实体类基类
 *
 * <p>所有数据库实体类继承此类，自动拥有以下通用字段。
 * 配合 MyBatis-Plus 的自动填充功能，无需手动设置创建时间等字段。</p>
 *
 * <p>使用示例：
 * <pre>{@code
 * @Data
 * @TableName("sys_user")
 * public class User extends BaseEntity {
 *     private String username;
 *     private String password;
 * }
 * }</pre></p>
 *
 * @author admin-common-starter
 * @since 1.0.0
 */
@Data
public abstract class BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 ID（自增） */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 创建时间（插入时自动填充） */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间（插入和更新时自动填充） */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /** 逻辑删除标识（0=未删除, 1=已删除） */
    @TableLogic
    private Integer deleted;
}
