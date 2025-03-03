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
import com.ruoyi.storage.domain.StorageContainer;
import com.ruoyi.storage.service.IStorageContainerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库集装箱Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "入库集装箱")
@RestController
@RequestMapping("/business/storage_container")
public class StorageContainerController extends BaseController {
    @Resource
    private IStorageContainerService storageContainerService;

    @ApiOperation("查询入库集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:storage_container:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorageContainer storageContainer) {
        startPage();
        List<StorageContainer> list = storageContainerService.selectStorageContainerList(storageContainer);
        return getDataTable(list);
    }

    @ApiOperation("导出入库集装箱列表")
    @PreAuthorize("@ss.hasPermi('business:storage_container:export')")
    @Log(title = "入库集装箱", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorageContainer storageContainer) {
        List<StorageContainer> list = storageContainerService.selectStorageContainerList(storageContainer);
        ExcelUtil<StorageContainer> util = new ExcelUtil<StorageContainer>(StorageContainer.class);
        util.exportExcel(response, list, "入库集装箱数据");
    }

    @ApiOperation("获取入库集装箱详细信息")
    @PreAuthorize("@ss.hasPermi('business:storage_container:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storageContainerService.selectStorageContainerById(id));
    }

    @ApiOperation("新增入库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storage_container:add')")
    @Log(title = "入库集装箱", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorageContainer storageContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageContainer.setCreateBy(username);
        storageContainer.setCreateTime(nowDate);
        storageContainer.setUpdateBy(username);
        storageContainer.setUpdateTime(nowDate);
        return toAjax(storageContainerService.insertStorageContainer(storageContainer));
    }

    @ApiOperation("批量新增入库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storage_container:add')")
    @Log(title = "入库集装箱", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorageContainer> storageContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageContainerList).forEach(storageContainer -> {
            storageContainer.setCreateBy(username);
            storageContainer.setCreateTime(nowDate);
            storageContainer.setUpdateBy(username);
            storageContainer.setUpdateTime(nowDate);
        });
        return toAjax(storageContainerService.insertStorageContainerBatch(storageContainerList));
    }

    @ApiOperation("修改入库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storage_container:edit')")
    @Log(title = "入库集装箱", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorageContainer storageContainer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageContainer.setUpdateBy(username);
        storageContainer.setUpdateTime(nowDate);
        return toAjax(storageContainerService.updateStorageContainer(storageContainer));
    }

    @ApiOperation("批量修改入库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storage_container:edit')")
    @Log(title = "入库集装箱", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorageContainer> storageContainerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageContainerList).forEach(storageContainer -> {
            storageContainer.setUpdateBy(username);
            storageContainer.setUpdateTime(nowDate);
        });
        return toAjax(storageContainerService.updateStorageContainerBatch(storageContainerList));
    }

    @ApiOperation("删除入库集装箱")
    @PreAuthorize("@ss.hasPermi('business:storage_container:remove')")
    @Log(title = "入库集装箱", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storageContainerService.deleteStorageContainerByIds(ids));
    }
}
