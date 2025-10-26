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
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.after.domain.BsRevisitBill;
import com.ruoyi.business.after.service.IBsRevisitBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 回访巡检保养Controller
 * 
 * @author hongru
 * @date 2025-04-15
 */
@Api(tags = "回访巡检保养")
@RestController
@RequestMapping("/after/revisit")
public class BsRevisitBillController extends BaseController {
    @Resource
    private IBsRevisitBillService bsRevisitBillService;

    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询回访巡检保养列表")
    @PreAuthorize("@ss.hasPermi('after:revisit:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsRevisitBill bsRevisitBill) {
        // 非管理员用户只能查看归属当前用户的回访巡检保养
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsRevisitBill, belongUtil.getBelong());
        }
        startPage();
        List<BsRevisitBill> list = bsRevisitBillService.selectBsRevisitBillList(bsRevisitBill);
        return getDataTable(list);
    }

    @ApiOperation("导出回访巡检保养列表")
    @PreAuthorize("@ss.hasPermi('after:revisit:export')")
    @Log(title = "回访巡检保养", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsRevisitBill bsRevisitBill) {
        // 非管理员用户只能导出归属当前用户的回访巡检保养
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsRevisitBill, belongUtil.getBelong());
        }
        List<BsRevisitBill> list = bsRevisitBillService.selectBsRevisitBillList(bsRevisitBill);
        ExcelUtil<BsRevisitBill> util = new ExcelUtil<BsRevisitBill>(BsRevisitBill.class);
        util.exportExcel(response, list, "回访巡检保养数据");
    }

    @ApiOperation("获取回访巡检保养详细信息")
    @PreAuthorize("@ss.hasPermi('after:revisit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsRevisitBillService.selectBsRevisitBillById(id));
    }

    @ApiOperation("新增回访巡检保养")
    @PreAuthorize("@ss.hasPermi('after:revisit:add')")
    @Log(title = "回访巡检保养", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsRevisitBill bsRevisitBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsRevisitBill.setCreateBy(username);
        bsRevisitBill.setCreateTime(nowDate);
        bsRevisitBill.setUpdateBy(username);
        bsRevisitBill.setUpdateTime(nowDate);
        return toAjax(bsRevisitBillService.insertBsRevisitBill(bsRevisitBill));
    }

    @ApiOperation("批量新增回访巡检保养")
    @PreAuthorize("@ss.hasPermi('after:revisit:add')")
    @Log(title = "回访巡检保养", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsRevisitBill> bsRevisitBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsRevisitBillList).forEach(bsRevisitBill -> {
            bsRevisitBill.setCreateBy(username);
            bsRevisitBill.setCreateTime(nowDate);
            bsRevisitBill.setUpdateBy(username);
            bsRevisitBill.setUpdateTime(nowDate);
        });
        return toAjax(bsRevisitBillService.insertBsRevisitBillBatch(bsRevisitBillList));
    }

    @ApiOperation("修改回访巡检保养")
    @PreAuthorize("@ss.hasPermi('after:revisit:edit')")
    @Log(title = "回访巡检保养", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsRevisitBill bsRevisitBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsRevisitBill.setUpdateBy(username);
        bsRevisitBill.setUpdateTime(nowDate);
        return toAjax(bsRevisitBillService.updateBsRevisitBill(bsRevisitBill));
    }

    @ApiOperation("批量修改回访巡检保养")
    @PreAuthorize("@ss.hasPermi('after:revisit:edit')")
    @Log(title = "回访巡检保养", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsRevisitBill> bsRevisitBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsRevisitBillList).forEach(bsRevisitBill -> {
            bsRevisitBill.setUpdateBy(username);
            bsRevisitBill.setUpdateTime(nowDate);
        });
        return toAjax(bsRevisitBillService.updateBsRevisitBillBatch(bsRevisitBillList));
    }

    @ApiOperation("删除回访巡检保养")
    @PreAuthorize("@ss.hasPermi('after:revisit:remove')")
    @Log(title = "回访巡检保养", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsRevisitBillService.deleteBsRevisitBillByIds(ids));
    }
}
