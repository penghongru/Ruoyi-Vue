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
import com.ruoyi.business.domain.GwDeposit;
import com.ruoyi.business.service.IGwDepositService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 押金Controller
 * 
 * @author hongru
 * @date 2024-07-08
 */
@Api(tags = "押金")
@RestController
@RequestMapping("/business/deposit")
public class GwDepositController extends BaseController {
    @Resource
    private IGwDepositService gwDepositService;

    @ApiOperation("查询押金列表")
    @PreAuthorize("@ss.hasPermi('business:deposit:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwDeposit gwDeposit) {
        startPage();
        List<GwDeposit> list = gwDepositService.selectGwDepositList(gwDeposit);
        return getDataTable(list);
    }

    @ApiOperation("导出押金列表")
    @PreAuthorize("@ss.hasPermi('business:deposit:export')")
    @Log(title = "押金", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwDeposit gwDeposit) {
        List<GwDeposit> list = gwDepositService.selectGwDepositList(gwDeposit);
        ExcelUtil<GwDeposit> util = new ExcelUtil<GwDeposit>(GwDeposit.class);
        util.exportExcel(response, list, "押金数据");
    }

    @ApiOperation("获取押金详细信息")
    @PreAuthorize("@ss.hasPermi('business:deposit:query')")
    @GetMapping(value = "/{depositId}")
    public AjaxResult getInfo(@PathVariable("depositId") Long depositId) {
        return success(gwDepositService.selectGwDepositByDepositId(depositId));
    }

    @ApiOperation("新增押金")
    @PreAuthorize("@ss.hasPermi('business:deposit:add')")
    @Log(title = "押金", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwDeposit gwDeposit) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwDeposit.setCreateBy(username);
        gwDeposit.setCreateTime(nowDate);
        gwDeposit.setUpdateBy(username);
        gwDeposit.setUpdateTime(nowDate);
        return toAjax(gwDepositService.insertGwDeposit(gwDeposit));
    }

    @ApiOperation("批量新增押金")
    @PreAuthorize("@ss.hasPermi('business:deposit:add')")
    @Log(title = "押金", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwDeposit> gwDepositList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwDepositList).forEach(gwDeposit -> {
            gwDeposit.setCreateBy(username);
            gwDeposit.setCreateTime(nowDate);
            gwDeposit.setUpdateBy(username);
            gwDeposit.setUpdateTime(nowDate);
        });
        return toAjax(gwDepositService.insertGwDepositBatch(gwDepositList));
    }

    @ApiOperation("修改押金")
    @PreAuthorize("@ss.hasPermi('business:deposit:edit')")
    @Log(title = "押金", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwDeposit gwDeposit) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwDeposit.setUpdateBy(username);
        gwDeposit.setUpdateTime(nowDate);
        return toAjax(gwDepositService.updateGwDeposit(gwDeposit));
    }

    @ApiOperation("批量修改押金")
    @PreAuthorize("@ss.hasPermi('business:deposit:edit')")
    @Log(title = "押金", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwDeposit> gwDepositList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwDepositList).forEach(gwDeposit -> {
            gwDeposit.setUpdateBy(username);
            gwDeposit.setUpdateTime(nowDate);
        });
        return toAjax(gwDepositService.updateGwDepositBatch(gwDepositList));
    }

    @ApiOperation("删除押金")
    @PreAuthorize("@ss.hasPermi('business:deposit:remove')")
    @Log(title = "押金", businessType = BusinessType.DELETE)
    @DeleteMapping("/{depositIds}")
    public AjaxResult remove(@PathVariable Long[] depositIds) {
        return toAjax(gwDepositService.deleteGwDepositByDepositIds(depositIds));
    }
}
