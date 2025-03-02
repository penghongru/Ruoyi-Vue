package com.ruoyi.business.transport.service;

import java.util.List;
import com.ruoyi.business.transport.domain.SouthLandTransport;

/**
 * 南方物流公司Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ISouthLandTransportService {
    /**
     * 查询南方物流公司
     * 
     * @param id 南方物流公司主键
     * @return 南方物流公司
     */
    SouthLandTransport selectSouthLandTransportById(Long id);

    /**
     * 查询南方物流公司列表
     * 
     * @param southLandTransport 南方物流公司
     * @return 南方物流公司集合
     */
    List<SouthLandTransport> selectSouthLandTransportList(SouthLandTransport southLandTransport);

    /**
     * 新增南方物流公司
     * 
     * @param southLandTransport 南方物流公司
     * @return 结果
     */
    int insertSouthLandTransport(SouthLandTransport southLandTransport);

    /**
     * 批量新增南方物流公司
     *
     * @param southLandTransportList 南方物流公司集合
     * @return 结果
     */
    int insertSouthLandTransportBatch(List<SouthLandTransport> southLandTransportList);

    /**
     * 修改南方物流公司
     * 
     * @param southLandTransport 南方物流公司
     * @return 结果
     */
    int updateSouthLandTransport(SouthLandTransport southLandTransport);

    /**
     * 批量修改南方物流公司
     * 
     * @param southLandTransportList 南方物流公司集合
     * @return 结果
     */
    int updateSouthLandTransportBatch(List<SouthLandTransport> southLandTransportList);

    /**
     * 批量删除南方物流公司
     * 
     * @param ids 需要删除的南方物流公司主键集合
     * @return 结果
     */
    int deleteSouthLandTransportByIds(Long[] ids);

    /**
     * 删除南方物流公司信息
     * 
     * @param id 南方物流公司主键
     * @return 结果
     */
    int deleteSouthLandTransportById(Long id);
}
