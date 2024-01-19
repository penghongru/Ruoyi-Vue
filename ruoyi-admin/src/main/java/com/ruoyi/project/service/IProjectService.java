package com.ruoyi.project.service;

import java.util.List;
import com.ruoyi.project.domain.Project;

/**
 * 项目Service接口
 * 
 * @author hongru
 * @date 2024-01-19
 */
public interface IProjectService {
    /**
     * 查询项目
     * 
     * @param projectId 项目主键
     * @return 项目
     */
    Project selectProjectByProjectId(Long projectId);

    /**
     * 查询项目列表
     * 
     * @param project 项目
     * @return 项目集合
     */
    List<Project> selectProjectList(Project project);

    /**
     * 新增项目
     * 
     * @param project 项目
     * @return 结果
     */
    int insertProject(Project project);

    /**
     * 批量新增项目
     *
     * @param projectList 项目集合
     * @return 结果
     */
    int insertProjectBatch(List<Project> projectList);

    /**
     * 修改项目
     * 
     * @param project 项目
     * @return 结果
     */
    int updateProject(Project project);

    /**
     * 批量修改项目
     * 
     * @param projectList 项目集合
     * @return 结果
     */
    int updateProjectBatch(List<Project> projectList);

    /**
     * 批量删除项目
     * 
     * @param projectIds 需要删除的项目主键集合
     * @return 结果
     */
    int deleteProjectByProjectIds(Long[] projectIds);

    /**
     * 删除项目信息
     * 
     * @param projectId 项目主键
     * @return 结果
     */
    int deleteProjectByProjectId(Long projectId);
}
