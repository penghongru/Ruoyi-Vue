package com.ruoyi.business.storage.controller;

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
import com.ruoyi.business.storage.domain.StorehouseContract;
import com.ruoyi.business.storage.service.IStorehouseContractService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓库协议Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "仓库协议")
@RestController
@RequestMapping("/business/storehouse_contract")
public class StorehouseContractController extends BaseController {
    @Resource
    private IStorehouseContractService storehouseContractService;

    @ApiOperation("查询仓库协议列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorehouseContract storehouseContract) {
        startPage();
        List<StorehouseContract> list = storehouseContractService.selectStorehouseContractList(storehouseContract);
        return getDataTable(list);
    }

    @ApiOperation("导出仓库协议列表")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:export')")
    @Log(title = "仓库协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorehouseContract storehouseContract) {
        List<StorehouseContract> list = storehouseContractService.selectStorehouseContractList(storehouseContract);
        ExcelUtil<StorehouseContract> util = new ExcelUtil<StorehouseContract>(StorehouseContract.class);
        util.exportExcel(response, list, "仓库协议数据");
    }

    @ApiOperation("获取仓库协议详细信息")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(storehouseContractService.selectStorehouseContractById(id));
    }

    @ApiOperation("新增仓库协议")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:add')")
    @Log(title = "仓库协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorehouseContract storehouseContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseContract.setCreateBy(username);
        storehouseContract.setCreateTime(nowDate);
        storehouseContract.setUpdateBy(username);
        storehouseContract.setUpdateTime(nowDate);
        return toAjax(storehouseContractService.insertStorehouseContract(storehouseContract));
    }

    @ApiOperation("批量新增仓库协议")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:add')")
    @Log(title = "仓库协议", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorehouseContract> storehouseContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseContractList).forEach(storehouseContract -> {
            storehouseContract.setCreateBy(username);
            storehouseContract.setCreateTime(nowDate);
            storehouseContract.setUpdateBy(username);
            storehouseContract.setUpdateTime(nowDate);
        });
        return toAjax(storehouseContractService.insertStorehouseContractBatch(storehouseContractList));
    }

    @ApiOperation("修改仓库协议")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:edit')")
    @Log(title = "仓库协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorehouseContract storehouseContract) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storehouseContract.setUpdateBy(username);
        storehouseContract.setUpdateTime(nowDate);
        return toAjax(storehouseContractService.updateStorehouseContract(storehouseContract));
    }

    @ApiOperation("批量修改仓库协议")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:edit')")
    @Log(title = "仓库协议", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorehouseContract> storehouseContractList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storehouseContractList).forEach(storehouseContract -> {
            storehouseContract.setUpdateBy(username);
            storehouseContract.setUpdateTime(nowDate);
        });
        return toAjax(storehouseContractService.updateStorehouseContractBatch(storehouseContractList));
    }

    @ApiOperation("删除仓库协议")
    @PreAuthorize("@ss.hasPermi('business:storehouse_contract:remove')")
    @Log(title = "仓库协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(storehouseContractService.deleteStorehouseContractByIds(ids));
    }
}
