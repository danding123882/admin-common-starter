package com.admincommon.starter.common;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 分页查询统一响应
 *
 * <p>封装分页查询结果，包含分页数据和分页信息。
 * 可直接从 MyBatis-Plus 的 Page 对象转换而来。</p>
 *
 * @param <T> 数据类型
 * @author admin-common-starter
 * @since 1.0.0
 */
@Data
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当前页码 */
    private Long page;

    /** 每页条数 */
    private Long size;

    /** 总记录数 */
    private Long total;

    /** 总页数 */
    private Long pages;

    /** 数据列表 */
    private List<T> records;

    /**
     * 从 MyBatis-Plus 分页对象构建
     *
     * @param page MyBatis-Plus 分页结果
     * @param <T>  数据类型
     * @return 统一分页结果
     */
    public static <T> PageResult<T> from(com.baomidou.mybatisplus.extension.plugins.pagination.Page<T> page) {
        PageResult<T> result = new PageResult<>();
        result.setPage(page.getCurrent());
        result.setSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setPages(page.getPages());
        result.setRecords(page.getRecords());
        return result;
    }
}
