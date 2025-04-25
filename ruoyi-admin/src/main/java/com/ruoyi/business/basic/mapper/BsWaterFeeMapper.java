package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsWaterFee;
import org.apache.ibatis.annotations.Param;

/**
 * 水费配置Mapper接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface BsWaterFeeMapper {
    /**
     * 查询水费配置
     * 
     * @param id 水费配置主键
     * @return 水费配置
     */
    BsWaterFee selectBsWaterFeeById(Long id);

    /**
     * 查询水费配置列表
     * 
     * @param bsWaterFee 水费配置
     * @return 水费配置集合
     */
    List<BsWaterFee> selectBsWaterFeeList(BsWaterFee bsWaterFee);

    /**
     * 新增水费配置
     * 
     * @param bsWaterFee 水费配置
     * @return 结果
     */
    int insertBsWaterFee(BsWaterFee bsWaterFee);

    /**
     * 修改水费配置
     * 
     * @param bsWaterFee 水费配置
     * @return 结果
     */
    int updateBsWaterFee(BsWaterFee bsWaterFee);

    /**
     * 删除水费配置
     * 
     * @param id 水费配置主键
     * @return 结果
     */
    int deleteBsWaterFeeById(Long id);

    /**
     * 批量删除水费配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsWaterFeeByIds(Long[] ids);

    Double getWaterFee(@Param("agentId") Long agentId,@Param("customerId") Long customerId);
}
