package com.ruoyi.business.purchase.mapper;

import java.util.List;
import com.ruoyi.business.purchase.domain.Finance;
import com.ruoyi.business.purchase.domain.FinanceContract;

/**
 * 融资公司Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface FinanceMapper {
    /**
     * 查询融资公司
     * 
     * @param id 融资公司主键
     * @return 融资公司
     */
    Finance selectFinanceById(Long id);

    /**
     * 查询融资公司列表
     * 
     * @param finance 融资公司
     * @return 融资公司集合
     */
    List<Finance> selectFinanceList(Finance finance);

    /**
     * 新增融资公司
     * 
     * @param finance 融资公司
     * @return 结果
     */
    int insertFinance(Finance finance);

    /**
     * 修改融资公司
     * 
     * @param finance 融资公司
     * @return 结果
     */
    int updateFinance(Finance finance);

    /**
     * 删除融资公司
     * 
     * @param id 融资公司主键
     * @return 结果
     */
    int deleteFinanceById(Long id);

    /**
     * 批量删除融资公司
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteFinanceByIds(Long[] ids);

    /**
     * 批量删除融资协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteFinanceContractByFinanceIds(Long[] ids);
    
    /**
     * 批量新增融资协议
     * 
     * @param financeContractList 融资协议列表
     * @return 结果
     */
    int batchFinanceContract(List<FinanceContract> financeContractList);
    

    /**
     * 通过融资公司主键删除融资协议信息
     * 
     * @param id 融资公司ID
     * @return 结果
     */
    int deleteFinanceContractByFinanceId(Long id);
}
