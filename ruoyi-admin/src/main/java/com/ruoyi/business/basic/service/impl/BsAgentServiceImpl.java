package com.ruoyi.business.basic.service.impl;

import com.ruoyi.constants.SysDeptConstant;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 代理商Service业务层处理
 *
 * @author hongru
 * @date 2025-04-11
 */
@Service
public class BsAgentServiceImpl implements IBsAgentService {
    @Resource
    private BsAgentMapper bsAgentMapper;
    @Resource
    private ISysDeptService sysDeptService;
    @Resource
    private ISysUserService sysUserService;

    /**
     * 查询代理商
     *
     * @param id 代理商主键
     * @return 代理商
     */
    @Override
    public BsAgent selectBsAgentById(Long id) {
        return bsAgentMapper.selectBsAgentById(id);
    }

    /**
     * 查询代理商列表
     *
     * @param bsAgent 代理商
     * @return 代理商
     */
    @Override
    public List<BsAgent> selectBsAgentList(BsAgent bsAgent) {
        return bsAgentMapper.selectBsAgentList(bsAgent);
    }

    /**
     * 新增代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Override
    public int insertBsAgent(BsAgent bsAgent) {
        bsAgent.setCode(Seq.getId());
        createDept(bsAgent);
        return bsAgentMapper.insertBsAgent(bsAgent);
    }

    public void createDept(BsAgent agent) {
        SysDept dept = new SysDept();
        dept.setParentId(SysDeptConstant.ROOT_DEPT_ID);
        dept.setDeptName(agent.getName());
        dept.setStatus("0");
        dept.setOrderNum(1);
        sysDeptService.insertDept(dept);
        agent.setDeptId(dept.getDeptId());
        agent.setDeptName(dept.getDeptName());
    }

    public void updateDept(BsAgent agent) {
        Optional.ofNullable(agent)
                .filter(a -> a.getDeptId() != null)
                .ifPresent(a -> {
                    SysDept dept = new SysDept();
                    dept.setDeptId(a.getDeptId());
                    dept.setDeptName(a.getName());
                    sysDeptService.updateDept(dept);
                });
    }

    public void deleteDept(BsAgent agent) {
        Optional.ofNullable(agent)
                .map(BsAgent::getDeptId)
                .ifPresent(deptId -> {
                    SysDept dept = new SysDept();
                    dept.setDeptId(deptId);
                    sysDeptService.deleteDeptById(deptId);
                });
    }

    public void deleteUser(BsAgent agent) {
        Optional.ofNullable(agent)
                .map(BsAgent::getUserId)
                .ifPresent(sysUserService::deleteUserById);
    }


    @Transactional
    @Override
    public int insertBsAgentBatch(List<BsAgent> bsAgentList) {
        return StreamUtil.of(bsAgentList)
                .mapToInt(this::insertBsAgent)
                .sum();
    }

    /**
     * 修改代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Override
    public int updateBsAgent(BsAgent bsAgent) {
        updateDept(bsAgent);
        return bsAgentMapper.updateBsAgent(bsAgent);
    }

    @Transactional
    @Override
    public int updateBsAgentBatch(List<BsAgent> bsAgentList) {
        return StreamUtil.of(bsAgentList)
                .mapToInt(this::updateBsAgent)
                .sum();
    }

    /**
     * 批量删除代理商
     *
     * @param ids 需要删除的代理商主键
     * @return 结果
     */
    @Override
    public int deleteBsAgentByIds(Long[] ids) {
        for (Long id : ids) {
            Optional.ofNullable(selectBsAgentById(id))
                    .ifPresent(bsAgent -> {
                        deleteDept(bsAgent);
                        deleteUser(bsAgent);
                    });
        }
        return bsAgentMapper.deleteBsAgentByIds(ids);
    }

    /**
     * 删除代理商信息
     *
     * @param id 代理商主键
     * @return 结果
     */
    @Override
    public int deleteBsAgentById(Long id) {
        Optional.ofNullable(selectBsAgentById(id))
                .ifPresent(bsAgent -> {
                    deleteDept(bsAgent);
                    deleteUser(bsAgent);
                });
        return bsAgentMapper.deleteBsAgentById(id);
    }
}
