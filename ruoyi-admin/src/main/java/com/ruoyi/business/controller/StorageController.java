package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.basic.service.IHwPlatformConfigService;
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
import com.ruoyi.business.domain.Storage;
import com.ruoyi.business.service.IStorageService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 贮存Controller
 *
 * @author hongru
 * @date 2024-10-01
 */
@Api(tags = "贮存")
@RestController
@RequestMapping("/business/storage")
public class StorageController extends BaseController {
    @Resource
    private IStorageService storageService;
    @Resource
    private IHwPlatformConfigService platformConfigService;

    @ApiOperation("查询贮存列表")
    @PreAuthorize("@ss.hasPermi('business:storage:list')")
    @GetMapping("/list")
    public TableDataInfo list(Storage storage) {
        storage.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
        startPage();
        List<Storage> list = storageService.selectStorageList(storage);
        return getDataTable(list);
    }

    @ApiOperation("导出贮存列表")
    @PreAuthorize("@ss.hasPermi('business:storage:export')")
    @Log(title = "贮存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Storage storage) {
        List<Storage> list = storageService.selectStorageList(storage);
        ExcelUtil<Storage> util = new ExcelUtil<Storage>(Storage.class);
        util.exportExcel(response, list, "贮存数据");
    }

    @ApiOperation("获取贮存详细信息")
    @PreAuthorize("@ss.hasPermi('business:storage:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storageService.selectStorageById(id));
    }

    @ApiOperation("新增贮存")
    @PreAuthorize("@ss.hasPermi('business:storage:add')")
    @Log(title = "贮存", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Storage storage) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storage.setCreateBy(username);
        storage.setCreateTime(nowDate);
        storage.setUpdateBy(username);
        storage.setUpdateTime(nowDate);
        return toAjax(storageService.insertStorage(storage));
    }

    @ApiOperation("批量新增贮存")
    @PreAuthorize("@ss.hasPermi('business:storage:add')")
    @Log(title = "贮存", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Storage> storageList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageList).forEach(storage -> {
            storage.setCreateBy(username);
            storage.setCreateTime(nowDate);
            storage.setUpdateBy(username);
            storage.setUpdateTime(nowDate);
        });
        return toAjax(storageService.insertStorageBatch(storageList));
    }

    @ApiOperation("修改贮存")
    @PreAuthorize("@ss.hasPermi('business:storage:edit')")
    @Log(title = "贮存", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Storage storage) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storage.setUpdateBy(username);
        storage.setUpdateTime(nowDate);
        return toAjax(storageService.updateStorage(storage));
    }

    @ApiOperation("批量修改贮存")
    @PreAuthorize("@ss.hasPermi('business:storage:edit')")
    @Log(title = "贮存", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Storage> storageList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageList).forEach(storage -> {
            storage.setUpdateBy(username);
            storage.setUpdateTime(nowDate);
        });
        return toAjax(storageService.updateStorageBatch(storageList));
    }

    @ApiOperation("删除贮存")
    @PreAuthorize("@ss.hasPermi('business:storage:remove')")
    @Log(title = "贮存", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storageService.deleteStorageByIds(ids));
    }
}
