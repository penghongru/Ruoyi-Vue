package com.ruoyi.business.basic.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Resource;

import com.ruoyi.business.basic.service.impl.BsModuleApprovalConfigServiceImpl;
import com.ruoyi.common.core.domain.entity.SysUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.alibaba.fastjson2.JSON;
import com.ruoyi.business.basic.domain.BsTenantApproval;
import com.ruoyi.business.basic.domain.BsTenantApprovalStep;
import com.ruoyi.business.basic.mapper.BsTenantApprovalMapper;
import com.ruoyi.business.basic.service.IBsTenantApprovalService;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.DateUtils;

/**
 * 租户审批配置Service业务层处理
 *
 * @author hongru
 * @date 2025-01-14
 */
@Service
public class BsTenantApprovalServiceImpl implements IBsTenantApprovalService {
    @Resource
    private BsTenantApprovalMapper bsTenantApprovalMapper;

    @Resource
    private SysUserMapper userMapper;

    @Resource
    private BsModuleApprovalConfigServiceImpl moduleApprovalConfigService;

    /**
     * 查询租户审批配置
     *
     * @param id 租户审批配置主键
     * @return 租户审批配置
     */
    @Override
    public BsTenantApproval selectBsTenantApprovalById(Long id) {
        BsTenantApproval approval = bsTenantApprovalMapper.selectBsTenantApprovalById(id);
        if (approval != null) {
            // 查询步骤数量
            int stepCount = bsTenantApprovalMapper.selectStepCountByApprovalId(id);
            approval.setStepCount(stepCount);

            // 查询关联的模块类型列表
            List<String> linkedModuleTypes = moduleApprovalConfigService.getModuleTypesByApprovalId(id);
            approval.setLinkedModuleTypes(linkedModuleTypes);
        }
        return approval;
    }

    /**
     * 查询租户审批配置列表
     * 
     * @param bsTenantApproval 租户审批配置
     * @return 租户审批配置
     */
    @Override
    public List<BsTenantApproval> selectBsTenantApprovalList(BsTenantApproval bsTenantApproval) {
        List<BsTenantApproval> list = bsTenantApprovalMapper.selectBsTenantApprovalList(bsTenantApproval);
        // 为每个审批配置查询步骤数量
        for (BsTenantApproval approval : list) {
            int stepCount = bsTenantApprovalMapper.selectStepCountByApprovalId(approval.getId());
            approval.setStepCount(stepCount);
        }
        return list;
    }

    /**
     * 新增租户审批配置
     *
     * @param bsTenantApproval 租户审批配置
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsTenantApproval(BsTenantApproval bsTenantApproval) {
        // 生成审批编号
        if (StringUtils.isEmpty(bsTenantApproval.getCode())) {
            bsTenantApproval.setCode(generateCode());
        }

        int rows = bsTenantApprovalMapper.insertBsTenantApproval(bsTenantApproval);
        insertBsTenantApprovalStep(bsTenantApproval);

        // 处理模块关联关系
        if (bsTenantApproval.getLinkedModuleTypes() != null) {
            moduleApprovalConfigService.updateModuleApprovalRelations(
                bsTenantApproval.getId(),
                bsTenantApproval.getName(),
                bsTenantApproval.getLinkedModuleTypes()
            );
        }

        return rows;
    }

    /**
     * 修改租户审批配置
     *
     * @param bsTenantApproval 租户审批配置
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsTenantApproval(BsTenantApproval bsTenantApproval) {
        bsTenantApprovalMapper.deleteBsTenantApprovalStepByApprovalId(bsTenantApproval.getId());
        insertBsTenantApprovalStep(bsTenantApproval);

        // 处理模块关联关系
        if (bsTenantApproval.getLinkedModuleTypes() != null) {
            moduleApprovalConfigService.updateModuleApprovalRelations(
                bsTenantApproval.getId(),
                bsTenantApproval.getName(),
                bsTenantApproval.getLinkedModuleTypes()
            );
        }

        return bsTenantApprovalMapper.updateBsTenantApproval(bsTenantApproval);
    }

    /**
     * 批量删除租户审批配置
     * 
     * @param ids 需要删除的租户审批配置主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsTenantApprovalByIds(Long[] ids) {
        bsTenantApprovalMapper.deleteBsTenantApprovalStepByApprovalIds(ids);
        return bsTenantApprovalMapper.deleteBsTenantApprovalByIds(ids);
    }

    /**
     * 删除租户审批配置信息
     * 
     * @param id 租户审批配置主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsTenantApprovalById(Long id) {
        bsTenantApprovalMapper.deleteBsTenantApprovalStepByApprovalId(id);
        return bsTenantApprovalMapper.deleteBsTenantApprovalById(id);
    }

    /**
     * 更新租户审批配置状态
     *
     * @param id 租户审批配置ID
     * @param status 状态
     * @return 结果
     */
    @Override
    public int updateBsTenantApprovalStatus(Long id, String status) {
        return bsTenantApprovalMapper.updateBsTenantApprovalStatus(id, status);
    }

    /**
     * 根据租户信息查询审批配置列表
     *
     * @param customerId 客户ID
     * @param agentId 代理商ID
     * @return 租户审批配置集合
     */
    @Override
    public List<BsTenantApproval> selectBsTenantApprovalByTenant(Long customerId, Long agentId) {
        return bsTenantApprovalMapper.selectBsTenantApprovalByTenant(customerId, agentId);
    }

