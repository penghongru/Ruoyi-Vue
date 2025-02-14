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
import com.ruoyi.business.mapper.BsSalesMapper;
import com.ruoyi.business.domain.BsSales;
import com.ruoyi.business.service.IBsSalesService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 销售人员Service业务层处理
 *
 * @author hongru
 * @date 2025-02-14
 */
@Service
public class BsSalesServiceImpl implements IBsSalesService {
    @Resource
    private BsSalesMapper bsSalesMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询销售人员
     *
     * @param id 销售人员主键
     * @return 销售人员
     */
    @Override
    public BsSales selectBsSalesById(Long id) {
        BsSales bsSales = bsSalesMapper.selectBsSalesById(id);
        SysUser sysUser = sysUserMapper.selectUserById(bsSales.getUserId());
        BeanUtils.copyBeanProp(bsSales, sysUser);
        bsSales.setPassword(null);
        return bsSales;
    }

    /**
     * 查询销售人员列表
     *
     * @param bsSales 销售人员
     * @return 销售人员
     */
    @Override
    public List<BsSales> selectBsSalesList(BsSales bsSales) {
        return Optional.ofNullable(bsSalesMapper.selectBsSalesList(bsSales))
                .orElse(Collections.emptyList())
                .stream()
                .peek(obj -> obj.setPassword(null))
                .collect(Collectors.toList());
    }

    /**
     * 新增销售人员
     *
     * @param bsSales 销售人员
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsSales(BsSales bsSales) {
        if (StringUtils.isNotEmpty(bsSales.getPassword())) {
            bsSales.setPassword(configService.selectConfigByKey("sys.user.initPassword"));
        }
        bsSales.setPassword(SecurityUtils.encryptPassword(bsSales.getPassword()));
        sysUserMapper.insertUser(bsSales);
        return bsSalesMapper.insertBsSales(bsSales);
    }

    @Transactional
    @Override
    public int insertBsSalesBatch(List<BsSales> bsSalesList) {
        return StreamUtil.of(bsSalesList)
                .mapToInt(this::insertBsSales)
                .sum();
    }

    /**
     * 修改销售人员
     *
     * @param bsSales 销售人员
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsSales(BsSales bsSales) {
        if (StringUtils.isNotEmpty(bsSales.getPassword())) {
            bsSales.setPassword(SecurityUtils.encryptPassword(bsSales.getPassword()));
        }
        sysUserMapper.updateUser(bsSales);
        return bsSalesMapper.updateBsSales(bsSales);
    }

    @Transactional
    @Override
    public int updateBsSalesBatch(List<BsSales> bsSalesList) {
        return StreamUtil.of(bsSalesList)
                .mapToInt(this::updateBsSales)
                .sum();
    }

    /**
     * 批量删除销售人员
     *
     * @param ids 需要删除的销售人员主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsSalesByIds(Long[] ids) {
        sysUserMapper.deleteUserByIds(ids);
        return bsSalesMapper.deleteBsSalesByIds(ids);
    }

    /**
     * 删除销售人员信息
     *
     * @param id 销售人员主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsSalesById(Long id) {
        sysUserMapper.deleteUserById(id);
        return bsSalesMapper.deleteBsSalesById(id);
    }
}
