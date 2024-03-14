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
import com.ruoyi.business.domain.ReceiveBill;
import com.ruoyi.business.service.IReceiveBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收款单Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "收款单")
@RestController
@RequestMapping("/business/receive_bill")
public class ReceiveBillController extends BaseController {
    @Resource
    private IReceiveBillService receiveBillService;

    @ApiOperation("查询收款单列表")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(ReceiveBill receiveBill) {
        startPage();
        List<ReceiveBill> list = receiveBillService.selectReceiveBillList(receiveBill);
        return getDataTable(list);
    }

    @ApiOperation("导出收款单列表")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:export')")
    @Log(title = "收款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReceiveBill receiveBill) {
        List<ReceiveBill> list = receiveBillService.selectReceiveBillList(receiveBill);
        ExcelUtil<ReceiveBill> util = new ExcelUtil<ReceiveBill>(ReceiveBill.class);
        util.exportExcel(response, list, "收款单数据");
    }

    @ApiOperation("获取收款单详细信息")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:query')")
    @GetMapping(value = "/{receiveBillId}")
    public AjaxResult getInfo(@PathVariable("receiveBillId") Long receiveBillId) {
        return success(receiveBillService.selectReceiveBillByReceiveBillId(receiveBillId));
    }

    @ApiOperation("新增收款单")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:add')")
    @Log(title = "收款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReceiveBill receiveBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        receiveBill.setCreateBy(username);
        receiveBill.setCreateTime(nowDate);
        receiveBill.setUpdateBy(username);
        receiveBill.setUpdateTime(nowDate);
        return toAjax(receiveBillService.insertReceiveBill(receiveBill));
    }

    @ApiOperation("批量新增收款单")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:add')")
    @Log(title = "收款单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ReceiveBill> receiveBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(receiveBillList).forEach(receiveBill -> {
            receiveBill.setCreateBy(username);
            receiveBill.setCreateTime(nowDate);
            receiveBill.setUpdateBy(username);
            receiveBill.setUpdateTime(nowDate);
        });
        return toAjax(receiveBillService.insertReceiveBillBatch(receiveBillList));
    }

    @ApiOperation("修改收款单")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:edit')")
    @Log(title = "收款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReceiveBill receiveBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        receiveBill.setUpdateBy(username);
        receiveBill.setUpdateTime(nowDate);
        return toAjax(receiveBillService.updateReceiveBill(receiveBill));
    }

    @ApiOperation("批量修改收款单")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:edit')")
    @Log(title = "收款单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ReceiveBill> receiveBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(receiveBillList).forEach(receiveBill -> {
            receiveBill.setUpdateBy(username);
            receiveBill.setUpdateTime(nowDate);
        });
        return toAjax(receiveBillService.updateReceiveBillBatch(receiveBillList));
    }

    @ApiOperation("删除收款单")
    @PreAuthorize("@ss.hasPermi('business:receive_bill:remove')")
    @Log(title = "收款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{receiveBillIds}")
    public AjaxResult remove(@PathVariable Long[] receiveBillIds) {
        return toAjax(receiveBillService.deleteReceiveBillByReceiveBillIds(receiveBillIds));
    }
}
