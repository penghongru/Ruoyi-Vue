package com.ruoyi.business.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.google.common.collect.ImmutableMap;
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
import com.ruoyi.business.domain.GwFactoryMaterIoRecord;
import com.ruoyi.business.service.IGwFactoryMaterIoRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 工厂生产物料出入库记录Controller
 *
 * @author hongru
 * @date 2025-02-15
 */
@Api(tags = "工厂生产物料出入库记录")
@RestController
@RequestMapping("/business/factory_mater_io_record")
public class GwFactoryMaterIoRecordController extends BaseController {
    @Resource
    private IGwFactoryMaterIoRecordService gwFactoryMaterIoRecordService;

    @ApiOperation("查询工厂生产物料出入库记录列表")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        startPage();
        List<GwFactoryMaterIoRecord> list = gwFactoryMaterIoRecordService.selectGwFactoryMaterIoRecordList(gwFactoryMaterIoRecord);
        return getDataTable(list, ImmutableMap.of(
                "income", gwFactoryMaterIoRecordService.sumIncome(gwFactoryMaterIoRecord),
                "outgo", gwFactoryMaterIoRecordService.sumOutgo(gwFactoryMaterIoRecord),
                "returned", gwFactoryMaterIoRecordService.sumReturned(gwFactoryMaterIoRecord),
                "stock", gwFactoryMaterIoRecordService.sumStock(gwFactoryMaterIoRecord),
                "value", gwFactoryMaterIoRecordService.sumValue(gwFactoryMaterIoRecord)
        ));
    }

    @ApiOperation("导出工厂生产物料出入库记录列表")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:export')")
    @Log(title = "工厂生产物料出入库记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        List<GwFactoryMaterIoRecord> list = gwFactoryMaterIoRecordService.selectGwFactoryMaterIoRecordList(gwFactoryMaterIoRecord);
        ExcelUtil<GwFactoryMaterIoRecord> util = new ExcelUtil<GwFactoryMaterIoRecord>(GwFactoryMaterIoRecord.class);
        util.exportExcel(response, list, "工厂生产物料出入库记录数据");
    }

    @ApiOperation("获取工厂生产物料出入库记录详细信息")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(gwFactoryMaterIoRecordService.selectGwFactoryMaterIoRecordById(id));
    }

    @ApiOperation("新增工厂生产物料出入库记录")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:add')")
    @Log(title = "工厂生产物料出入库记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwFactoryMaterIoRecord.setCreateBy(username);
        gwFactoryMaterIoRecord.setCreateTime(nowDate);
        gwFactoryMaterIoRecord.setUpdateBy(username);
        gwFactoryMaterIoRecord.setUpdateTime(nowDate);
        return toAjax(gwFactoryMaterIoRecordService.insertGwFactoryMaterIoRecord(gwFactoryMaterIoRecord));
    }

    @ApiOperation("批量新增工厂生产物料出入库记录")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:add')")
    @Log(title = "工厂生产物料出入库记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwFactoryMaterIoRecord> gwFactoryMaterIoRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwFactoryMaterIoRecordList).forEach(gwFactoryMaterIoRecord -> {
            gwFactoryMaterIoRecord.setCreateBy(username);
            gwFactoryMaterIoRecord.setCreateTime(nowDate);
            gwFactoryMaterIoRecord.setUpdateBy(username);
            gwFactoryMaterIoRecord.setUpdateTime(nowDate);
        });
        return toAjax(gwFactoryMaterIoRecordService.insertGwFactoryMaterIoRecordBatch(gwFactoryMaterIoRecordList));
    }

    @ApiOperation("修改工厂生产物料出入库记录")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:edit')")
    @Log(title = "工厂生产物料出入库记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwFactoryMaterIoRecord.setUpdateBy(username);
        gwFactoryMaterIoRecord.setUpdateTime(nowDate);
        return toAjax(gwFactoryMaterIoRecordService.updateGwFactoryMaterIoRecord(gwFactoryMaterIoRecord));
    }

    @ApiOperation("批量修改工厂生产物料出入库记录")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:edit')")
    @Log(title = "工厂生产物料出入库记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwFactoryMaterIoRecord> gwFactoryMaterIoRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwFactoryMaterIoRecordList).forEach(gwFactoryMaterIoRecord -> {
            gwFactoryMaterIoRecord.setUpdateBy(username);
            gwFactoryMaterIoRecord.setUpdateTime(nowDate);
        });
        return toAjax(gwFactoryMaterIoRecordService.updateGwFactoryMaterIoRecordBatch(gwFactoryMaterIoRecordList));
    }

    @ApiOperation("删除工厂生产物料出入库记录")
    @PreAuthorize("@ss.hasPermi('business:factory_mater_io_record:remove')")
    @Log(title = "工厂生产物料出入库记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(gwFactoryMaterIoRecordService.deleteGwFactoryMaterIoRecordByIds(ids));
    }
}
