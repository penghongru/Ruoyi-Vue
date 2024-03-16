package com.ruoyi.business.service;

import com.ruoyi.business.domain.Transport;
import com.ruoyi.business.domain.request.body.TransportWrapper;

import java.util.List;

/**
 * 运输Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface ITransportService {
    /**
     * 查询运输
     *
     * @param transportId 运输主键
     * @return 运输
     */
    TransportWrapper selectTransportByTransportId(Long transportId);

    /**
     * 查询运输列表
     *
     * @param transport 运输
     * @return 运输集合
     */
    List<Transport> selectTransportList(Transport transport);

    /**
     * 新增运输
     *
     * @param transport 运输
     * @return 结果
     */
    int insertTransport(TransportWrapper transport);

    /**
     * 批量新增运输
     *
     * @param transportList 运输集合
     * @return 结果
     */
    int insertTransportBatch(List<TransportWrapper> transportList);

    /**
     * 修改运输
     *
     * @param transport 运输
     * @return 结果
     */
    int updateTransport(TransportWrapper transport);

    /**
     * 批量修改运输
     *
     * @param transportList 运输集合
     * @return 结果
     */
    int updateTransportBatch(List<TransportWrapper> transportList);

    /**
     * 批量删除运输
     *
     * @param transportIds 需要删除的运输主键集合
     * @return 结果
     */
    int deleteTransportByTransportIds(Long[] transportIds);

    /**
     * 删除运输信息
     *
     * @param transportId 运输主键
     * @return 结果
     */
    int deleteTransportByTransportId(Long transportId);

    int addContainer(Long transportId, String containerIds);

    int deleteContainer(Long transportId, String containerIds);
}
