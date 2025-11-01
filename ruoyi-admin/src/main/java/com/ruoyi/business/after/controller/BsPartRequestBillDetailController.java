package com.ruoyi.business.after.controller;

import java.math.BigDecimal;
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
import com.ruoyi.business.after.domain.BsPartRequestBillDetail;
import com.ruoyi.business.after.service.IBsPartRequestBillDetailService;
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.service.IBsProductFitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 配件申请单明细Controller
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
@Api(tags = "配件申请单明细")
@RestController
@RequestMapping("/after/part_request_bill_detail")
public class BsPartRequestBillDetailController extends BaseController {
    @Resource
    private IBsPartRequestBillDetailService bsPartRequestBillDetailService;

    @Resource
    private IBsProductFitService bsProductFitService;

    @ApiOperation("查询配件申请单明细列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsPartRequestBillDetail bsPartRequestBillDetail) {
        startPage();
        List<BsPartRequestBillDetail> list = bsPartRequestBillDetailService.selectBsPartRequestBillDetailList(bsPartRequestBillDetail);
        return getDataTable(list);
    }

    @ApiOperation("根据配件申请单ID查询明细列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:list')")
    @GetMapping("/list/{partRequestBillId}")
    public AjaxResult listByPartRequestBillId(@PathVariable Long partRequestBillId) {
        List<BsPartRequestBillDetail> list = bsPartRequestBillDetailService.selectByPartRequestBillId(partRequestBillId);
        return success(list);
    }

    @ApiOperation("导出配件申请单明细列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:export')")
    @Log(title = "配件申请单明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsPartRequestBillDetail bsPartRequestBillDetail) {
        List<BsPartRequestBillDetail> list = bsPartRequestBillDetailService.selectBsPartRequestBillDetailList(bsPartRequestBillDetail);
        ExcelUtil<BsPartRequestBillDetail> util = new ExcelUtil<BsPartRequestBillDetail>(BsPartRequestBillDetail.class);
        util.exportExcel(response, list, "配件申请单明细数据");
    }

    @ApiOperation("获取配件申请单明细详细信息")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsPartRequestBillDetailService.selectBsPartRequestBillDetailById(id));
    }

    @ApiOperation("新增配件申请单明细")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:add')")
    @Log(title = "配件申请单明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsPartRequestBillDetail bsPartRequestBillDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsPartRequestBillDetail.setCreateBy(username);
        bsPartRequestBillDetail.setCreateTime(nowDate);
        bsPartRequestBillDetail.setUpdateBy(username);
        bsPartRequestBillDetail.setUpdateTime(nowDate);
        
        // 自动计算总价
        calculateTotalPrice(bsPartRequestBillDetail);
        
        return toAjax(bsPartRequestBillDetailService.insertBsPartRequestBillDetail(bsPartRequestBillDetail));
    }

    @ApiOperation("批量新增配件申请单明细")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:add')")
    @Log(title = "配件申请单明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsPartRequestBillDetail> bsPartRequestBillDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsPartRequestBillDetailList).forEach(bsPartRequestBillDetail -> {
            bsPartRequestBillDetail.setCreateBy(username);
            bsPartRequestBillDetail.setCreateTime(nowDate);
            bsPartRequestBillDetail.setUpdateBy(username);
            bsPartRequestBillDetail.setUpdateTime(nowDate);
            
            // 自动计算总价
            calculateTotalPrice(bsPartRequestBillDetail);
        });
        return toAjax(bsPartRequestBillDetailService.insertBsPartRequestBillDetailBatch(bsPartRequestBillDetailList));
    }

    @ApiOperation("修改配件申请单明细")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:edit')")
    @Log(title = "配件申请单明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsPartRequestBillDetail bsPartRequestBillDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsPartRequestBillDetail.setUpdateBy(username);
        bsPartRequestBillDetail.setUpdateTime(nowDate);
        
        // 自动计算总价
        calculateTotalPrice(bsPartRequestBillDetail);
        
        return toAjax(bsPartRequestBillDetailService.updateBsPartRequestBillDetail(bsPartRequestBillDetail));
    }

    @ApiOperation("批量修改配件申请单明细")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:edit')")
    @Log(title = "配件申请单明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsPartRequestBillDetail> bsPartRequestBillDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsPartRequestBillDetailList).forEach(bsPartRequestBillDetail -> {
            bsPartRequestBillDetail.setUpdateBy(username);
            bsPartRequestBillDetail.setUpdateTime(nowDate);
            
            // 自动计算总价
            calculateTotalPrice(bsPartRequestBillDetail);
        });
        return toAjax(bsPartRequestBillDetailService.updateBsPartRequestBillDetailBatch(bsPartRequestBillDetailList));
    }

    @ApiOperation("删除配件申请单明细")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:remove')")
    @Log(title = "配件申请单明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsPartRequestBillDetailService.deleteBsPartRequestBillDetailByIds(ids));
    }

    @ApiOperation("根据配件申请单ID删除所有明细")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:remove')")
    @Log(title = "配件申请单明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/by-bill/{partRequestBillId}")
    public AjaxResult removeByPartRequestBillId(@PathVariable Long partRequestBillId) {
        return toAjax(bsPartRequestBillDetailService.deleteByPartRequestBillId(partRequestBillId));
    }

    // ==================== 产品配件选择相关接口 ====================

    @ApiOperation("根据设备ID获取可选产品配件列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill_detail:query')")
    @GetMapping("/available-parts/{deviceId}")
    public AjaxResult getAvailablePartsByDeviceId(@PathVariable Long deviceId) {
        // 根据设备ID查询对应产品的配件列表
        List<BsProductFit> productFitList = bsProductFitService.selectBsProductFitListByDeviceId(deviceId);
        return success(productFitList);
    }

    // ==================== 私有辅助方法 ====================

    /**
     * 自动计算总价
     * 总价 = 单价 × 数量
     */
    private void calculateTotalPrice(BsPartRequestBillDetail detail) {
        if (detail.getUnitPrice() != null && detail.getQuantity() != null) {
            BigDecimal totalPrice = detail.getUnitPrice().multiply(new BigDecimal(detail.getQuantity()));
            detail.setTotalPrice(totalPrice);
        }
    }
}

