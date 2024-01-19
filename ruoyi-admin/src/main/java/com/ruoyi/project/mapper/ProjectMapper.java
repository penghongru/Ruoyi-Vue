package com.ruoyi.project.mapper;

import java.util.List;
import com.ruoyi.project.domain.Project;

/**
 * 项目Mapper接口
 * 
 * @author hongru
 * @date 2024-01-19
 */
public interface ProjectMapper {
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
     * 修改项目
     * 
     * @param project 项目
     * @return 结果
     */
    int updateProject(Project project);

    /**
     * 删除项目
     * 
     * @param projectId 项目主键
     * @return 结果
     */
    int deleteProjectByProjectId(Long projectId);

    /**
     * 批量删除项目
     * 
     * @param projectIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteProjectByProjectIds(Long[] projectIds);
}
