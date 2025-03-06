package com.ruoyi.transport.controller;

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
import com.ruoyi.transport.domain.LandTransportFee;
import com.ruoyi.transport.service.ILandTransportFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 陆运单费用Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "陆运单费用")
@RestController
@RequestMapping("/transport/land_transport_fee")
public class LandTransportFeeController extends BaseController {
    @Resource
    private ILandTransportFeeService landTransportFeeService;

    @ApiOperation("查询陆运单费用列表")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(LandTransportFee landTransportFee) {
        startPage();
        List<LandTransportFee> list = landTransportFeeService.selectLandTransportFeeList(landTransportFee);
        return getDataTable(list);
    }

    @ApiOperation("导出陆运单费用列表")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:export')")
    @Log(title = "陆运单费用", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LandTransportFee landTransportFee) {
        List<LandTransportFee> list = landTransportFeeService.selectLandTransportFeeList(landTransportFee);
        ExcelUtil<LandTransportFee> util = new ExcelUtil<LandTransportFee>(LandTransportFee.class);
        util.exportExcel(response, list, "陆运单费用数据");
    }

    @ApiOperation("获取陆运单费用详细信息")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(landTransportFeeService.selectLandTransportFeeById(id));
    }

    @ApiOperation("新增陆运单费用")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:add')")
    @Log(title = "陆运单费用", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LandTransportFee landTransportFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        landTransportFee.setCreateBy(username);
        landTransportFee.setCreateTime(nowDate);
        landTransportFee.setUpdateBy(username);
        landTransportFee.setUpdateTime(nowDate);
        return toAjax(landTransportFeeService.insertLandTransportFee(landTransportFee));
    }

    @ApiOperation("批量新增陆运单费用")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:add')")
    @Log(title = "陆运单费用", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<LandTransportFee> landTransportFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(landTransportFeeList).forEach(landTransportFee -> {
            landTransportFee.setCreateBy(username);
            landTransportFee.setCreateTime(nowDate);
            landTransportFee.setUpdateBy(username);
            landTransportFee.setUpdateTime(nowDate);
        });
        return toAjax(landTransportFeeService.insertLandTransportFeeBatch(landTransportFeeList));
    }

    @ApiOperation("修改陆运单费用")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:edit')")
    @Log(title = "陆运单费用", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LandTransportFee landTransportFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        landTransportFee.setUpdateBy(username);
        landTransportFee.setUpdateTime(nowDate);
        return toAjax(landTransportFeeService.updateLandTransportFee(landTransportFee));
    }

    @ApiOperation("批量修改陆运单费用")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:edit')")
    @Log(title = "陆运单费用", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<LandTransportFee> landTransportFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(landTransportFeeList).forEach(landTransportFee -> {
            landTransportFee.setUpdateBy(username);
            landTransportFee.setUpdateTime(nowDate);
        });
        return toAjax(landTransportFeeService.updateLandTransportFeeBatch(landTransportFeeList));
    }

    @ApiOperation("删除陆运单费用")
    @PreAuthorize("@ss.hasPermi('transport:land_transport_fee:remove')")
    @Log(title = "陆运单费用", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(landTransportFeeService.deleteLandTransportFeeByIds(ids));
    }
}
