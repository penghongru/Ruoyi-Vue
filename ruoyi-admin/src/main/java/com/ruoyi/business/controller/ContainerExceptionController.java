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
import com.ruoyi.business.domain.ContainerException;
import com.ruoyi.business.service.IContainerExceptionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱异常Controller
 * 
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "集装箱异常")
@RestController
@RequestMapping("/business/container_exception")
public class ContainerExceptionController extends BaseController {
    @Resource
    private IContainerExceptionService containerExceptionService;

    @ApiOperation("查询集装箱异常列表")
    @PreAuthorize("@ss.hasPermi('business:container_exception:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerException containerException) {
        startPage();
        List<ContainerException> list = containerExceptionService.selectContainerExceptionList(containerException);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱异常列表")
    @PreAuthorize("@ss.hasPermi('business:container_exception:export')")
    @Log(title = "集装箱异常", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerException containerException) {
        List<ContainerException> list = containerExceptionService.selectContainerExceptionList(containerException);
        ExcelUtil<ContainerException> util = new ExcelUtil<ContainerException>(ContainerException.class);
        util.exportExcel(response, list, "集装箱异常数据");
    }

    @ApiOperation("获取集装箱异常详细信息")
    @PreAuthorize("@ss.hasPermi('business:container_exception:query')")
    @GetMapping(value = "/{containerExceptionId}")
    public AjaxResult getInfo(@PathVariable("containerExceptionId") Long containerExceptionId) {
        return success(containerExceptionService.selectContainerExceptionByContainerExceptionId(containerExceptionId));
    }

    @ApiOperation("新增集装箱异常")
    @PreAuthorize("@ss.hasPermi('business:container_exception:add')")
    @Log(title = "集装箱异常", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerException containerException) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerException.setCreateBy(username);
        containerException.setCreateTime(nowDate);
        containerException.setUpdateBy(username);
        containerException.setUpdateTime(nowDate);
        return toAjax(containerExceptionService.insertContainerException(containerException));
    }

    @ApiOperation("批量新增集装箱异常")
    @PreAuthorize("@ss.hasPermi('business:container_exception:add')")
    @Log(title = "集装箱异常", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerException> containerExceptionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerExceptionList).forEach(containerException -> {
            containerException.setCreateBy(username);
            containerException.setCreateTime(nowDate);
            containerException.setUpdateBy(username);
            containerException.setUpdateTime(nowDate);
        });
        return toAjax(containerExceptionService.insertContainerExceptionBatch(containerExceptionList));
    }

    @ApiOperation("修改集装箱异常")
    @PreAuthorize("@ss.hasPermi('business:container_exception:edit')")
    @Log(title = "集装箱异常", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerException containerException) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerException.setUpdateBy(username);
        containerException.setUpdateTime(nowDate);
        return toAjax(containerExceptionService.updateContainerException(containerException));
    }

    @ApiOperation("批量修改集装箱异常")
    @PreAuthorize("@ss.hasPermi('business:container_exception:edit')")
    @Log(title = "集装箱异常", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerException> containerExceptionList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerExceptionList).forEach(containerException -> {
            containerException.setUpdateBy(username);
            containerException.setUpdateTime(nowDate);
        });
        return toAjax(containerExceptionService.updateContainerExceptionBatch(containerExceptionList));
    }

    @ApiOperation("删除集装箱异常")
    @PreAuthorize("@ss.hasPermi('business:container_exception:remove')")
    @Log(title = "集装箱异常", businessType = BusinessType.DELETE)
	@DeleteMapping("/{containerExceptionIds}")
    public AjaxResult remove(@PathVariable Long[] containerExceptionIds) {
        return toAjax(containerExceptionService.deleteContainerExceptionByContainerExceptionIds(containerExceptionIds));
    }
}