    /**
     * 批量导出租户审批配置（JSON格式）
     *
     * @param ids 需要导出的数据主键集合
     * @return JSON字符串
     */
    @Override
    public String exportBsTenantApprovalToJson(Long[] ids) {
        List<BsTenantApproval> list = bsTenantApprovalMapper.selectBsTenantApprovalForExport(ids);
        return JSON.toJSONString(list);
    }

    /**
     * 批量导入租户审批配置（JSON格式）
     *
     * @param jsonData JSON字符串
     * @param customerId 客户ID
     * @param customerName 客户名称
     * @param agentId 代理商ID
     * @param agentName 代理商名称
     * @return 结果
     */
    @Transactional
    @Override
    public int importBsTenantApprovalFromJson(String jsonData, Long customerId, String customerName, Long agentId, String agentName) {
        try {
            List<BsTenantApproval> approvalList = JSON.parseArray(jsonData, BsTenantApproval.class);
            int successCount = 0;
            String username = SecurityUtils.getUsername();
            Date nowDate = new Date();
            
            for (BsTenantApproval approval : approvalList) {
                // 重置ID，作为新数据插入
                approval.setId(null);
                // 生成新的编号
                approval.setCode(generateCode());
                // 设置租户信息
                approval.setCustomerId(customerId);
                approval.setCustomerName(customerName);
                approval.setAgentId(agentId);
                approval.setAgentName(agentName);
                // 设置创建信息
                approval.setCreateBy(username);
                approval.setCreateTime(nowDate);
                approval.setUpdateBy(username);
                approval.setUpdateTime(nowDate);
                
                // 处理步骤信息
                if (approval.getBsTenantApprovalStepList() != null) {
                    for (BsTenantApprovalStep step : approval.getBsTenantApprovalStepList()) {
                        step.setId(null);
                        step.setCreateBy(username);
                        step.setCreateTime(nowDate);
                        step.setUpdateBy(username);
                        step.setUpdateTime(nowDate);
                    }
                }
                
                int result = insertBsTenantApproval(approval);
                if (result > 0) {
                    successCount++;
                }
            }
            return successCount;
        } catch (Exception e) {
            throw new RuntimeException("导入JSON数据失败：" + e.getMessage());
        }
    }

    /**
     * 生成租户审批配置编号
     *
     * @return 编号
     */
    @Override
    public String generateCode() {
        String prefix = "TA" + new SimpleDateFormat("yyyyMMdd").format(new Date());
        String maxCode = bsTenantApprovalMapper.selectMaxCodeByPrefix(prefix);
        
        if (StringUtils.isEmpty(maxCode)) {
            return prefix + "001";
        } else {
            String numberPart = maxCode.substring(prefix.length());
            int nextNumber = Integer.parseInt(numberPart) + 1;
            return prefix + String.format("%03d", nextNumber);
        }
    }

    /**
     * 新增租户审批配置步骤信息
     *
     * @param bsTenantApproval 租户审批配置对象
     */
    public void insertBsTenantApprovalStep(BsTenantApproval bsTenantApproval) {
        List<BsTenantApprovalStep> bsTenantApprovalStepList = bsTenantApproval.getBsTenantApprovalStepList();
        Long id = bsTenantApproval.getId();
        if (StringUtils.isNotNull(bsTenantApprovalStepList)) {
            List<BsTenantApprovalStep> list = bsTenantApprovalStepList;
            String username = SecurityUtils.getUsername();
            Date nowDate = DateUtils.getNowDate();

            for (BsTenantApprovalStep bsTenantApprovalStep : list) {
                // 清空ID，让数据库自动生成新的主键
                bsTenantApprovalStep.setId(null);
                bsTenantApprovalStep.setApprovalId(id);

                // 设置基本信息
                if (StringUtils.isEmpty(bsTenantApprovalStep.getDelFlag())) {
                    bsTenantApprovalStep.setDelFlag("0");
                }
                if (StringUtils.isEmpty(bsTenantApprovalStep.getCreateBy())) {
                    bsTenantApprovalStep.setCreateBy(username);
                }
                if (bsTenantApprovalStep.getCreateTime() == null) {
                    bsTenantApprovalStep.setCreateTime(nowDate);
                }
                bsTenantApprovalStep.setUpdateBy(username);
                bsTenantApprovalStep.setUpdateTime(nowDate);
            }
            if (list.size() > 0) {
                bsTenantApprovalMapper.batchBsTenantApprovalStep(list);
            }
        }
    }

    /**
     * 获取租户用户列表
     *
     * @return 用户列表
     */
    @Override
    public List<SysUser> getTenantUserList() {
        try {
            // 获取当前用户的部门ID
            Long currentDeptId = SecurityUtils.getDeptId();
            if (currentDeptId == null) {
                throw new RuntimeException("无法获取当前用户部门信息");
            }

            // 根据部门ID查询用户列表
            SysUser queryUser = new SysUser();
            queryUser.setDeptId(currentDeptId);
            queryUser.setStatus("0"); // 只查询正常状态的用户

            List<SysUser> userList = userMapper.selectUserList(queryUser);

            // 过滤掉敏感信息，只返回必要的字段
            return userList.stream().map(user -> {
                SysUser safeUser = new SysUser();
                safeUser.setUserId(user.getUserId());
                safeUser.setUserName(user.getUserName());
                safeUser.setNickName(user.getNickName());
                safeUser.setEmail(user.getEmail());
                safeUser.setPhonenumber(user.getPhonenumber());
                safeUser.setStatus(user.getStatus());
                if (user.getDept() != null) {
                    safeUser.setDept(user.getDept());
                }
                return safeUser;
            }).collect(Collectors.toList());

        } catch (Exception e) {
            throw new RuntimeException("获取租户用户列表失败: " + e.getMessage());
        }
    }
}
