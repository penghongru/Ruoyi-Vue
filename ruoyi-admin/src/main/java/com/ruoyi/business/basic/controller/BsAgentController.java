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
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 代理商Controller
 * 
 * @author hongru
 * @date 2025-04-11
 */
@Api(tags = "代理商")
@RestController
@RequestMapping("/business/agent")
public class BsAgentController extends BaseController {
    @Resource
    private IBsAgentService bsAgentService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询代理商列表")
    @PreAuthorize("@ss.hasPermi('business:agent:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsAgent bsAgent) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsAgent, belongUtil.getBelong());
        }
        startPage();
        List<BsAgent> list = bsAgentService.selectBsAgentList(bsAgent);
        return getDataTable(list);
    }

    @ApiOperation("导出代理商列表")
    @PreAuthorize("@ss.hasPermi('business:agent:export')")
    @Log(title = "代理商", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsAgent bsAgent) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsAgent, belongUtil.getBelong());
        }
        List<BsAgent> list = bsAgentService.selectBsAgentList(bsAgent);
        ExcelUtil<BsAgent> util = new ExcelUtil<BsAgent>(BsAgent.class);
        util.exportExcel(response, list, "代理商数据");
    }

    @ApiOperation("获取代理商详细信息")
    @PreAuthorize("@ss.hasPermi('business:agent:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsAgentService.selectBsAgentById(id));
    }

    @ApiOperation("新增代理商")
    @PreAuthorize("@ss.hasPermi('business:agent:add')")
    @Log(title = "代理商", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Valid @RequestBody BsAgent bsAgent) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsAgent.setCreateBy(username);
        bsAgent.setCreateTime(nowDate);
        bsAgent.setUpdateBy(username);
        bsAgent.setUpdateTime(nowDate);
        return toAjax(bsAgentService.insertBsAgent(bsAgent));
    }

    @ApiOperation("批量新增代理商")
    @PreAuthorize("@ss.hasPermi('business:agent:add')")
    @Log(title = "代理商", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsAgent> bsAgentList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsAgentList).forEach(bsAgent -> {
            bsAgent.setCreateBy(username);
            bsAgent.setCreateTime(nowDate);
            bsAgent.setUpdateBy(username);
            bsAgent.setUpdateTime(nowDate);
        });
        return toAjax(bsAgentService.insertBsAgentBatch(bsAgentList));
    }

    @ApiOperation("修改代理商")
    @PreAuthorize("@ss.hasPermi('business:agent:edit')")
    @Log(title = "代理商", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Valid @RequestBody BsAgent bsAgent) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsAgent.setUpdateBy(username);
        bsAgent.setUpdateTime(nowDate);
        return toAjax(bsAgentService.updateBsAgent(bsAgent));
    }

    @ApiOperation("批量修改代理商")
    @PreAuthorize("@ss.hasPermi('business:agent:edit')")
    @Log(title = "代理商", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsAgent> bsAgentList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsAgentList).forEach(bsAgent -> {
            bsAgent.setUpdateBy(username);
            bsAgent.setUpdateTime(nowDate);
        });
        return toAjax(bsAgentService.updateBsAgentBatch(bsAgentList));
    }

    @ApiOperation("删除代理商")
    @PreAuthorize("@ss.hasPermi('business:agent:remove')")
    @Log(title = "代理商", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsAgentService.deleteBsAgentByIds(ids));
    }

    @ApiOperation("同步销售人员到下级数据")
    @PreAuthorize("@ss.hasPermi('business:agent:edit')")
    @Log(title = "代理商-销售人员同步", businessType = BusinessType.UPDATE)
    @PutMapping("/syncSales/{id}")
    public AjaxResult syncSales(@PathVariable Long id) {
        int count = bsAgentService.syncSalesToChildren(id);
        return AjaxResult.success("同步成功，共更新 " + count + " 条记录");
    }
}
