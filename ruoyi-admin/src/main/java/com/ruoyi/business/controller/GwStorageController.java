package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.GwStorage;
import com.ruoyi.business.service.IGwStorageService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出入库Controller
 *
 * @author hongru
 * @date 2024-07-17
 */
@Api(tags = "出入库")
@RestController
@RequestMapping("/business/storage")
public class GwStorageController extends BaseController {
    @Resource
    private IGwStorageService gwStorageService;

    @ApiOperation("查询出入库列表")
    @PreAuthorize("@ss.hasPermi('business:storage:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwStorage gwStorage) {
        startPage();
        List<GwStorage> list = gwStorageService.selectGwStorageList(gwStorage);
        return getDataTable(list);
    }

    @ApiOperation("导出出入库列表")
    @PreAuthorize("@ss.hasPermi('business:storage:export')")
    @Log(title = "出入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwStorage gwStorage) {
        List<GwStorage> list = gwStorageService.selectGwStorageList(gwStorage);
        ExcelUtil<GwStorage> util = new ExcelUtil<GwStorage>(GwStorage.class);
        util.exportExcel(response, list, "出入库数据");
    }

    @ApiOperation("获取出入库详细信息")
    @PreAuthorize("@ss.hasPermi('business:storage:query')")
    @GetMapping(value = "/{storageId}")
    public AjaxResult getInfo(@PathVariable("storageId") Long storageId) {
        return success(gwStorageService.selectGwStorageByStorageId(storageId));
    }

    @ApiOperation("新增出入库")
    @PreAuthorize("@ss.hasPermi('business:storage:add')")
    @Log(title = "出入库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwStorage gwStorage) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwStorage.setCreateBy(username);
        gwStorage.setCreateTime(nowDate);
        gwStorage.setUpdateBy(username);
        gwStorage.setUpdateTime(nowDate);
        return toAjax(gwStorageService.insertGwStorage(gwStorage));
    }

    @ApiOperation("批量新增出入库")
    @PreAuthorize("@ss.hasPermi('business:storage:add')")
    @Log(title = "出入库", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwStorage> gwStorageList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwStorageList).forEach(gwStorage -> {
            gwStorage.setCreateBy(username);
            gwStorage.setCreateTime(nowDate);
            gwStorage.setUpdateBy(username);
            gwStorage.setUpdateTime(nowDate);
        });
        return toAjax(gwStorageService.insertGwStorageBatch(gwStorageList));
    }

    @ApiOperation("修改出入库")
    @PreAuthorize("@ss.hasPermi('business:storage:edit')")
    @Log(title = "出入库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwStorage gwStorage) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwStorage.setUpdateBy(username);
        gwStorage.setUpdateTime(nowDate);
        return toAjax(gwStorageService.updateGwStorage(gwStorage));
    }

    @ApiOperation("批量修改出入库")
    @PreAuthorize("@ss.hasPermi('business:storage:edit')")
    @Log(title = "出入库", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwStorage> gwStorageList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwStorageList).forEach(gwStorage -> {
            gwStorage.setUpdateBy(username);
            gwStorage.setUpdateTime(nowDate);
        });
        return toAjax(gwStorageService.updateGwStorageBatch(gwStorageList));
    }

    @ApiOperation("删除出入库")
    @PreAuthorize("@ss.hasPermi('business:storage:remove')")
    @Log(title = "出入库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{storageIds}")
    public AjaxResult remove(@PathVariable Long[] storageIds) {
        return toAjax(gwStorageService.deleteGwStorageByStorageIds(storageIds));
    }
}
