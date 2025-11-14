package com.ruoyi.business.basic.controller;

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
import javax.validation.Valid;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 终端客户Controller
 * 
 * @author hongru
 * @date 2025-04-12
 */
@Api(tags = "终端客户")
@RestController
@RequestMapping("/business/end_customer")
public class BsEndCustomerController extends BaseController {
    @Resource
    private IBsEndCustomerService bsEndCustomerService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询终端客户列表")
    @PreAuthorize("@ss.hasPermi('business:end_customer:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsEndCustomer bsEndCustomer) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsEndCustomer, belongUtil.getBelong());
        }
        startPage();
        List<BsEndCustomer> list = bsEndCustomerService.selectBsEndCustomerList(bsEndCustomer);
        return getDataTable(list);
    }

    @ApiOperation("导出终端客户列表")
    @PreAuthorize("@ss.hasPermi('business:end_customer:export')")
    @Log(title = "终端客户", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsEndCustomer bsEndCustomer) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsEndCustomer, belongUtil.getBelong());
        }
        List<BsEndCustomer> list = bsEndCustomerService.selectBsEndCustomerList(bsEndCustomer);
        ExcelUtil<BsEndCustomer> util = new ExcelUtil<BsEndCustomer>(BsEndCustomer.class);
        util.exportExcel(response, list, "终端客户数据");
    }

    @ApiOperation("获取终端客户详细信息")
    @PreAuthorize("@ss.hasPermi('business:end_customer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsEndCustomerService.selectBsEndCustomerById(id));
    }

    @ApiOperation("新增终端客户")
    @PreAuthorize("@ss.hasPermi('business:end_customer:add')")
    @Log(title = "终端客户", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Valid @RequestBody BsEndCustomer bsEndCustomer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEndCustomer.setCreateBy(username);
        bsEndCustomer.setCreateTime(nowDate);
        bsEndCustomer.setUpdateBy(username);
        bsEndCustomer.setUpdateTime(nowDate);
        return toAjax(bsEndCustomerService.insertBsEndCustomer(bsEndCustomer));
    }

    @ApiOperation("批量新增终端客户")
    @PreAuthorize("@ss.hasPermi('business:end_customer:add')")
    @Log(title = "终端客户", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsEndCustomer> bsEndCustomerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEndCustomerList).forEach(bsEndCustomer -> {
            bsEndCustomer.setCreateBy(username);
            bsEndCustomer.setCreateTime(nowDate);
            bsEndCustomer.setUpdateBy(username);
            bsEndCustomer.setUpdateTime(nowDate);
        });
        return toAjax(bsEndCustomerService.insertBsEndCustomerBatch(bsEndCustomerList));
    }

    @ApiOperation("修改终端客户")
    @PreAuthorize("@ss.hasPermi('business:end_customer:edit')")
    @Log(title = "终端客户", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Valid @RequestBody BsEndCustomer bsEndCustomer) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEndCustomer.setUpdateBy(username);
        bsEndCustomer.setUpdateTime(nowDate);
        return toAjax(bsEndCustomerService.updateBsEndCustomer(bsEndCustomer));
    }

    @ApiOperation("批量修改终端客户")
    @PreAuthorize("@ss.hasPermi('business:end_customer:edit')")
    @Log(title = "终端客户", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsEndCustomer> bsEndCustomerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEndCustomerList).forEach(bsEndCustomer -> {
            bsEndCustomer.setUpdateBy(username);
            bsEndCustomer.setUpdateTime(nowDate);
        });
        return toAjax(bsEndCustomerService.updateBsEndCustomerBatch(bsEndCustomerList));
    }

    @ApiOperation("删除终端客户")
    @PreAuthorize("@ss.hasPermi('business:end_customer:remove')")
    @Log(title = "终端客户", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsEndCustomerService.deleteBsEndCustomerByIds(ids));
    }

    @ApiOperation("同步销售人员到下级设备")
    @PreAuthorize("@ss.hasPermi('business:end_customer:edit')")
    @Log(title = "终端客户-销售人员同步", businessType = BusinessType.UPDATE)
    @PutMapping("/syncSales/{id}")
    public AjaxResult syncSales(@PathVariable Long id) {
        int count = bsEndCustomerService.syncSalesToDevices(id);
        return AjaxResult.success("同步成功，共更新 " + count + " 条记录");
    }
}
