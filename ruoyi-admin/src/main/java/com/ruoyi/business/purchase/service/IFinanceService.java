package com.ruoyi.business.purchase.service;

import java.util.List;
import com.ruoyi.business.purchase.domain.Finance;

/**
 * 融资公司Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface IFinanceService {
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
     * 批量新增融资公司
     *
     * @param financeList 融资公司集合
     * @return 结果
     */
    int insertFinanceBatch(List<Finance> financeList);

    /**
     * 修改融资公司
     * 
     * @param finance 融资公司
     * @return 结果
     */
    int updateFinance(Finance finance);

    /**
     * 批量修改融资公司
     * 
     * @param financeList 融资公司集合
     * @return 结果
     */
    int updateFinanceBatch(List<Finance> financeList);

    /**
     * 批量删除融资公司
     * 
     * @param ids 需要删除的融资公司主键集合
     * @return 结果
     */
    int deleteFinanceByIds(Long[] ids);

    /**
     * 删除融资公司信息
     * 
     * @param id 融资公司主键
     * @return 结果
     */
    int deleteFinanceById(Long id);
}
