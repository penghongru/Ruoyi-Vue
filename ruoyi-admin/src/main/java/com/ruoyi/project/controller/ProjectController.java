package com.ruoyi.project.controller;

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
import com.ruoyi.project.domain.Project;
import com.ruoyi.project.service.IProjectService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 项目Controller
 * 
 * @author hongru
 * @date 2024-01-19
 */
@RestController
@RequestMapping("/project/project")
public class ProjectController extends BaseController {
    @Resource
    private IProjectService projectService;

    /**
     * 查询项目列表
     */
    @PreAuthorize("@ss.hasPermi('project:project:list')")
    @GetMapping("/list")
    public TableDataInfo list(Project project) {
        startPage();
        List<Project> list = projectService.selectProjectList(project);
        return getDataTable(list);
    }

    /**
     * 导出项目列表
     */
    @PreAuthorize("@ss.hasPermi('project:project:export')")
    @Log(title = "项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Project project) {
        List<Project> list = projectService.selectProjectList(project);
        ExcelUtil<Project> util = new ExcelUtil<Project>(Project.class);
        util.exportExcel(response, list, "项目数据");
    }

    /**
     * 获取项目详细信息
     */
    @PreAuthorize("@ss.hasPermi('project:project:query')")
    @GetMapping(value = "/{projectId}")
    public AjaxResult getInfo(@PathVariable("projectId") Long projectId) {
        return success(projectService.selectProjectByProjectId(projectId));
    }

    /**
     * 新增项目
     */
    @PreAuthorize("@ss.hasPermi('project:project:add')")
    @Log(title = "项目", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Project project) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        project.setCreateBy(username);
        project.setCreateTime(nowDate);
        project.setUpdateBy(username);
        project.setUpdateTime(nowDate);
        StreamUtil.of(project.getPartnerList()).forEach(partner -> {
            partner.setCreateBy(username);
            partner.setCreateTime(nowDate);
            partner.setUpdateBy(username);
            partner.setUpdateTime(nowDate);
        });
        StreamUtil.of(project.getPaymentList()).forEach(payment -> {
            payment.setCreateBy(username);
            payment.setCreateTime(nowDate);
            payment.setUpdateBy(username);
            payment.setUpdateTime(nowDate);
        });
        return toAjax(projectService.insertProject(project));
    }

    /**
     * 批量新增项目
     */
    @PreAuthorize("@ss.hasPermi('project:project:add')")
    @Log(title = "项目", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<Project> projectList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(projectList).forEach(project -> {
            project.setCreateBy(username);
            project.setCreateTime(nowDate);
            project.setUpdateBy(username);
            project.setUpdateTime(nowDate);
            StreamUtil.of(project.getPartnerList()).forEach(partner -> {
                partner.setCreateBy(username);
                partner.setCreateTime(nowDate);
                partner.setUpdateBy(username);
                partner.setUpdateTime(nowDate);
            });
            StreamUtil.of(project.getPaymentList()).forEach(payment -> {
                payment.setCreateBy(username);
                payment.setCreateTime(nowDate);
                payment.setUpdateBy(username);
                payment.setUpdateTime(nowDate);
            });
        });
        return toAjax(projectService.insertProjectBatch(projectList));
    }

    /**
     * 修改项目
     */
    @PreAuthorize("@ss.hasPermi('project:project:edit')")
    @Log(title = "项目", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Project project) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        project.setUpdateBy(username);
        project.setUpdateTime(nowDate);
        StreamUtil.of(project.getPartnerList()).forEach(partner -> {
            partner.setUpdateBy(username);
            partner.setUpdateTime(nowDate);
        });
        StreamUtil.of(project.getPaymentList()).forEach(payment -> {
            payment.setUpdateBy(username);
            payment.setUpdateTime(nowDate);
        });
        return toAjax(projectService.updateProject(project));
    }

    /**
     * 批量修改项目
     */
    @PreAuthorize("@ss.hasPermi('project:project:edit')")
    @Log(title = "项目", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<Project> projectList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(projectList).forEach(project -> {
            project.setUpdateBy(username);
            project.setUpdateTime(nowDate);
            StreamUtil.of(project.getPartnerList()).forEach(partner -> {
                partner.setUpdateBy(username);
                partner.setUpdateTime(nowDate);
            });
            StreamUtil.of(project.getPaymentList()).forEach(payment -> {
                payment.setUpdateBy(username);
                payment.setUpdateTime(nowDate);
            });
        });
        return toAjax(projectService.updateProjectBatch(projectList));
    }

    /**
     * 删除项目
     */
    @PreAuthorize("@ss.hasPermi('project:project:remove')")
    @Log(title = "项目", businessType = BusinessType.DELETE)
	@DeleteMapping("/{projectIds}")
    public AjaxResult remove(@PathVariable Long[] projectIds) {
        return toAjax(projectService.deleteProjectByProjectIds(projectIds));
    }
}
