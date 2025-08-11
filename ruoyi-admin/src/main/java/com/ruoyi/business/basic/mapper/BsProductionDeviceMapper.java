package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsProductionDevice;

/**
 * 生产设备Mapper接口
 * 
 * @author hongru
 * @date 2025-06-09
 */
public interface BsProductionDeviceMapper {
    /**
     * 查询生产设备
     * 
     * @param id 生产设备主键
     * @return 生产设备
     */
    BsProductionDevice selectBsProductionDeviceById(Long id);

    /**
     * 查询生产设备列表
     * 
     * @param bsProductionDevice 生产设备
     * @return 生产设备集合
     */
    List<BsProductionDevice> selectBsProductionDeviceList(BsProductionDevice bsProductionDevice);

    /**
     * 新增生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    int insertBsProductionDevice(BsProductionDevice bsProductionDevice);

    /**
     * 批量新增生产设备
     *
     * @param bsProductionDeviceList 生产设备集合
     * @return 结果
     */
    int insertBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList);

    /**
     * 根据编码列表查询生产设备列表
     *
     * @param codes 生产设备编码列表
     * @return 生产设备集合
     */
    List<BsProductionDevice> selectBsProductionDeviceByCodes(List<String> codes);

    /**
     * 修改生产设备
     * 
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    int updateBsProductionDevice(BsProductionDevice bsProductionDevice);

    /**
     * 删除生产设备
     * 
     * @param id 生产设备主键
     * @return 结果
     */
    int deleteBsProductionDeviceById(Long id);

    /**
     * 批量删除生产设备
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductionDeviceByIds(Long[] ids);
}
