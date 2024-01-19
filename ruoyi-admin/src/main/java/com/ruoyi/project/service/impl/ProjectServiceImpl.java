package com.ruoyi.project.service.impl;

import java.util.List;

import com.ruoyi.project.domain.Partner;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.project.domain.Payment;
import com.ruoyi.project.mapper.ProjectMapper;
import com.ruoyi.project.domain.Project;
import com.ruoyi.project.service.IProjectService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 项目Service业务层处理
 *
 * @author hongru
 * @date 2024-01-19
 */
@Service
public class ProjectServiceImpl implements IProjectService {
    @Resource
    private ProjectMapper projectMapper;

    /**
     * 查询项目
     *
     * @param projectId 项目主键
     * @return 项目
     */
    @Override
    public Project selectProjectByProjectId(Long projectId) {
        return projectMapper.selectProjectByProjectId(projectId);
    }

    /**
     * 查询项目列表
     *
     * @param project 项目
     * @return 项目
     */
    @Override
    public List<Project> selectProjectList(Project project) {
        return projectMapper.selectProjectList(project);
    }

    /**
     * 新增项目
     *
     * @param project 项目
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProject(Project project) {
        int rows = projectMapper.insertProject(project);
        insertPayment(project);
        insertPartner(project);
        return rows;
    }

    @Transactional
    @Override
    public int insertProjectBatch(List<Project> projectList) {
        return StreamUtil.of(projectList)
                .mapToInt(this::insertProject)
                .sum();
    }

    /**
     * 修改项目
     *
     * @param project 项目
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProject(Project project) {
        projectMapper.deletePartnerByProjectId(project.getProjectId());
        insertPartner(project);
        projectMapper.deletePaymentByProjectId(project.getProjectId());
        insertPayment(project);
        return projectMapper.updateProject(project);
    }

    @Transactional
    @Override
    public int updateProjectBatch(List<Project> projectList) {
        return StreamUtil.of(projectList)
                .mapToInt(this::updateProject)
                .sum();
    }

    /**
     * 批量删除项目
     *
     * @param projectIds 需要删除的项目主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProjectByProjectIds(Long[] projectIds) {
        projectMapper.deletePartnerByProjectIds(projectIds);
        projectMapper.deletePaymentByProjectIds(projectIds);
        return projectMapper.deleteProjectByProjectIds(projectIds);
    }

    /**
     * 删除项目信息
     *
     * @param projectId 项目主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProjectByProjectId(Long projectId) {
        projectMapper.deletePartnerByProjectId(projectId);
        projectMapper.deletePaymentByProjectId(projectId);
        return projectMapper.deleteProjectByProjectId(projectId);
    }

    /**
     * 新增参与者信息
     *
     * @param project 项目对象
     */
    public void insertPartner(Project project) {
        List<Partner> partnerList = project.getPartnerList();
        Long projectId = project.getProjectId();
        if (StringUtils.isNotNull(partnerList)) {
            List<Partner> list = new ArrayList<Partner>();
            for (Partner partner : partnerList) {
                partner.setProjectId(projectId);
                list.add(partner);
            }
            if (!list.isEmpty()) {
                projectMapper.batchPartner(list);
            }
        }
    }

    /**
     * 新增款项信息
     *
     * @param project 项目对象
     */
    public void insertPayment(Project project) {
        List<Payment> paymentList = project.getPaymentList();
        Long projectId = project.getProjectId();
        if (StringUtils.isNotNull(paymentList)) {
            List<Payment> list = new ArrayList<Payment>();
            for (Payment payment : paymentList) {
                payment.setProjectId(projectId);
                list.add(payment);
            }
            if (!list.isEmpty()) {
                projectMapper.batchPayment(list);
            }
        }
    }
}
