package com.ruoyi.finance.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.finance.domain.FinanceFeeWrapper;
import com.ruoyi.finance.service.ICompanyReceiveAccountService;
import org.springframework.stereotype.Service;
import com.ruoyi.finance.mapper.FinanceFeeMapper;
import com.ruoyi.finance.domain.FinanceFee;
import com.ruoyi.finance.service.IFinanceFeeService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 财务费用Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-18
 */
@Service
public class FinanceFeeServiceImpl implements IFinanceFeeService {
    @Resource
    private FinanceFeeMapper financeFeeMapper;

    @Resource
    private ICompanyReceiveAccountService companyReceiveAccountService;

    @Override
    public FinanceFeeWrapper wrapper(FinanceFee financeFee) {
        FinanceFeeWrapper wrapper = new FinanceFeeWrapper();
        wrapper.copySource(financeFee);
        wrapper.setAccountInfo(companyReceiveAccountService.selectCompanyReceiveAccountById(wrapper.getAccountId()));
        return wrapper;
    }

    /**
     * 查询财务费用
     * 
     * @param id 财务费用主键
     * @return 财务费用
     */
    @Override
    public FinanceFee selectFinanceFeeById(Long id) {
        return financeFeeMapper.selectFinanceFeeById(id);
    }

    /**
     * 查询财务费用列表
     * 
     * @param financeFee 财务费用
     * @return 财务费用
     */
    @Override
    public List<FinanceFee> selectFinanceFeeList(FinanceFee financeFee) {
        return financeFeeMapper.selectFinanceFeeList(financeFee);
    }


    /**
     * 查询财务费用列表
     *
     * @param  ids
     * @return 财务费用集合
     */
    @Override
    public List<FinanceFee> selectFinanceFeeListByIds(Long[] ids){
        return financeFeeMapper.selectFinanceFeeListByIds(ids);
    }

    /**
     * 新增财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
    @Override
    public FinanceFee insertFinanceFee(FinanceFee financeFee) {
        financeFee.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeFee.setCreateTime(DateUtils.getNowDate());
        financeFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeFee.setUpdateTime(DateUtils.getNowDate());
        financeFeeMapper.insertFinanceFee(financeFee);
        return financeFee;
    }

    /**
     * 修改财务费用
     * 
     * @param financeFee 财务费用
     * @return 结果
     */
    @Override
    public FinanceFee updateFinanceFee(FinanceFee financeFee) {
        financeFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeFee.setUpdateTime(DateUtils.getNowDate());
        financeFeeMapper.updateFinanceFee(financeFee);
        return financeFee;
    }

    /**
     * 批量删除财务费用
     * 
     * @param ids 需要删除的财务费用主键
     * @return 结果
     */
    @Override
    public int deleteFinanceFeeByIds(Long[] ids) {
        return financeFeeMapper.deleteFinanceFeeByIds(ids);
    }

    /**
     * 删除财务费用信息
     * 
     * @param id 财务费用主键
     * @return 结果
     */
    @Override
    public int deleteFinanceFeeById(Long id) {
        return financeFeeMapper.deleteFinanceFeeById(id);
    }
}
