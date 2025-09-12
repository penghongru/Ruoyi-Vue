package com.ruoyi.business.after.mapper;

import java.util.List;
import com.ruoyi.business.after.domain.BsPartRequestBillStatusLog;

/**
 * 配件申请单状态流转日志Mapper接口
 * 
 * @author ruoyi
 * @date 2025-01-15
 */
public interface BsPartRequestBillStatusLogMapper {
    /**
     * 查询配件申请单状态流转日志
     * 
     * @param id 配件申请单状态流转日志主键
     * @return 配件申请单状态流转日志
     */
    BsPartRequestBillStatusLog selectBsPartRequestBillStatusLogById(Long id);

    /**
     * 根据配件申请单ID查询状态流转日志列表
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 配件申请单状态流转日志集合
     */
    List<BsPartRequestBillStatusLog> selectByPartRequestBillId(Long partRequestBillId);

    /**
     * 查询配件申请单状态流转日志列表
     * 
     * @param bsPartRequestBillStatusLog 配件申请单状态流转日志
     * @return 配件申请单状态流转日志集合
     */
    List<BsPartRequestBillStatusLog> selectBsPartRequestBillStatusLogList(BsPartRequestBillStatusLog bsPartRequestBillStatusLog);

    /**
     * 新增配件申请单状态流转日志
     * 
     * @param bsPartRequestBillStatusLog 配件申请单状态流转日志
     * @return 结果
     */
    int insertBsPartRequestBillStatusLog(BsPartRequestBillStatusLog bsPartRequestBillStatusLog);

    /**
     * 修改配件申请单状态流转日志
     * 
     * @param bsPartRequestBillStatusLog 配件申请单状态流转日志
     * @return 结果
     */
    int updateBsPartRequestBillStatusLog(BsPartRequestBillStatusLog bsPartRequestBillStatusLog);

    /**
     * 删除配件申请单状态流转日志
     * 
     * @param id 配件申请单状态流转日志主键
     * @return 结果
     */
    int deleteBsPartRequestBillStatusLogById(Long id);

    /**
     * 根据配件申请单ID删除状态流转日志
     * 
     * @param partRequestBillId 配件申请单ID
     * @return 结果
     */
    int deleteByPartRequestBillId(Long partRequestBillId);

    /**
     * 批量删除配件申请单状态流转日志
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsPartRequestBillStatusLogByIds(Long[] ids);
}
