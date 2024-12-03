package com.ruoyi.business.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.domain.GwFactoryDetail;

/**
 * 工厂明细Service接口
 *
 * @author hongru
 * @date 2024-12-03
 */
public interface IGwFactoryDetailService {
    /**
     * 查询工厂明细
     *
     * @param storageId 工厂明细主键
     * @return 工厂明细
     */
    GwFactoryDetail selectGwFactoryDetailByStorageId(Long storageId);

    /**
     * 查询工厂明细列表
     *
     * @param gwFactoryDetail 工厂明细
     * @return 工厂明细集合
     */
    List<GwFactoryDetail> selectGwFactoryDetailList(GwFactoryDetail gwFactoryDetail);

    /**
     * 新增工厂明细
     *
     * @param gwFactoryDetail 工厂明细
     * @return 结果
     */
    int insertGwFactoryDetail(GwFactoryDetail gwFactoryDetail);

    /**
     * 批量新增工厂明细
     *
     * @param gwFactoryDetailList 工厂明细集合
     * @return 结果
     */
    int insertGwFactoryDetailBatch(List<GwFactoryDetail> gwFactoryDetailList);

    /**
     * 修改工厂明细
     *
     * @param gwFactoryDetail 工厂明细
     * @return 结果
     */
    int updateGwFactoryDetail(GwFactoryDetail gwFactoryDetail);

    /**
     * 批量修改工厂明细
     *
     * @param gwFactoryDetailList 工厂明细集合
     * @return 结果
     */
    int updateGwFactoryDetailBatch(List<GwFactoryDetail> gwFactoryDetailList);

    /**
     * 批量删除工厂明细
     *
     * @param storageIds 需要删除的工厂明细主键集合
     * @return 结果
     */
    int deleteGwFactoryDetailByStorageIds(Long[] storageIds);

    /**
     * 删除工厂明细信息
     *
     * @param storageId 工厂明细主键
     * @return 结果
     */
    int deleteGwFactoryDetailByStorageId(Long storageId);

    Map<String, Object> sumTotal(GwFactoryDetail gwFactoryDetail);
}
