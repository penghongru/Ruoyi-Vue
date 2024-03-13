package com.ruoyi.business.service;

import com.ruoyi.business.domain.Transport;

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
    Transport selectTransportByTransportId(Long transportId);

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
    int insertTransport(Transport transport);

    /**
     * 批量新增运输
     *
     * @param transportList 运输集合
     * @return 结果
     */
    int insertTransportBatch(List<Transport> transportList);

    /**
     * 修改运输
     *
     * @param transport 运输
     * @return 结果
     */
    int updateTransport(Transport transport);

    /**
     * 批量修改运输
     *
     * @param transportList 运输集合
     * @return 结果
     */
    int updateTransportBatch(List<Transport> transportList);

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
