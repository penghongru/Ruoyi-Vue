package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.GwCompanyDetail;
import com.ruoyi.business.domain.GwFactoryDetail;

/**
 * 工厂明细Mapper接口
 *
 * @author hongru
 * @date 2024-12-03
 */
public interface GwFactoryDetailMapper {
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
     * 修改工厂明细
     *
     * @param gwFactoryDetail 工厂明细
     * @return 结果
     */
    int updateGwFactoryDetail(GwFactoryDetail gwFactoryDetail);

    /**
     * 删除工厂明细
     *
     * @param storageId 工厂明细主键
     * @return 结果
     */
    int deleteGwFactoryDetailByStorageId(Long storageId);

    /**
     * 批量删除工厂明细
     *
     * @param storageIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwFactoryDetailByStorageIds(Long[] storageIds);

    Double sumReceive(GwFactoryDetail gwFactoryDetail);

    Double sumPay(GwFactoryDetail gwFactoryDetail);

}
