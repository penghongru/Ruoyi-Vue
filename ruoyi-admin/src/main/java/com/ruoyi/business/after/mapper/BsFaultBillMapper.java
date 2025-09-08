package com.ruoyi.business.after.mapper;

import java.util.List;
import com.ruoyi.business.after.domain.BsFaultBill;
import org.apache.ibatis.annotations.Param;

/**
 * 故障管理Mapper接口
 *
 * @author hongru
 * @date 2025-02-19
 */
public interface BsFaultBillMapper {
    /**
     * 查询故障管理
     * 
     * @param id 故障管理主键
     * @return 故障管理
     */
    BsFaultBill selectBsFaultBillById(Long id);

    /**
     * 查询故障管理列表
     * 
     * @param bsFaultBill 故障管理
     * @return 故障管理集合
     */
    List<BsFaultBill> selectBsFaultBillList(BsFaultBill bsFaultBill);

    /**
     * 新增故障管理
     * 
     * @param bsFaultBill 故障管理
     * @return 结果
     */
    int insertBsFaultBill(BsFaultBill bsFaultBill);

    /**
     * 修改故障管理
     * 
     * @param bsFaultBill 故障管理
     * @return 结果
     */
    int updateBsFaultBill(BsFaultBill bsFaultBill);

    /**
     * 删除故障管理
     * 
     * @param id 故障管理主键
     * @return 结果
     */
    int deleteBsFaultBillById(Long id);

    /**
     * 批量删除故障管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsFaultBillByIds(Long[] ids);

    /**
     * 查询设备的进行中故障管理单
     *
     * @param deviceId 设备ID
     * @param status 故障状态（进行中）
     * @return 故障管理单列表
     */
    List<BsFaultBill> selectActiveFaultBillsByDeviceId(@Param("deviceId") Long deviceId, @Param("status") String status);

    /**
     * 根据设备ID和描述查询进行中的故障管理单
     *
     * @param deviceId 设备ID
     * @param description 故障描述（包含属性信息）
     * @param status 故障状态（进行中）
     * @return 故障管理单
     */
    BsFaultBill selectActiveFaultBillByDeviceAndDesc(@Param("deviceId") Long deviceId,
                                                     @Param("description") String description,
                                                     @Param("status") String status);
}
