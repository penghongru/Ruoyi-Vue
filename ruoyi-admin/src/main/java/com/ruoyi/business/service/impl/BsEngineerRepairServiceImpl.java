package com.ruoyi.business.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ruoyi.business.domain.BsAgent;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.BsEngineerRepairMapper;
import com.ruoyi.business.domain.BsEngineerRepair;
import com.ruoyi.business.service.IBsEngineerRepairService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 维修工程师Service业务层处理
 *
 * @author hongru
 * @date 2025-02-14
 */
@Service
public class BsEngineerRepairServiceImpl implements IBsEngineerRepairService {
    @Resource
    private BsEngineerRepairMapper bsEngineerRepairMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询维修工程师
     *
     * @param id 维修工程师主键
     * @return 维修工程师
     */
    @Override
    public BsEngineerRepair selectBsEngineerRepairById(Long id) {
        BsEngineerRepair bsEngineerRepair = bsEngineerRepairMapper.selectBsEngineerRepairById(id);
        SysUser sysUser = sysUserMapper.selectUserById(bsEngineerRepair.getUserId());
        BeanUtils.copyBeanProp(bsEngineerRepair, sysUser);
        bsEngineerRepair.setPassword(null);
        return bsEngineerRepair;
    }

    /**
     * 查询维修工程师列表
     *
     * @param bsEngineerRepair 维修工程师
     * @return 维修工程师
     */
    @Override
    public List<BsEngineerRepair> selectBsEngineerRepairList(BsEngineerRepair bsEngineerRepair) {
        return Optional.ofNullable(bsEngineerRepairMapper.selectBsEngineerRepairList(bsEngineerRepair))
                .orElse(Collections.emptyList())
                .stream()
                .peek(obj -> obj.setPassword(null))
                .collect(Collectors.toList());
    }

    /**
     * 新增维修工程师
     *
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsEngineerRepair(BsEngineerRepair bsEngineerRepair) {
        if (StringUtils.isNotEmpty(bsEngineerRepair.getPassword())) {
            bsEngineerRepair.setPassword(configService.selectConfigByKey("sys.user.initPassword"));
        }
        bsEngineerRepair.setPassword(SecurityUtils.encryptPassword(bsEngineerRepair.getPassword()));
        sysUserMapper.insertUser(bsEngineerRepair);
        return bsEngineerRepairMapper.insertBsEngineerRepair(bsEngineerRepair);
    }

    @Transactional
    @Override
    public int insertBsEngineerRepairBatch(List<BsEngineerRepair> bsEngineerRepairList) {
        return StreamUtil.of(bsEngineerRepairList)
                .mapToInt(this::insertBsEngineerRepair)
                .sum();
    }

    /**
     * 修改维修工程师
     *
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsEngineerRepair(BsEngineerRepair bsEngineerRepair) {
        if (StringUtils.isNotEmpty(bsEngineerRepair.getPassword())) {
            bsEngineerRepair.setPassword(SecurityUtils.encryptPassword(bsEngineerRepair.getPassword()));
        }
        sysUserMapper.updateUser(bsEngineerRepair);
        return bsEngineerRepairMapper.updateBsEngineerRepair(bsEngineerRepair);
    }

    @Transactional
    @Override
    public int updateBsEngineerRepairBatch(List<BsEngineerRepair> bsEngineerRepairList) {
        return StreamUtil.of(bsEngineerRepairList)
                .mapToInt(this::updateBsEngineerRepair)
                .sum();
    }

    /**
     * 批量删除维修工程师
     *
     * @param ids 需要删除的维修工程师主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEngineerRepairByIds(Long[] ids) {
        sysUserMapper.deleteUserByIds(ids);
        return bsEngineerRepairMapper.deleteBsEngineerRepairByIds(ids);
    }

    /**
     * 删除维修工程师信息
     *
     * @param id 维修工程师主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEngineerRepairById(Long id) {
        sysUserMapper.deleteUserById(id);
        return bsEngineerRepairMapper.deleteBsEngineerRepairById(id);
    }
}
