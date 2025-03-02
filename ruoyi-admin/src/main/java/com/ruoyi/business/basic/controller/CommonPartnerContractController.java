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
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.basic.domain.CommonPartnerContract;
import com.ruoyi.business.basic.service.ICommonPartnerContractService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 其他合作商协议Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "其他合作商协议")
@RestController
@RequestMapping("/business/other_partner_contract")
public class CommonPartnerContractController extends BaseController {
    @Resource
    private ICommonPartnerContractService commonPartnerContractService;

    @ApiOperation("查询其他合作商协议列表")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:list')")
    @GetMapping("/list")
    public TableDataInfo list(CommonPartnerContract commonPartnerContract) {
        startPage();
        List<CommonPartnerContract> list = commonPartnerContractService.selectCommonPartnerContractList(commonPartnerContract);
        return getDataTable(list);
    }

    @ApiOperation("导出其他合作商协议列表")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:export')")
    @Log(title = "其他合作商协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CommonPartnerContract commonPartnerContract) {
        List<CommonPartnerContract> list = commonPartnerContractService.selectCommonPartnerContractList(commonPartnerContract);
        ExcelUtil<CommonPartnerContract> util = new ExcelUtil<CommonPartnerContract>(CommonPartnerContract.class);
        util.exportExcel(response, list, "其他合作商协议数据");
    }

    @ApiOperation("获取其他合作商协议详细信息")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(commonPartnerContractService.selectCommonPartnerContractById(id));
    }

    @ApiOperation("新增其他合作商协议")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:add')")
    @Log(title = "其他合作商协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CommonPartnerContract commonPartnerContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        commonPartnerContract.setCreateBy(username);
        commonPartnerContract.setCreateTime(nowDate);
        commonPartnerContract.setUpdateBy(username);
        commonPartnerContract.setUpdateTime(nowDate);
        return toAjax(commonPartnerContractService.insertCommonPartnerContract(commonPartnerContract));
    }

    @ApiOperation("批量新增其他合作商协议")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:add')")
    @Log(title = "其他合作商协议", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CommonPartnerContract> commonPartnerContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(commonPartnerContractList).forEach(commonPartnerContract -> {
            commonPartnerContract.setCreateBy(username);
            commonPartnerContract.setCreateTime(nowDate);
            commonPartnerContract.setUpdateBy(username);
            commonPartnerContract.setUpdateTime(nowDate);
        });
        return toAjax(commonPartnerContractService.insertCommonPartnerContractBatch(commonPartnerContractList));
    }

    @ApiOperation("修改其他合作商协议")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:edit')")
    @Log(title = "其他合作商协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CommonPartnerContract commonPartnerContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        commonPartnerContract.setUpdateBy(username);
        commonPartnerContract.setUpdateTime(nowDate);
        return toAjax(commonPartnerContractService.updateCommonPartnerContract(commonPartnerContract));
    }

    @ApiOperation("批量修改其他合作商协议")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:edit')")
    @Log(title = "其他合作商协议", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CommonPartnerContract> commonPartnerContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(commonPartnerContractList).forEach(commonPartnerContract -> {
            commonPartnerContract.setUpdateBy(username);
            commonPartnerContract.setUpdateTime(nowDate);
        });
        return toAjax(commonPartnerContractService.updateCommonPartnerContractBatch(commonPartnerContractList));
    }

    @ApiOperation("删除其他合作商协议")
    @PreAuthorize("@ss.hasPermi('business:other_partner_contract:remove')")
    @Log(title = "其他合作商协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(commonPartnerContractService.deleteCommonPartnerContractByIds(ids));
    }
}
