package com.ruoyi.business.purchase.mapper;

import java.util.List;
import com.ruoyi.business.purchase.domain.FinanceContract;

/**
 * 融资协议Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface FinanceContractMapper {
    /**
     * 查询融资协议
     * 
     * @param id 融资协议主键
     * @return 融资协议
     */
    FinanceContract selectFinanceContractById(Long id);

    /**
     * 查询融资协议列表
     * 
     * @param financeContract 融资协议
     * @return 融资协议集合
     */
    List<FinanceContract> selectFinanceContractList(FinanceContract financeContract);

    /**
     * 新增融资协议
     * 
     * @param financeContract 融资协议
     * @return 结果
     */
    int insertFinanceContract(FinanceContract financeContract);

    /**
     * 修改融资协议
     * 
     * @param financeContract 融资协议
     * @return 结果
     */
    int updateFinanceContract(FinanceContract financeContract);

    /**
     * 删除融资协议
     * 
     * @param id 融资协议主键
     * @return 结果
     */
    int deleteFinanceContractById(Long id);

    /**
     * 批量删除融资协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteFinanceContractByIds(Long[] ids);
}
