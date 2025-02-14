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
import com.ruoyi.business.mapper.BsEndCustomerMapper;
import com.ruoyi.business.domain.BsEndCustomer;
import com.ruoyi.business.service.IBsEndCustomerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 终端客户Service业务层处理
 *
 * @author hongru
 * @date 2025-02-14
 */
@Service
public class BsEndCustomerServiceImpl implements IBsEndCustomerService {
    @Resource
    private BsEndCustomerMapper bsEndCustomerMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private ISysConfigService configService;

    /**
     * 查询终端客户
     *
     * @param id 终端客户主键
     * @return 终端客户
     */
    @Transactional
    @Override
    public BsEndCustomer selectBsEndCustomerById(Long id) {
        BsEndCustomer bsEndCustomer = bsEndCustomerMapper.selectBsEndCustomerById(id);
        SysUser sysUser = sysUserMapper.selectUserById(bsEndCustomer.getUserId());
        BeanUtils.copyBeanProp(bsEndCustomer, sysUser);
        bsEndCustomer.setPassword(null);
        return bsEndCustomer;
    }

    /**
     * 查询终端客户列表
     *
     * @param bsEndCustomer 终端客户
     * @return 终端客户
     */
    @Override
    public List<BsEndCustomer> selectBsEndCustomerList(BsEndCustomer bsEndCustomer) {
        return Optional.ofNullable(bsEndCustomerMapper.selectBsEndCustomerList(bsEndCustomer))
                .orElse(Collections.emptyList())
                .stream()
                .peek(obj -> obj.setPassword(null))
                .collect(Collectors.toList());
    }

    /**
     * 新增终端客户
     *
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsEndCustomer(BsEndCustomer bsEndCustomer) {
        if (StringUtils.isNotEmpty(bsEndCustomer.getPassword())) {
            bsEndCustomer.setPassword(configService.selectConfigByKey("sys.user.initPassword"));
        }
        bsEndCustomer.setPassword(SecurityUtils.encryptPassword(bsEndCustomer.getPassword()));
        sysUserMapper.insertUser(bsEndCustomer);
        return bsEndCustomerMapper.insertBsEndCustomer(bsEndCustomer);
    }

    @Transactional
    @Override
    public int insertBsEndCustomerBatch(List<BsEndCustomer> bsEndCustomerList) {
        return StreamUtil.of(bsEndCustomerList)
                .mapToInt(this::insertBsEndCustomer)
                .sum();
    }

    /**
     * 修改终端客户
     *
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsEndCustomer(BsEndCustomer bsEndCustomer) {
        if (StringUtils.isNotEmpty(bsEndCustomer.getPassword())) {
            bsEndCustomer.setPassword(SecurityUtils.encryptPassword(bsEndCustomer.getPassword()));
        }
        sysUserMapper.updateUser(bsEndCustomer);
        return bsEndCustomerMapper.updateBsEndCustomer(bsEndCustomer);
    }

    @Transactional
    @Override
    public int updateBsEndCustomerBatch(List<BsEndCustomer> bsEndCustomerList) {
        return StreamUtil.of(bsEndCustomerList)
                .mapToInt(this::updateBsEndCustomer)
                .sum();
    }

    /**
     * 批量删除终端客户
     *
     * @param ids 需要删除的终端客户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEndCustomerByIds(Long[] ids) {
        sysUserMapper.deleteUserByIds(ids);
        return bsEndCustomerMapper.deleteBsEndCustomerByIds(ids);
    }

    /**
     * 删除终端客户信息
     *
     * @param id 终端客户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsEndCustomerById(Long id) {
        sysUserMapper.deleteUserById(id);
        return bsEndCustomerMapper.deleteBsEndCustomerById(id);
    }
}
