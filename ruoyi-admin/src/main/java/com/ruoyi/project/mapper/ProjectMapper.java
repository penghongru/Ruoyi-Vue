package com.ruoyi.project.mapper;

import java.util.List;

import com.ruoyi.project.domain.Payment;
import com.ruoyi.project.domain.Project;
import com.ruoyi.project.domain.Partner;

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

    /**
     * 批量删除款项
     *
     * @param projectIds 需要删除的数据主键集合
     * @return 结果
     */
    int deletePaymentByProjectIds(Long[] projectIds);

    /**
     * 批量新增款项
     *
     * @param paymentList 款项列表
     * @return 结果
     */
    int batchPayment(List<Payment> paymentList);


    /**
     * 通过项目主键删除款项信息
     *
     * @param projectId 项目ID
     * @return 结果
     */
    int deletePaymentByProjectId(Long projectId);

    /**
     * 批量删除参与者
     *
     * @param projectIds 需要删除的数据主键集合
     * @return 结果
     */
    int deletePartnerByProjectIds(Long[] projectIds);

    /**
     * 批量新增参与者
     *
     * @param partnerList 参与者列表
     * @return 结果
     */
    int batchPartner(List<Partner> partnerList);


    /**
     * 通过项目主键删除参与者信息
     *
     * @param projectId 项目ID
     * @return 结果
     */
    int deletePartnerByProjectId(Long projectId);

    int sumTotalAmount();

    int sumTotalReceive();

    int sumTotalUnReceive();
}
