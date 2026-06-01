package com.admincommon.starter.base;

import com.admincommon.starter.common.PageResult;
import com.admincommon.starter.common.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 通用 Controller 基类
 *
 * <p>封装了增删改查基础接口，子类只需指定对应的 Service 即可获得完整的 CRUD 能力。
 * 采用泛型设计，S 为 Service 类型，T 为实体类型。</p>
 *
 * <p>使用示例：
 * <pre>{@code
 * @RestController
 * @RequestMapping("/api/user")
 * public class UserController extends BaseController<UserService, User> {
 *     // 自动拥有增删改查接口，无需再写
 * }
 * }</pre></p>
 *
 * @param <S> Service 类型（需继承 IService<T>）
 * @param <T> 实体类型
 * @author admin-common-starter
 * @since 1.0.0
 */
public abstract class BaseController<S extends IService<T>, T extends BaseEntity> {

    @Autowired
    protected S baseService;

    /**
     * 根据 ID 查询单条记录
     *
     * @param id 主键 ID
     * @return 实体对象
     */
    @GetMapping("/{id}")
    public Result<T> getById(@PathVariable Long id) {
        T entity = baseService.getById(id);
        return entity != null ? Result.success(entity) : Result.success();
    }

    /**
     * 分页查询
     *
     * @param page  当前页码（默认 1）
     * @param size  每页条数（默认 10）
     * @return 分页结果
     */
    @GetMapping("/page")
    public Result<PageResult<T>> page(@RequestParam(defaultValue = "1") Long page,
                                       @RequestParam(defaultValue = "10") Long size) {
        Page<T> pageResult = baseService.page(new Page<>(page, size));
        return Result.success(PageResult.from(pageResult));
    }

    /**
     * 查询所有记录（慎用，数据量大时建议分页）
     *
     * @return 所有记录列表
     */
    @GetMapping("/list")
    public Result<List<T>> list() {
        List<T> list = baseService.list();
        return Result.success(list);
    }

    /**
     * 新增记录
     *
     * @param entity 实体对象
     * @return 操作结果
     */
    @PostMapping
    public Result<Void> save(@RequestBody @Valid T entity) {
        baseService.save(entity);
        return Result.success();
    }

    /**
     * 根据 ID 更新记录
     *
     * @param entity 实体对象（必须包含 ID）
     * @return 操作结果
     */
    @PutMapping
    public Result<Void> update(@RequestBody @Valid T entity) {
        baseService.updateById(entity);
        return Result.success();
    }

    /**
     * 根据 ID 删除记录（逻辑删除）
     *
     * @param id 主键 ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        baseService.removeById(id);
        return Result.success();
    }
}
