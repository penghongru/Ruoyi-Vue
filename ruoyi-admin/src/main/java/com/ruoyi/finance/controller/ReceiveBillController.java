package com.ruoyi.finance.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.ruoyi.finance.domain.ReceiveBill;
import com.ruoyi.finance.service.IReceiveBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收款单Controller
 * 
 * @author hongru
 * @date 2023-12-23
 */
@RestController
@RequestMapping("/finance/receive_bill")
public class ReceiveBillController extends BaseController {
    @Resource
    private IReceiveBillService receiveBillService;

    /**
     * 查询收款单列表
     */
    @PreAuthorize("@ss.hasPermi('finance:receive_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(ReceiveBill receiveBill) {
        startPage();
        List<ReceiveBill> list = receiveBillService.selectReceiveBillList(receiveBill);
        return getDataTableWrapper(list,v-> receiveBillService.wrapper(v));
    }

    /**
     * 导出收款单列表
     */
    @PreAuthorize("@ss.hasPermi('finance:receive_bill:export')")
    @Log(title = "收款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReceiveBill receiveBill) {
        List<ReceiveBill> list = receiveBillService.selectReceiveBillList(receiveBill);
        ExcelUtil<ReceiveBill> util = new ExcelUtil<ReceiveBill>(ReceiveBill.class);
        util.exportExcel(response, list, "收款单数据");
    }

    /**
     * 获取收款单详细信息
     */
    @PreAuthorize("@ss.hasPermi('finance:receive_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(receiveBillService.wrapper(receiveBillService.selectReceiveBillById(id)));
    }

    /**
     * 新增收款单
     */
    @PreAuthorize("@ss.hasPermi('finance:receive_bill:add')")
    @Log(title = "收款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReceiveBill receiveBill) {
        return AjaxResult.success(receiveBillService.insertReceiveBill(receiveBill));
    }

    /**
     * 修改收款单
     */
    @PreAuthorize("@ss.hasPermi('finance:receive_bill:edit')")
    @Log(title = "收款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReceiveBill receiveBill) {
        return AjaxResult.success(receiveBillService.updateReceiveBill(receiveBill));
    }

    /**
     * 删除收款单
     */
    @PreAuthorize("@ss.hasPermi('finance:receive_bill:remove')")
    @Log(title = "收款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(receiveBillService.deleteReceiveBillByIds(ids));
    }
}
