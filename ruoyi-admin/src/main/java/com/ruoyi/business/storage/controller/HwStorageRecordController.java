package com.ruoyi.business.storage.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.mashape.unirest.http.exceptions.UnirestException;
import com.ruoyi.adapter.domail.jz.GatherListQuery;
import com.ruoyi.adapter.service.JXPlatformService;
import com.ruoyi.adapter.service.JZPlatformService;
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
import com.ruoyi.business.storage.domain.HwStorageRecord;
import com.ruoyi.business.storage.service.IHwStorageRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库记录Controller
 *
 * @author hongru
 * @date 2024-09-05
 */
@Api(tags = "入库记录")
@RestController
@RequestMapping("/storage/storage_record")
public class HwStorageRecordController extends BaseController {
    @Resource
    private IHwStorageRecordService hwStorageRecordService;
    @Resource
    private JZPlatformService jZPlatformService;
    @Resource
    private JXPlatformService jxPlatformService;

    @ApiOperation("查询入库记录列表")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwStorageRecord hwStorageRecord) throws UnirestException {
        startPage();
        List<HwStorageRecord> list = hwStorageRecordService.selectHwStorageRecordList(hwStorageRecord);
        GatherListQuery query = new GatherListQuery();
        GatherListQuery.Page page = new GatherListQuery.Page();
        page.setCurrent(1);
        page.setSize(10);
        query.setPage(page);
        jxPlatformService.reportWeight();
        return getDataTable(list);
    }

    @ApiOperation("导出入库记录列表")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:export')")
    @Log(title = "入库记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwStorageRecord hwStorageRecord) {
        List<HwStorageRecord> list = hwStorageRecordService.selectHwStorageRecordList(hwStorageRecord);
        ExcelUtil<HwStorageRecord> util = new ExcelUtil<HwStorageRecord>(HwStorageRecord.class);
        util.exportExcel(response, list, "入库记录数据");
    }

    @ApiOperation("获取入库记录详细信息")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwStorageRecordService.selectHwStorageRecordById(id));
    }

    @ApiOperation("新增入库记录")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:add')")
    @Log(title = "入库记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwStorageRecord hwStorageRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwStorageRecord.setCreateBy(username);
        hwStorageRecord.setCreateTime(nowDate);
        hwStorageRecord.setUpdateBy(username);
        hwStorageRecord.setUpdateTime(nowDate);
        return toAjax(hwStorageRecordService.insertHwStorageRecord(hwStorageRecord));
    }

    @ApiOperation("批量新增入库记录")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:add')")
    @Log(title = "入库记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwStorageRecord> hwStorageRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwStorageRecordList).forEach(hwStorageRecord -> {
            hwStorageRecord.setCreateBy(username);
            hwStorageRecord.setCreateTime(nowDate);
            hwStorageRecord.setUpdateBy(username);
            hwStorageRecord.setUpdateTime(nowDate);
        });
        return toAjax(hwStorageRecordService.insertHwStorageRecordBatch(hwStorageRecordList));
    }

    @ApiOperation("修改入库记录")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:edit')")
    @Log(title = "入库记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwStorageRecord hwStorageRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwStorageRecord.setUpdateBy(username);
        hwStorageRecord.setUpdateTime(nowDate);
        return toAjax(hwStorageRecordService.updateHwStorageRecord(hwStorageRecord));
    }

    @ApiOperation("批量修改入库记录")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:edit')")
    @Log(title = "入库记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwStorageRecord> hwStorageRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwStorageRecordList).forEach(hwStorageRecord -> {
            hwStorageRecord.setUpdateBy(username);
            hwStorageRecord.setUpdateTime(nowDate);
        });
        return toAjax(hwStorageRecordService.updateHwStorageRecordBatch(hwStorageRecordList));
    }

    @ApiOperation("删除入库记录")
    @PreAuthorize("@ss.hasPermi('storage:storage_record:remove')")
    @Log(title = "入库记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwStorageRecordService.deleteHwStorageRecordByIds(ids));
    }
}
