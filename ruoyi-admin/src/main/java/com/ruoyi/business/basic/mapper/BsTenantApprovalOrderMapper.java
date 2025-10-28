package com.ruoyi.business.basic.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrder;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrderProcess;

/**
 * 租户审批单Mapper接口
 * 
 * @author hongru
 * @date 2025-01-14
 */
public interface BsTenantApprovalOrderMapper {
    /**
     * 查询租户审批单
     * 
     * @param id 租户审批单主键
     * @return 租户审批单
     */
    BsTenantApprovalOrder selectBsTenantApprovalOrderById(Long id);

    /**
     * 查询租户审批单列表
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 租户审批单集合
     */
    List<BsTenantApprovalOrder> selectBsTenantApprovalOrderList(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 新增租户审批单
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    int insertBsTenantApprovalOrder(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 修改租户审批单
     * 
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    int updateBsTenantApprovalOrder(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 删除租户审批单
     * 
     * @param id 租户审批单主键
     * @return 结果
     */
    int deleteBsTenantApprovalOrderById(Long id);

    /**
     * 批量删除租户审批单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsTenantApprovalOrderByIds(Long[] ids);

    /**
     * 批量删除租户审批单流程
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsTenantApprovalOrderProcessByOrderIds(Long[] ids);
    
    /**
     * 批量新增租户审批单流程
     * 
     * @param bsTenantApprovalOrderProcessList 租户审批单流程列表
     * @return 结果
     */
    int batchBsTenantApprovalOrderProcess(List<BsTenantApprovalOrderProcess> bsTenantApprovalOrderProcessList);
    
    /**
     * 通过租户审批单主键删除租户审批单流程信息
     *
     * @param id 租户审批单ID
     * @return 结果
     */
    int deleteBsTenantApprovalOrderProcessByOrderId(Long id);

    /**
     * 根据前缀查询最大编号
     *
     * @param prefix 编号前缀
     * @return 最大编号
     */
    String selectMaxCodeByPrefix(String prefix);

    /**
     * 查询当前用户待审批的租户审批单列表
     *
     * @param userId 用户ID
     * @return 租户审批单集合
     */
    List<BsTenantApprovalOrder> selectPendingApprovalOrdersByUserId(Long userId);

    /**
     * 查询租户审批单流程列表
     *
     * @param approvalOrderId 租户审批单ID
     * @return 租户审批单流程集合
     */
    List<BsTenantApprovalOrderProcess> selectBsTenantApprovalOrderProcessByOrderId(Long approvalOrderId);

    /**
     * 根据审批类型和数据ID查询审批单
     *
     * @param approvalType 审批类型
     * @param beApprovalId 待审批数据ID
     * @return 租户审批单
     */
    BsTenantApprovalOrder selectBsTenantApprovalOrderByTypeAndDataId(@Param("approvalType") String approvalType, @Param("beApprovalId") Long beApprovalId);

    /**
     * 更新租户审批单状态
     *
     * @param id 租户审批单ID
     * @param status 状态
     * @return 结果
     */
    int updateBsTenantApprovalOrderStatus(@Param("id") Long id, @Param("status") String status);

    /**
     * 更新租户审批单当前流程信息
     *
     * @param bsTenantApprovalOrder 租户审批单
     * @return 结果
     */
    int updateBsTenantApprovalOrderCurrentProcess(BsTenantApprovalOrder bsTenantApprovalOrder);

    /**
     * 查询产值记录数据
     *
     * @param deptId 部门ID（租户ID）
     * @param keyword 搜索关键词
     * @return 产值记录数据列表
     */
    List<Map<String, Object>> selectProductionRecordData(@Param("deptId") Long deptId, @Param("keyword") String keyword);

    /**
     * 查询物料损耗数据
     *
     * @param deptId 部门ID（租户ID）
     * @param keyword 搜索关键词
     * @return 物料损耗数据列表
     */
    List<Map<String, Object>> selectMaterialLossData(@Param("deptId") Long deptId, @Param("keyword") String keyword);

    /**
     * 查询设备停机记录数据
     *
     * @param deptId 部门ID（租户ID）
     * @param keyword 搜索关键词
     * @return 设备停机记录数据列表
     */
    List<Map<String, Object>> selectDeviceDowntimeData(@Param("deptId") Long deptId, @Param("keyword") String keyword);

    /**
     * 查询电耗数据
     *
     * @param deptId 部门ID（租户ID）
     * @param keyword 搜索关键词
     * @return 电耗数据列表
     */
    List<Map<String, Object>> selectPowerConsumptionData(@Param("deptId") Long deptId, @Param("keyword") String keyword);

    /**
     * 查询水耗数据
     *
     * @param deptId 部门ID（租户ID）
     * @param keyword 搜索关键词
     * @return 水耗数据列表
     */
    List<Map<String, Object>> selectWaterConsumptionData(@Param("deptId") Long deptId, @Param("keyword") String keyword);

    /**
     * 更新审批流程状态
     *
     * @param bsTenantApprovalOrderProcess 审批流程
     * @return 结果
     */
    int updateBsTenantApprovalOrderProcess(BsTenantApprovalOrderProcess bsTenantApprovalOrderProcess);

    /**
     * 更新审批单的数据和内容
     *
     * @param id 审批单ID
     * @param data 审批数据
     * @param content 审批内容
     * @return 结果
     */
    int updateApprovalOrderData(@Param("id") Long id, @Param("data") String data, @Param("content") String content);
}
