package com.ruoyi.business.transport.service;

import java.util.List;
import com.ruoyi.business.transport.domain.SeaTransport;

/**
 * 海运公司Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ISeaTransportService {
    /**
     * 查询海运公司
     * 
     * @param id 海运公司主键
     * @return 海运公司
     */
    SeaTransport selectSeaTransportById(Long id);

    /**
     * 查询海运公司列表
     * 
     * @param seaTransport 海运公司
     * @return 海运公司集合
     */
    List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport);

    /**
     * 新增海运公司
     * 
     * @param seaTransport 海运公司
     * @return 结果
     */
    int insertSeaTransport(SeaTransport seaTransport);

    /**
     * 批量新增海运公司
     *
     * @param seaTransportList 海运公司集合
     * @return 结果
     */
    int insertSeaTransportBatch(List<SeaTransport> seaTransportList);

    /**
     * 修改海运公司
     * 
     * @param seaTransport 海运公司
     * @return 结果
     */
    int updateSeaTransport(SeaTransport seaTransport);

    /**
     * 批量修改海运公司
     * 
     * @param seaTransportList 海运公司集合
     * @return 结果
     */
    int updateSeaTransportBatch(List<SeaTransport> seaTransportList);

    /**
     * 批量删除海运公司
     * 
     * @param ids 需要删除的海运公司主键集合
     * @return 结果
     */
    int deleteSeaTransportByIds(Long[] ids);

    /**
     * 删除海运公司信息
     * 
     * @param id 海运公司主键
     * @return 结果
     */
    int deleteSeaTransportById(Long id);
}
