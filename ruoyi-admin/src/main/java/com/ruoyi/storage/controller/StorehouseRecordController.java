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
import com.ruoyi.storage.domain.StorehouseRecord;
import com.ruoyi.storage.service.IStorehouseRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出入库明细Controller
 * 
 * @author hongru
 * @date 2025-03-04
 */
@Api(tags = "出入库明细")
@RestController
@RequestMapping("/business/storehouse_record")
public class StorehouseRecordController extends BaseController {
    @Resource
    private IStorehouseRecordService storehouseRecordService;

    @ApiOperation("查询出入库明细列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorehouseRecord storehouseRecord) {
        startPage();
        List<StorehouseRecord> list = storehouseRecordService.selectStorehouseRecordList(storehouseRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出出入库明细列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:export')")
    @Log(title = "出入库明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorehouseRecord storehouseRecord) {
        List<StorehouseRecord> list = storehouseRecordService.selectStorehouseRecordList(storehouseRecord);
        ExcelUtil<StorehouseRecord> util = new ExcelUtil<StorehouseRecord>(StorehouseRecord.class);
        util.exportExcel(response, list, "出入库明细数据");
    }

    @ApiOperation("获取出入库明细详细信息")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storehouseRecordService.selectStorehouseRecordById(id));
    }

    @ApiOperation("新增出入库明细")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:add')")
    @Log(title = "出入库明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorehouseRecord storehouseRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseRecord.setCreateBy(username);
        storehouseRecord.setCreateTime(nowDate);
        storehouseRecord.setUpdateBy(username);
        storehouseRecord.setUpdateTime(nowDate);
        return toAjax(storehouseRecordService.insertStorehouseRecord(storehouseRecord));
    }

    @ApiOperation("批量新增出入库明细")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:add')")
    @Log(title = "出入库明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorehouseRecord> storehouseRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseRecordList).forEach(storehouseRecord -> {
            storehouseRecord.setCreateBy(username);
            storehouseRecord.setCreateTime(nowDate);
            storehouseRecord.setUpdateBy(username);
            storehouseRecord.setUpdateTime(nowDate);
        });
        return toAjax(storehouseRecordService.insertStorehouseRecordBatch(storehouseRecordList));
    }

    @ApiOperation("修改出入库明细")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:edit')")
    @Log(title = "出入库明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorehouseRecord storehouseRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseRecord.setUpdateBy(username);
        storehouseRecord.setUpdateTime(nowDate);
        return toAjax(storehouseRecordService.updateStorehouseRecord(storehouseRecord));
    }

    @ApiOperation("批量修改出入库明细")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:edit')")
    @Log(title = "出入库明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorehouseRecord> storehouseRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseRecordList).forEach(storehouseRecord -> {
            storehouseRecord.setUpdateBy(username);
            storehouseRecord.setUpdateTime(nowDate);
        });
        return toAjax(storehouseRecordService.updateStorehouseRecordBatch(storehouseRecordList));
    }

    @ApiOperation("删除出入库明细")
    @PreAuthorize("@ss.hasPermi('business:storehouse_record:remove')")
    @Log(title = "出入库明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storehouseRecordService.deleteStorehouseRecordByIds(ids));
    }
}
