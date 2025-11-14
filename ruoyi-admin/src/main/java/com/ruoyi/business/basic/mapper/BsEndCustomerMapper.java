package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import org.apache.ibatis.annotations.Param;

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

    /**
     * 查询指定范围内终端客户的最大ID
     *
     * @param minId 最小ID
     * @param maxId 最大ID
     * @return 最大ID
     */
    Long selectMaxCustomerIdInRange(@Param("minId") Long minId, @Param("maxId") Long maxId);

    /**
     * 根据用户ID查询终端客户信息
     *
     * @param userId 用户ID
     * @return 终端客户信息
     */
    BsEndCustomer selectBsEndCustomerByUserId(@Param("userId") Long userId);

    int countByDeptId(Long deptId);

    /**
     * 根据渠道伙伴ID批量更新终端客户的销售人员信息
     *
     * @param agentId 渠道伙伴ID
     * @param salesId 销售人员ID
     * @param salesName 销售人员名称
     * @return 更新的记录数
     */
    int updateSalesByAgentId(@Param("agentId") Long agentId,
                             @Param("salesId") Long salesId,
                             @Param("salesName") String salesName);
}

