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
import com.ruoyi.business.mapper.BsEngineerAfterSaleMapper;
import com.ruoyi.business.domain.BsEngineerAfterSale;
import com.ruoyi.business.service.IBsEngineerAfterSaleService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 售后工程师Service业务层处理
 *
 * @author hongru
 * @date 2025-02-14
 */
@Service
public class BsEngineerAfterSaleServiceImpl implements IBsEngineerAfterSaleService {
    @Resource
    private BsEngineerAfterSaleMapper bsEngineerAfterSaleMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询售后工程师
     *
     * @param id 售后工程师主键
     * @return 售后工程师
     */
    @Transactional
    @Override
    public BsEngineerAfterSale selectBsEngineerAfterSaleById(Long id) {
        BsEngineerAfterSale bsEngineerAfterSale = bsEngineerAfterSaleMapper.selectBsEngineerAfterSaleById(id);
        SysUser sysUser = sysUserMapper.selectUserById(bsEngineerAfterSale.getUserId());
        BeanUtils.copyBeanProp(bsEngineerAfterSale, sysUser);
        bsEngineerAfterSale.setPassword(null);
        return bsEngineerAfterSale;
    }

    /**
     * 查询售后工程师列表
     *
     * @param bsEngineerAfterSale 售后工程师
     * @return 售后工程师
     */
    @Override
    public List<BsEngineerAfterSale> selectBsEngineerAfterSaleList(BsEngineerAfterSale bsEngineerAfterSale) {
        return Optional.ofNullable(bsEngineerAfterSaleMapper.selectBsEngineerAfterSaleList(bsEngineerAfterSale))
                .orElse(Collections.emptyList())
                .stream()
                .peek(obj -> obj.setPassword(null))
                .collect(Collectors.toList());
    }

    /**
     * 新增售后工程师
     *
     * @param bsEngineerAfterSale 售后工程师
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsEngineerAfterSale(BsEngineerAfterSale bsEngineerAfterSale) {
        if (StringUtils.isNotEmpty(bsEngineerAfterSale.getPassword())) {
            bsEngineerAfterSale.setPassword(configService.selectConfigByKey("sys.user.initPassword"));
        }
        bsEngineerAfterSale.setPassword(SecurityUtils.encryptPassword(bsEngineerAfterSale.getPassword()));
        sysUserMapper.insertUser(bsEngineerAfterSale);
        return bsEngineerAfterSaleMapper.insertBsEngineerAfterSale(bsEngineerAfterSale);
    }

    @Transactional
    @Override
    public int insertBsEngineerAfterSaleBatch(List<BsEngineerAfterSale> bsEngineerAfterSaleList) {
        return StreamUtil.of(bsEngineerAfterSaleList)
                .mapToInt(this::insertBsEngineerAfterSale)
                .sum();
    }

    /**
     * 修改售后工程师
     *
     * @param bsEngineerAfterSale 售后工程师
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsEngineerAfterSale(BsEngineerAfterSale bsEngineerAfterSale) {
        if (StringUtils.isNotEmpty(bsEngineerAfterSale.getPassword())) {
            bsEngineerAfterSale.setPassword(SecurityUtils.encryptPassword(bsEngineerAfterSale.getPassword()));
        }
        sysUserMapper.updateUser(bsEngineerAfterSale);
        return bsEngineerAfterSaleMapper.updateBsEngineerAfterSale(bsEngineerAfterSale);
    }

    @Transactional
    @Override
    public int updateBsEngineerAfterSaleBatch(List<BsEngineerAfterSale> bsEngineerAfterSaleList) {
        return StreamUtil.of(bsEngineerAfterSaleList)
                .mapToInt(this::updateBsEngineerAfterSale)
                .sum();
    }

    /**
     * 批量删除售后工程师
     *
     * @param ids 需要删除的售后工程师主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEngineerAfterSaleByIds(Long[] ids) {
        sysUserMapper.deleteUserByIds(ids);
        return bsEngineerAfterSaleMapper.deleteBsEngineerAfterSaleByIds(ids);
    }

    /**
     * 删除售后工程师信息
     *
     * @param id 售后工程师主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEngineerAfterSaleById(Long id) {
        sysUserMapper.deleteUserById(id);
        return bsEngineerAfterSaleMapper.deleteBsEngineerAfterSaleById(id);
    }
}
