package com.ruoyi.business.transport.service;

import java.util.List;
import com.ruoyi.business.transport.domain.NorthLandTransport;

/**
 * 北方运输车队Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface INorthLandTransportService {
    /**
     * 查询北方运输车队
     * 
     * @param id 北方运输车队主键
     * @return 北方运输车队
     */
    NorthLandTransport selectNorthLandTransportById(Long id);

    /**
     * 查询北方运输车队列表
     * 
     * @param northLandTransport 北方运输车队
     * @return 北方运输车队集合
     */
    List<NorthLandTransport> selectNorthLandTransportList(NorthLandTransport northLandTransport);

    /**
     * 新增北方运输车队
     * 
     * @param northLandTransport 北方运输车队
     * @return 结果
     */
    int insertNorthLandTransport(NorthLandTransport northLandTransport);

    /**
     * 批量新增北方运输车队
     *
     * @param northLandTransportList 北方运输车队集合
     * @return 结果
     */
    int insertNorthLandTransportBatch(List<NorthLandTransport> northLandTransportList);

    /**
     * 修改北方运输车队
     * 
     * @param northLandTransport 北方运输车队
     * @return 结果
     */
    int updateNorthLandTransport(NorthLandTransport northLandTransport);

    /**
     * 批量修改北方运输车队
     * 
     * @param northLandTransportList 北方运输车队集合
     * @return 结果
     */
    int updateNorthLandTransportBatch(List<NorthLandTransport> northLandTransportList);

    /**
     * 批量删除北方运输车队
     * 
     * @param ids 需要删除的北方运输车队主键集合
     * @return 结果
     */
    int deleteNorthLandTransportByIds(Long[] ids);

    /**
     * 删除北方运输车队信息
     * 
     * @param id 北方运输车队主键
     * @return 结果
     */
    int deleteNorthLandTransportById(Long id);
}
