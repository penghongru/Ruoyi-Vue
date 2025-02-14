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
import com.ruoyi.business.basic.domain.BsEmployee;
import com.ruoyi.business.basic.service.IBsEmployeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 员工Controller
 * 
 * @author hongru
 * @date 2025-02-14
 */
@Api(tags = "员工")
@RestController
@RequestMapping("/business/employee")
public class BsEmployeeController extends BaseController {
    @Resource
    private IBsEmployeeService bsEmployeeService;

    @ApiOperation("查询员工列表")
    @PreAuthorize("@ss.hasPermi('business:employee:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsEmployee bsEmployee) {
        startPage();
        List<BsEmployee> list = bsEmployeeService.selectBsEmployeeList(bsEmployee);
        return getDataTable(list);
    }

    @ApiOperation("导出员工列表")
    @PreAuthorize("@ss.hasPermi('business:employee:export')")
    @Log(title = "员工", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsEmployee bsEmployee) {
        List<BsEmployee> list = bsEmployeeService.selectBsEmployeeList(bsEmployee);
        ExcelUtil<BsEmployee> util = new ExcelUtil<BsEmployee>(BsEmployee.class);
        util.exportExcel(response, list, "员工数据");
    }

    @ApiOperation("获取员工详细信息")
    @PreAuthorize("@ss.hasPermi('business:employee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsEmployeeService.selectBsEmployeeById(id));
    }

    @ApiOperation("新增员工")
    @PreAuthorize("@ss.hasPermi('business:employee:add')")
    @Log(title = "员工", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsEmployee bsEmployee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEmployee.setCreateBy(username);
        bsEmployee.setCreateTime(nowDate);
        bsEmployee.setUpdateBy(username);
        bsEmployee.setUpdateTime(nowDate);
        return toAjax(bsEmployeeService.insertBsEmployee(bsEmployee));
    }

    @ApiOperation("批量新增员工")
    @PreAuthorize("@ss.hasPermi('business:employee:add')")
    @Log(title = "员工", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsEmployee> bsEmployeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEmployeeList).forEach(bsEmployee -> {
            bsEmployee.setCreateBy(username);
            bsEmployee.setCreateTime(nowDate);
            bsEmployee.setUpdateBy(username);
            bsEmployee.setUpdateTime(nowDate);
        });
        return toAjax(bsEmployeeService.insertBsEmployeeBatch(bsEmployeeList));
    }

    @ApiOperation("修改员工")
    @PreAuthorize("@ss.hasPermi('business:employee:edit')")
    @Log(title = "员工", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsEmployee bsEmployee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEmployee.setUpdateBy(username);
        bsEmployee.setUpdateTime(nowDate);
        return toAjax(bsEmployeeService.updateBsEmployee(bsEmployee));
    }

    @ApiOperation("批量修改员工")
    @PreAuthorize("@ss.hasPermi('business:employee:edit')")
    @Log(title = "员工", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsEmployee> bsEmployeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEmployeeList).forEach(bsEmployee -> {
            bsEmployee.setUpdateBy(username);
            bsEmployee.setUpdateTime(nowDate);
        });
        return toAjax(bsEmployeeService.updateBsEmployeeBatch(bsEmployeeList));
    }

    @ApiOperation("删除员工")
    @PreAuthorize("@ss.hasPermi('business:employee:remove')")
    @Log(title = "员工", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsEmployeeService.deleteBsEmployeeByIds(ids));
    }
}
