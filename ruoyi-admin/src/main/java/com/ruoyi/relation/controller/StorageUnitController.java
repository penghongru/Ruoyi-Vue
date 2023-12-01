package com.ruoyi.relation.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.relation.domain.StorageUnit;
import com.ruoyi.relation.service.IStorageUnitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓储单位Controller
 * 
 * @author hongru
 * @date 2023-12-01
 */
@RestController
@RequestMapping("/relation/storage_unit")
public class StorageUnitController extends BaseController {
    @Resource
    private IStorageUnitService storageUnitService;

    /**
     * 查询仓储单位列表
     */
    @PreAuthorize("@ss.hasPermi('relation:storage_unit:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorageUnit storageUnit) {
        startPage();
        List<StorageUnit> list = storageUnitService.selectStorageUnitList(storageUnit);
        return getDataTable(list);
    }

    /**
     * 导出仓储单位列表
     */
    @PreAuthorize("@ss.hasPermi('relation:storage_unit:export')")
    @Log(title = "仓储单位", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorageUnit storageUnit) {
        List<StorageUnit> list = storageUnitService.selectStorageUnitList(storageUnit);
        ExcelUtil<StorageUnit> util = new ExcelUtil<StorageUnit>(StorageUnit.class);
        util.exportExcel(response, list, "仓储单位数据");
    }

    /**
     * 获取仓储单位详细信息
     */
    @PreAuthorize("@ss.hasPermi('relation:storage_unit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storageUnitService.selectStorageUnitById(id));
    }

    /**
     * 新增仓储单位
     */
    @PreAuthorize("@ss.hasPermi('relation:storage_unit:add')")
    @Log(title = "仓储单位", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorageUnit storageUnit) {
        return toAjax(storageUnitService.insertStorageUnit(storageUnit));
    }

    /**
     * 修改仓储单位
     */
    @PreAuthorize("@ss.hasPermi('relation:storage_unit:edit')")
    @Log(title = "仓储单位", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorageUnit storageUnit) {
        return toAjax(storageUnitService.updateStorageUnit(storageUnit));
    }

    /**
     * 删除仓储单位
     */
    @PreAuthorize("@ss.hasPermi('relation:storage_unit:remove')")
    @Log(title = "仓储单位", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storageUnitService.deleteStorageUnitByIds(ids));
    }
}
