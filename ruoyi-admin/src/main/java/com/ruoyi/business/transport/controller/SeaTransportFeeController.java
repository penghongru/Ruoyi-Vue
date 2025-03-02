package com.ruoyi.business.transport.controller;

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
import com.ruoyi.business.transport.domain.SeaTransportFee;
import com.ruoyi.business.transport.service.ISeaTransportFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运公司启运港固定费用Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "海运公司启运港固定费用")
@RestController
@RequestMapping("/business/sea_transport_fee")
public class SeaTransportFeeController extends BaseController {
    @Resource
    private ISeaTransportFeeService seaTransportFeeService;

    @ApiOperation("查询海运公司启运港固定费用列表")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(SeaTransportFee seaTransportFee) {
        startPage();
        List<SeaTransportFee> list = seaTransportFeeService.selectSeaTransportFeeList(seaTransportFee);
        return getDataTable(list);
    }

    @ApiOperation("导出海运公司启运港固定费用列表")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:export')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SeaTransportFee seaTransportFee) {
        List<SeaTransportFee> list = seaTransportFeeService.selectSeaTransportFeeList(seaTransportFee);
        ExcelUtil<SeaTransportFee> util = new ExcelUtil<SeaTransportFee>(SeaTransportFee.class);
        util.exportExcel(response, list, "海运公司启运港固定费用数据");
    }

    @ApiOperation("获取海运公司启运港固定费用详细信息")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(seaTransportFeeService.selectSeaTransportFeeById(id));
    }

    @ApiOperation("新增海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:add')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SeaTransportFee seaTransportFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransportFee.setCreateBy(username);
        seaTransportFee.setCreateTime(nowDate);
        seaTransportFee.setUpdateBy(username);
        seaTransportFee.setUpdateTime(nowDate);
        return toAjax(seaTransportFeeService.insertSeaTransportFee(seaTransportFee));
    }

    @ApiOperation("批量新增海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:add')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SeaTransportFee> seaTransportFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportFeeList).forEach(seaTransportFee -> {
            seaTransportFee.setCreateBy(username);
            seaTransportFee.setCreateTime(nowDate);
            seaTransportFee.setUpdateBy(username);
            seaTransportFee.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportFeeService.insertSeaTransportFeeBatch(seaTransportFeeList));
    }

    @ApiOperation("修改海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:edit')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SeaTransportFee seaTransportFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransportFee.setUpdateBy(username);
        seaTransportFee.setUpdateTime(nowDate);
        return toAjax(seaTransportFeeService.updateSeaTransportFee(seaTransportFee));
    }

    @ApiOperation("批量修改海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:edit')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SeaTransportFee> seaTransportFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportFeeList).forEach(seaTransportFee -> {
            seaTransportFee.setUpdateBy(username);
            seaTransportFee.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportFeeService.updateSeaTransportFeeBatch(seaTransportFeeList));
    }

    @ApiOperation("删除海运公司启运港固定费用")
    @PreAuthorize("@ss.hasPermi('business:sea_transport_fee:remove')")
    @Log(title = "海运公司启运港固定费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(seaTransportFeeService.deleteSeaTransportFeeByIds(ids));
    }
}
