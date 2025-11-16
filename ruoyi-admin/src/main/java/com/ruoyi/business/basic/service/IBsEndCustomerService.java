package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEndCustomer;

/**
 * 终端客户Service接口
 * 
 * @author hongru
 * @date 2025-04-12
 */
public interface IBsEndCustomerService {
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
     * 批量新增终端客户
     *
     * @param bsEndCustomerList 终端客户集合
     * @return 结果
     */
    int insertBsEndCustomerBatch(List<BsEndCustomer> bsEndCustomerList);

    /**
     * 修改终端客户
     * 
     * @param bsEndCustomer 终端客户
     * @return 结果
     */
    int updateBsEndCustomer(BsEndCustomer bsEndCustomer);

    /**
     * 批量修改终端客户
     * 
     * @param bsEndCustomerList 终端客户集合
     * @return 结果
     */
    int updateBsEndCustomerBatch(List<BsEndCustomer> bsEndCustomerList);

    /**
     * 批量删除终端客户
     * 
     * @param ids 需要删除的终端客户主键集合
     * @return 结果
     */
    int deleteBsEndCustomerByIds(Long[] ids);

    /**
     * 删除终端客户信息
     * 
     * @param id 终端客户主键
     * @return 结果
     */
    int deleteBsEndCustomerById(Long id);

    boolean containsCustomer(Long deptId);

    /**
     * 同步终端客户的销售人员信息到下级设备
     *
     * @param customerId 终端客户ID
     * @return 影响的记录数
     */
    int syncSalesToDevices(Long customerId);
}
