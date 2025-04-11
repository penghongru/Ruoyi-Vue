package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsEndCustomerMapper;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsEndCustomerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 终端客户Service业务层处理
 *
 * @author hongru
 * @date 2025-04-12
 */
@Service
public class BsEndCustomerServiceImpl implements IBsEndCustomerService {
    @Resource
    private BsEndCustomerMapper bsEndCustomerMapper;

    /**
     * 查询终端客户
     *
     * @param id 终端客户主键
     * @return 终端客户
     */
    @Override
    public BsEndCustomer selectBsEndCustomerById(Long id) {
        return bsEndCustomerMapper.selectBsEndCustomerById(id);
    }

    /**
     * 查询终端客户列表
     *
     * @param bsEndCustomer 终端客户
     * @return 终端客户
     */
    @Override
    public List<BsEndCustomer> selectBsEndCustomerList(BsEndCustomer bsEndCustomer) {
        return bsEndCustomerMapper.selectBsEndCustomerList(bsEndCustomer);
    }

    /**
     * 新增终端客户
     *
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    @Override
    public int insertBsEndCustomer(BsEndCustomer bsEndCustomer) {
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
    @Override
    public int updateBsEndCustomer(BsEndCustomer bsEndCustomer) {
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
    @Override
    public int deleteBsEndCustomerByIds(Long[] ids) {
        return bsEndCustomerMapper.deleteBsEndCustomerByIds(ids);
    }

    /**
     * 删除终端客户信息
     *
     * @param id 终端客户主键
     * @return 结果
     */
    @Override
    public int deleteBsEndCustomerById(Long id) {
        return bsEndCustomerMapper.deleteBsEndCustomerById(id);
    }
}
