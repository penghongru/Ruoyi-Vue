package com.ruoyi.business.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.BsAgentMapper;
import com.ruoyi.business.domain.BsAgent;
import com.ruoyi.business.service.IBsAgentService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 代理商Service业务层处理
 *
 * @author hongru
 * @date 2025-02-14
 */
@Service
public class BsAgentServiceImpl implements IBsAgentService {
    @Resource
    private BsAgentMapper bsAgentMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询代理商
     *
     * @param id 代理商主键
     * @return 代理商
     */
    @Transactional
    @Override
    public BsAgent selectBsAgentById(Long id) {
        BsAgent bsAgent = bsAgentMapper.selectBsAgentById(id);
        SysUser sysUser = sysUserMapper.selectUserById(bsAgent.getUserId());
        BeanUtils.copyBeanProp(bsAgent, sysUser);
        bsAgent.setPassword(null);
        return bsAgent;
    }

    /**
     * 查询代理商列表
     *
     * @param bsAgent 代理商
     * @return 代理商
     */
    @Override
    public List<BsAgent> selectBsAgentList(BsAgent bsAgent) {
        return Optional.ofNullable(bsAgentMapper.selectBsAgentList(bsAgent))
                .orElse(Collections.emptyList())
                .stream()
                .peek(obj -> obj.setPassword(null))
                .collect(Collectors.toList());
    }

    /**
     * 新增代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsAgent(BsAgent bsAgent) {
        if (StringUtils.isNotEmpty(bsAgent.getPassword())) {
            bsAgent.setPassword(configService.selectConfigByKey("sys.user.initPassword"));
        }
        bsAgent.setPassword(SecurityUtils.encryptPassword(bsAgent.getPassword()));
        sysUserMapper.insertUser(bsAgent);
        return bsAgentMapper.insertBsAgent(bsAgent);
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
    @Transactional
    @Override
    public int updateBsAgent(BsAgent bsAgent) {
        if (StringUtils.isNotEmpty(bsAgent.getPassword())) {
            bsAgent.setPassword(SecurityUtils.encryptPassword(bsAgent.getPassword()));
        }
        sysUserMapper.updateUser(bsAgent);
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
    @Transactional
    @Override
    public int deleteBsAgentByIds(Long[] ids) {
        sysUserMapper.deleteUserByIds(ids);
        return bsAgentMapper.deleteBsAgentByIds(ids);
    }

    /**
     * 删除代理商信息
     *
     * @param id 代理商主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsAgentById(Long id) {
        sysUserMapper.deleteUserById(id);
        return bsAgentMapper.deleteBsAgentById(id);
    }
}
