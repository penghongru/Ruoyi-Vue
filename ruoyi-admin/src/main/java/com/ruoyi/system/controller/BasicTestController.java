package com.ruoyi.system.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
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
import com.ruoyi.system.domain.BasicTest;
import com.ruoyi.system.service.IBasicTestService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 测试Controller
 * 
 * @author hongru
 * @date 2024-01-13
 */
@RestController
@RequestMapping("/system/test")
public class BasicTestController extends BaseController {
    @Resource
    private IBasicTestService basicTestService;

    /**
     * 查询测试列表
     */
    @PreAuthorize("@ss.hasPermi('system:test:list')")
    @GetMapping("/list")
    public TableDataInfo list(BasicTest basicTest) {
        startPage();
        List<BasicTest> list = basicTestService.selectBasicTestList(basicTest);
        return getDataTable(list);
    }

    /**
     * 导出测试列表
     */
    @PreAuthorize("@ss.hasPermi('system:test:export')")
    @Log(title = "测试", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BasicTest basicTest) {
        List<BasicTest> list = basicTestService.selectBasicTestList(basicTest);
        ExcelUtil<BasicTest> util = new ExcelUtil<BasicTest>(BasicTest.class);
        util.exportExcel(response, list, "测试数据");
    }

    /**
     * 获取测试详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:test:query')")
    @GetMapping(value = "/{testId}")
    public AjaxResult getInfo(@PathVariable("testId") Long testId) {
        return success(basicTestService.selectBasicTestByTestId(testId));
    }

    /**
     * 新增测试
     */
    @PreAuthorize("@ss.hasPermi('system:test:add')")
    @Log(title = "测试", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BasicTest basicTest) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        basicTest.setCreateBy(username);
        basicTest.setCreateTime(nowDate);
        basicTest.setUpdateBy(username);
        basicTest.setUpdateTime(nowDate);
        return toAjax(basicTestService.insertBasicTest(basicTest));
    }

    /**
     * 批量新增测试
     */
    @PreAuthorize("@ss.hasPermi('system:test:add')")
    @Log(title = "测试", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BasicTest> basicTestList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(basicTestList).forEach(basicTest -> {
            basicTest.setCreateBy(username);
            basicTest.setCreateTime(nowDate);
            basicTest.setUpdateBy(username);
            basicTest.setUpdateTime(nowDate);
        });
        return toAjax(basicTestService.insertBasicTestBatch(basicTestList));
    }

    /**
     * 修改测试
     */
    @PreAuthorize("@ss.hasPermi('system:test:edit')")
    @Log(title = "测试", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BasicTest basicTest) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        basicTest.setUpdateBy(username);
        basicTest.setUpdateTime(nowDate);
        return toAjax(basicTestService.updateBasicTest(basicTest));
    }

    /**
     * 批量修改测试
     */
    @PreAuthorize("@ss.hasPermi('system:test:edit')")
    @Log(title = "测试", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BasicTest> basicTestList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(basicTestList).forEach(basicTest -> {
            basicTest.setUpdateBy(username);
            basicTest.setUpdateTime(nowDate);
        });
        return toAjax(basicTestService.updateBasicTestBatch(basicTestList));
    }

    /**
     * 删除测试
     */
    @PreAuthorize("@ss.hasPermi('system:test:remove')")
    @Log(title = "测试", businessType = BusinessType.DELETE)
	@DeleteMapping("/{testIds}")
    public AjaxResult remove(@PathVariable Long[] testIds) {
        return toAjax(basicTestService.deleteBasicTestByTestIds(testIds));
    }
}
