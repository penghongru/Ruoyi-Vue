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
import com.ruoyi.storage.domain.StorehouseContainer;
import com.ruoyi.storage.service.IStorehouseContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 在库集装箱Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "在库集装箱")
@RestController
@RequestMapping("/business/storehouse_container")
public class StorehouseContainerController extends BaseController {
    @Resource
    private IStorehouseContainerService storehouseContainerService;

    @ApiOperation("查询在库集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorehouseContainer storehouseContainer) {
        startPage();
        List<StorehouseContainer> list = storehouseContainerService.selectStorehouseContainerList(storehouseContainer);
        return getDataTable(list);
    }

    @ApiOperation("导出在库集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:export')")
    @Log(title = "在库集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorehouseContainer storehouseContainer) {
        List<StorehouseContainer> list = storehouseContainerService.selectStorehouseContainerList(storehouseContainer);
        ExcelUtil<StorehouseContainer> util = new ExcelUtil<StorehouseContainer>(StorehouseContainer.class);
        util.exportExcel(response, list, "在库集装箱数据");
    }

    @ApiOperation("获取在库集装箱详细信息")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storehouseContainerService.selectStorehouseContainerById(id));
    }

    @ApiOperation("新增在库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:add')")
    @Log(title = "在库集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorehouseContainer storehouseContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseContainer.setCreateBy(username);
        storehouseContainer.setCreateTime(nowDate);
        storehouseContainer.setUpdateBy(username);
        storehouseContainer.setUpdateTime(nowDate);
        return toAjax(storehouseContainerService.insertStorehouseContainer(storehouseContainer));
    }

    @ApiOperation("批量新增在库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:add')")
    @Log(title = "在库集装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorehouseContainer> storehouseContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseContainerList).forEach(storehouseContainer -> {
            storehouseContainer.setCreateBy(username);
            storehouseContainer.setCreateTime(nowDate);
            storehouseContainer.setUpdateBy(username);
            storehouseContainer.setUpdateTime(nowDate);
        });
        return toAjax(storehouseContainerService.insertStorehouseContainerBatch(storehouseContainerList));
    }

    @ApiOperation("修改在库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:edit')")
    @Log(title = "在库集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorehouseContainer storehouseContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseContainer.setUpdateBy(username);
        storehouseContainer.setUpdateTime(nowDate);
        return toAjax(storehouseContainerService.updateStorehouseContainer(storehouseContainer));
    }

    @ApiOperation("批量修改在库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:edit')")
    @Log(title = "在库集装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorehouseContainer> storehouseContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseContainerList).forEach(storehouseContainer -> {
            storehouseContainer.setUpdateBy(username);
            storehouseContainer.setUpdateTime(nowDate);
        });
        return toAjax(storehouseContainerService.updateStorehouseContainerBatch(storehouseContainerList));
    }

    @ApiOperation("删除在库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storehouse_container:remove')")
    @Log(title = "在库集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storehouseContainerService.deleteStorehouseContainerByIds(ids));
    }
}
