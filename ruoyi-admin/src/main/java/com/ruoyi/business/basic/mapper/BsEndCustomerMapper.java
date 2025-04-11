package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEndCustomer;

/**
 * 终端客户Mapper接口
 * 
 * @author hongru
 * @date 2025-04-12
 */
public interface BsEndCustomerMapper {
    /**
     * 查询终端客户
     * 
     * @param id 终端客户主键
     * @return 终端客户
     */
    BsEndCustomer selectBsEndCustomerById(Long id);

    /**
     * 查询终端客户列表
     * 
     * @param bsEndCustomer 终端客户
     * @return 终端客户集合
     */
    List<BsEndCustomer> selectBsEndCustomerList(BsEndCustomer bsEndCustomer);

    /**
     * 新增终端客户
     * 
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    int insertBsEndCustomer(BsEndCustomer bsEndCustomer);

    /**
     * 修改终端客户
     * 
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    int updateBsEndCustomer(BsEndCustomer bsEndCustomer);

    /**
     * 删除终端客户
     * 
     * @param id 终端客户主键
     * @return 结果
     */
    int deleteBsEndCustomerById(Long id);

    /**
     * 批量删除终端客户
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsEndCustomerByIds(Long[] ids);
}
