package com.ruoyi.storage.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.service.IStorehouseService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓库管理Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "仓库管理")
@RestController
@RequestMapping("/storage/storehouse")
public class StorehouseController extends BaseController {
    @Resource
    private IStorehouseService storehouseService;

    @ApiOperation("查询仓库管理列表")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:list')")
    @GetMapping("/list")
    public TableDataInfo list(Storehouse storehouse) {
        startPage();
        List<Storehouse> list = storehouseService.selectStorehouseList(storehouse);
        return getDataTable(list);
    }

    @ApiOperation("导出仓库管理列表")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:export')")
    @Log(title = "仓库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Storehouse storehouse) {
        List<Storehouse> list = storehouseService.selectStorehouseList(storehouse);
        ExcelUtil<Storehouse> util = new ExcelUtil<Storehouse>(Storehouse.class);
        util.exportExcel(response, list, "仓库管理数据");
    }

    @ApiOperation("获取仓库管理详细信息")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storehouseService.selectStorehouseById(id));
    }

    @ApiOperation("新增仓库管理")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:add')")
    @Log(title = "仓库管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Storehouse storehouse) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouse.setCreateBy(username);
        storehouse.setCreateTime(nowDate);
        storehouse.setUpdateBy(username);
        storehouse.setUpdateTime(nowDate);
        return toAjax(storehouseService.insertStorehouse(storehouse));
    }

    @ApiOperation("批量新增仓库管理")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:add')")
    @Log(title = "仓库管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Storehouse> storehouseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseList).forEach(storehouse -> {
            storehouse.setCreateBy(username);
            storehouse.setCreateTime(nowDate);
            storehouse.setUpdateBy(username);
            storehouse.setUpdateTime(nowDate);
        });
        return toAjax(storehouseService.insertStorehouseBatch(storehouseList));
    }

    @ApiOperation("修改仓库管理")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:edit')")
    @Log(title = "仓库管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Storehouse storehouse) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouse.setUpdateBy(username);
        storehouse.setUpdateTime(nowDate);
        return toAjax(storehouseService.updateStorehouse(storehouse));
    }

    @ApiOperation("批量修改仓库管理")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:edit')")
    @Log(title = "仓库管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Storehouse> storehouseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseList).forEach(storehouse -> {
            storehouse.setUpdateBy(username);
            storehouse.setUpdateTime(nowDate);
        });
        return toAjax(storehouseService.updateStorehouseBatch(storehouseList));
    }

    @ApiOperation("删除仓库管理")
    @PreAuthorize("@ss.hasPermi('storage:storehouse:remove')")
    @Log(title = "仓库管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storehouseService.deleteStorehouseByIds(ids));
    }
}
