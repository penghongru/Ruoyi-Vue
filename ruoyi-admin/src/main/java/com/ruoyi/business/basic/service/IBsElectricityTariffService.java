package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsElectricityTariff;

/**
 * 电费配置Service接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface IBsElectricityTariffService {
    /**
     * 查询电费配置
     * 
     * @param id 电费配置主键
     * @return 电费配置
     */
    BsElectricityTariff selectBsElectricityTariffById(Long id);

    /**
     * 查询电费配置列表
     * 
     * @param bsElectricityTariff 电费配置
     * @return 电费配置集合
     */
    List<BsElectricityTariff> selectBsElectricityTariffList(BsElectricityTariff bsElectricityTariff);

    /**
     * 新增电费配置
     * 
     * @param bsElectricityTariff 电费配置
     * @return 结果
     */
    int insertBsElectricityTariff(BsElectricityTariff bsElectricityTariff);

    /**
     * 批量新增电费配置
     *
     * @param bsElectricityTariffList 电费配置集合
     * @return 结果
     */
    int insertBsElectricityTariffBatch(List<BsElectricityTariff> bsElectricityTariffList);

    /**
     * 修改电费配置
     * 
     * @param bsElectricityTariff 电费配置
     * @return 结果
     */
    int updateBsElectricityTariff(BsElectricityTariff bsElectricityTariff);

    /**
     * 批量修改电费配置
     * 
     * @param bsElectricityTariffList 电费配置集合
     * @return 结果
     */
    int updateBsElectricityTariffBatch(List<BsElectricityTariff> bsElectricityTariffList);

    /**
     * 批量删除电费配置
     * 
     * @param ids 需要删除的电费配置主键集合
     * @return 结果
     */
    int deleteBsElectricityTariffByIds(Long[] ids);

    /**
     * 删除电费配置信息
     * 
     * @param id 电费配置主键
     * @return 结果
     */
    int deleteBsElectricityTariffById(Long id);

    Double getElectricityTariff(Long agentId, Long customerId);

    BsElectricityTariff getElectricityTariffBelong(Long agentId, Long customerId);
}
