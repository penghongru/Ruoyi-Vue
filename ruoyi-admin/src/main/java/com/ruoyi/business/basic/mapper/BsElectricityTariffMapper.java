package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsElectricityTariff;
import org.apache.ibatis.annotations.Param;

/**
 * 电费配置Mapper接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface BsElectricityTariffMapper {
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
     * 修改电费配置
     * 
     * @param bsElectricityTariff 电费配置
     * @return 结果
     */
    int updateBsElectricityTariff(BsElectricityTariff bsElectricityTariff);

    /**
     * 删除电费配置
     * 
     * @param id 电费配置主键
     * @return 结果
     */
    int deleteBsElectricityTariffById(Long id);

    /**
     * 批量删除电费配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsElectricityTariffByIds(Long[] ids);

    Double getElectricityTariff(@Param("agentId") Long agentId,@Param("customerId") Long customerId);

    BsElectricityTariff selectBsElectricityTariffBelong(@Param("agentId") Long agentId,@Param("customerId") Long customerId);
}
