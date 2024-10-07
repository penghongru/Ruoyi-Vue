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
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库记录Controller
 * 
 * @author hongru
 * @date 2024-10-01
 */
@Api(tags = "入库记录")
@RestController
@RequestMapping("/business/warehouse_record")
public class WarehouseRecordController extends BaseController {
    @Resource
    private IWarehouseRecordService warehouseRecordService;

    @ApiOperation("查询入库记录列表")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(WarehouseRecord warehouseRecord) {
        startPage();
        List<WarehouseRecord> list = warehouseRecordService.selectWarehouseRecordList(warehouseRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出入库记录列表")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:export')")
    @Log(title = "入库记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WarehouseRecord warehouseRecord) {
        List<WarehouseRecord> list = warehouseRecordService.selectWarehouseRecordList(warehouseRecord);
        ExcelUtil<WarehouseRecord> util = new ExcelUtil<WarehouseRecord>(WarehouseRecord.class);
        util.exportExcel(response, list, "入库记录数据");
    }

    @ApiOperation("获取入库记录详细信息")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(warehouseRecordService.selectWarehouseRecordById(id));
    }

    @ApiOperation("新增入库记录")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:add')")
    @Log(title = "入库记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WarehouseRecord warehouseRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        warehouseRecord.setCreateBy(username);
        warehouseRecord.setCreateTime(nowDate);
        warehouseRecord.setUpdateBy(username);
        warehouseRecord.setUpdateTime(nowDate);
        return toAjax(warehouseRecordService.insertWarehouseRecord(warehouseRecord));
    }

    @ApiOperation("批量新增入库记录")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:add')")
    @Log(title = "入库记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<WarehouseRecord> warehouseRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(warehouseRecordList).forEach(warehouseRecord -> {
            warehouseRecord.setCreateBy(username);
            warehouseRecord.setCreateTime(nowDate);
            warehouseRecord.setUpdateBy(username);
            warehouseRecord.setUpdateTime(nowDate);
        });
        return toAjax(warehouseRecordService.insertWarehouseRecordBatch(warehouseRecordList));
    }

    @ApiOperation("修改入库记录")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:edit')")
    @Log(title = "入库记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WarehouseRecord warehouseRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        warehouseRecord.setUpdateBy(username);
        warehouseRecord.setUpdateTime(nowDate);
        return toAjax(warehouseRecordService.updateWarehouseRecord(warehouseRecord));
    }

    @ApiOperation("批量修改入库记录")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:edit')")
    @Log(title = "入库记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<WarehouseRecord> warehouseRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(warehouseRecordList).forEach(warehouseRecord -> {
            warehouseRecord.setUpdateBy(username);
            warehouseRecord.setUpdateTime(nowDate);
        });
        return toAjax(warehouseRecordService.updateWarehouseRecordBatch(warehouseRecordList));
    }

    @ApiOperation("删除入库记录")
    @PreAuthorize("@ss.hasPermi('business:warehouse_record:remove')")
    @Log(title = "入库记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(warehouseRecordService.deleteWarehouseRecordByIds(ids));
    }
}
