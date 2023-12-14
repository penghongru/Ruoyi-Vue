package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ShipPackageFee;

/**
 * 集装箱费用Mapper接口
 * 
 * @author hongru
 * @date 2023-12-15
 */
public interface ShipPackageFeeMapper {
    /**
     * 查询集装箱费用
     * 
     * @param id 集装箱费用主键
     * @return 集装箱费用
     */
     ShipPackageFee selectShipPackageFeeById(Long id);

    /**
     * 查询集装箱费用列表
     * 
     * @param shipPackageFee 集装箱费用
     * @return 集装箱费用集合
     */
     List<ShipPackageFee> selectShipPackageFeeList(ShipPackageFee shipPackageFee);

    /**
     * 查询集装箱费用列表
     *
     * @param  ids
     * @return 集装箱费用集合
     */
     List<ShipPackageFee> selectShipPackageFeeListByIds(Long[] ids);

    /**
     * 新增集装箱费用
     * 
     * @param shipPackageFee 集装箱费用
     * @return 结果
     */
     int insertShipPackageFee(ShipPackageFee shipPackageFee);

    /**
     * 修改集装箱费用
     * 
     * @param shipPackageFee 集装箱费用
     * @return 结果
     */
     int updateShipPackageFee(ShipPackageFee shipPackageFee);

    /**
     * 删除集装箱费用
     * 
     * @param id 集装箱费用主键
     * @return 结果
     */
     int deleteShipPackageFeeById(Long id);

    /**
     * 批量删除集装箱费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteShipPackageFeeByIds(Long[] ids);
}
