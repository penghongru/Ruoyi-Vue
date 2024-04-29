package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Container;
import com.ruoyi.business.domain.Transport;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 运输Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface TransportMapper {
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
     * 修改运输
     *
     * @param transport 运输
     * @return 结果
     */
    int updateTransport(Transport transport);

    /**
     * 删除运输
     *
     * @param transportId 运输主键
     * @return 结果
     */
    int deleteTransportByTransportId(Long transportId);

    /**
     * 批量删除运输
     *
     * @param transportIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTransportByTransportIds(Long[] transportIds);

    List<Transport> selectTransportByContainerId(@Param("containerId") Long containerId);

    int addContainer(@Param("transportId") Long transportId, @Param("containers") List<Container> containers);

    int deleteContainer(@Param("transportId") Long transportId, @Param("containerIds") List<Long> containerIdList);

    List<Transport> selectTransportBySalesOrderId(@Param("salesOrderId") Long salesOrderId);

    List<Container> selectContainerByTransport(@Param("transportId") Long transportId);
}
