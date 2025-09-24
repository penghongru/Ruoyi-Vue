package com.ruoyi.business.after.controller;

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
import com.ruoyi.business.after.domain.BsFaultBill;
import com.ruoyi.business.after.service.IBsFaultBillService;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.common.utils.SecurityUtils;

/**
 * 故障管理Controller
 * 
 * @author hongru
 * @date 2025-02-19
 */
@Api(tags = "故障管理")
@RestController
@RequestMapping("/business/fault_bill")
public class BsFaultBillController extends BaseController {
    @Resource
    private IBsFaultBillService bsFaultBillService;

    @Resource
    private IBsRepairBillService bsRepairBillService;

    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询故障管理列表")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsFaultBill bsFaultBill) {
        // 非管理员用户只能查看归属当前用户的设备的故障
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsFaultBill, belongUtil.getBelong());
        }
        startPage();
        List<BsFaultBill> list = bsFaultBillService.selectBsFaultBillList(bsFaultBill);
        return getDataTable(list);
    }

    @ApiOperation("导出故障管理列表")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:export')")
    @Log(title = "故障管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsFaultBill bsFaultBill) {
        // 非管理员用户只能导出归属当前用户的设备的故障
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsFaultBill, belongUtil.getBelong());
        }
        List<BsFaultBill> list = bsFaultBillService.selectBsFaultBillList(bsFaultBill);
        ExcelUtil<BsFaultBill> util = new ExcelUtil<BsFaultBill>(BsFaultBill.class);
        util.exportExcel(response, list, "故障管理数据");
    }

    @ApiOperation("获取故障管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsFaultBillService.selectBsFaultBillById(id));
    }

    @ApiOperation("新增故障管理")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:add')")
    @Log(title = "故障管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsFaultBill bsFaultBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsFaultBill.setCreateBy(username);
        bsFaultBill.setCreateTime(nowDate);
        bsFaultBill.setUpdateBy(username);
        bsFaultBill.setUpdateTime(nowDate);
        return toAjax(bsFaultBillService.insertBsFaultBill(bsFaultBill));
    }

    @ApiOperation("批量新增故障管理")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:add')")
    @Log(title = "故障管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsFaultBill> bsFaultBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsFaultBillList).forEach(bsFaultBill -> {
            bsFaultBill.setCreateBy(username);
            bsFaultBill.setCreateTime(nowDate);
            bsFaultBill.setUpdateBy(username);
            bsFaultBill.setUpdateTime(nowDate);
        });
        return toAjax(bsFaultBillService.insertBsFaultBillBatch(bsFaultBillList));
    }

    @ApiOperation("修改故障管理")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:edit')")
    @Log(title = "故障管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsFaultBill bsFaultBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsFaultBill.setUpdateBy(username);
        bsFaultBill.setUpdateTime(nowDate);
        return toAjax(bsFaultBillService.updateBsFaultBill(bsFaultBill));
    }

    @ApiOperation("批量修改故障管理")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:edit')")
    @Log(title = "故障管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsFaultBill> bsFaultBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsFaultBillList).forEach(bsFaultBill -> {
            bsFaultBill.setUpdateBy(username);
            bsFaultBill.setUpdateTime(nowDate);
        });
        return toAjax(bsFaultBillService.updateBsFaultBillBatch(bsFaultBillList));
    }

    @ApiOperation("删除故障管理")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:remove')")
    @Log(title = "故障管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsFaultBillService.deleteBsFaultBillByIds(ids));
    }

    // ==================== 故障单报修相关接口 ====================

    @ApiOperation("通过故障单创建维修单（报修）")
    @PreAuthorize("@ss.hasPermi('business:fault_bill:repair')")
    @Log(title = "故障单报修", businessType = BusinessType.INSERT)
    @PostMapping("/{id}/create-repair")
    public AjaxResult createRepairBill(@PathVariable Long id) {
        Long repairBillId = bsRepairBillService.createRepairBillFromFault(id);
        if (repairBillId != null) {
            return success(repairBillId);
        } else {
            return error("报修失败");
        }
    }
}
