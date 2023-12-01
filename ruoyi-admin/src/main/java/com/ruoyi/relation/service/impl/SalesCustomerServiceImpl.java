package com.ruoyi.relation.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.relation.mapper.SalesCustomerMapper;
import com.ruoyi.relation.domain.SalesCustomer;
import com.ruoyi.relation.service.ISalesCustomerService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售客户Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class SalesCustomerServiceImpl implements ISalesCustomerService {
    @Resource
    private SalesCustomerMapper salesCustomerMapper;

    /**
     * 查询销售客户
     * 
     * @param id 销售客户主键
     * @return 销售客户
     */
    @Override
    public SalesCustomer selectSalesCustomerById(Long id) {
        return salesCustomerMapper.selectSalesCustomerById(id);
    }

    /**
     * 查询销售客户列表
     * 
     * @param salesCustomer 销售客户
     * @return 销售客户
     */
    @Override
    public List<SalesCustomer> selectSalesCustomerList(SalesCustomer salesCustomer) {
        return salesCustomerMapper.selectSalesCustomerList(salesCustomer);
    }

    /**
     * 新增销售客户
     * 
     * @param salesCustomer 销售客户
     * @return 结果
     */
    @Override
    public int insertSalesCustomer(SalesCustomer salesCustomer) {
        salesCustomer.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesCustomer.setCreateTime(DateUtils.getNowDate());
        salesCustomer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesCustomer.setUpdateTime(DateUtils.getNowDate());
        return salesCustomerMapper.insertSalesCustomer(salesCustomer);
    }

    /**
     * 修改销售客户
     * 
     * @param salesCustomer 销售客户
     * @return 结果
     */
    @Override
    public int updateSalesCustomer(SalesCustomer salesCustomer) {
        salesCustomer.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesCustomer.setUpdateTime(DateUtils.getNowDate());
        return salesCustomerMapper.updateSalesCustomer(salesCustomer);
    }

    /**
     * 批量删除销售客户
     * 
     * @param ids 需要删除的销售客户主键
     * @return 结果
     */
    @Override
    public int deleteSalesCustomerByIds(Long[] ids) {
        return salesCustomerMapper.deleteSalesCustomerByIds(ids);
    }

    /**
     * 删除销售客户信息
     * 
     * @param id 销售客户主键
     * @return 结果
     */
    @Override
    public int deleteSalesCustomerById(Long id) {
        return salesCustomerMapper.deleteSalesCustomerById(id);
    }
}
