package com.ruoyi.transport.controller;

import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.transport.domain.PackageExceptionWrapper;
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
import com.ruoyi.transport.domain.PackageException;
import com.ruoyi.transport.service.IPackageExceptionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱异常Controller
 *
 * @author hongru
 * @date 2023-12-13
 */
@RestController
@RequestMapping("/transport/package_exception")
public class PackageExceptionController extends BaseController {
    @Resource
    private IPackageExceptionService packageExceptionService;

    /**
     * 查询集装箱异常列表
     */
    @PreAuthorize("@ss.hasPermi('transport:package_exception:list')")
    @GetMapping("/list")
    public TableDataInfo list(PackageException packageException) {
        startPage();
        List<PackageException> list = packageExceptionService.selectPackageExceptionList(packageException);
        return getDataTableWrapper(list, v -> packageExceptionService.wrapper(v));
    }

    /**
     * 导出集装箱异常列表
     */
    @PreAuthorize("@ss.hasPermi('transport:package_exception:export')")
    @Log(title = "集装箱异常", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PackageException packageException) {
        List<PackageException> list = packageExceptionService.selectPackageExceptionList(packageException);
        ExcelUtil<PackageException> util = new ExcelUtil<PackageException>(PackageException.class);
        util.exportExcel(response, list, "集装箱异常数据");
    }

    /**
     * 获取集装箱异常详细信息
     */
    @PreAuthorize("@ss.hasPermi('transport:package_exception:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(packageExceptionService.wrapper(packageExceptionService.selectPackageExceptionById(id)));
    }

    /**
     * 新增集装箱异常
     */
    @PreAuthorize("@ss.hasPermi('transport:package_exception:add')")
    @Log(title = "集装箱异常", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PackageException packageException) {
        return AjaxResult.success(packageExceptionService.insertPackageException(packageException));
    }

    /**
     * 修改集装箱异常
     */
    @PreAuthorize("@ss.hasPermi('transport:package_exception:edit')")
    @Log(title = "集装箱异常", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PackageException packageException) {
        return AjaxResult.success(packageExceptionService.updatePackageException(packageException));
    }

    /**
     * 删除集装箱异常
     */
    @PreAuthorize("@ss.hasPermi('transport:package_exception:remove')")
    @Log(title = "集装箱异常", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(packageExceptionService.deletePackageExceptionByIds(ids));
    }
}
