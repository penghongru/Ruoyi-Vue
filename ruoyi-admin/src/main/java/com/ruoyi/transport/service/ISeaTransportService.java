package com.ruoyi.transport.service;

import com.ruoyi.transport.domain.SeaTransport;
import com.ruoyi.transport.domain.SeaTransportWrapper;

import java.util.Date;
import java.util.List;

/**
 * 海运Service接口
 * 
 * @author hongru
 * @date 2023-12-21
 */
public interface ISeaTransportService {
    SeaTransportWrapper wrapper(SeaTransport seaTransport);

    /**
     * 查询海运
     * 
     * @param id 海运主键
     * @return 海运
     */
     SeaTransport selectSeaTransportById(Long id);

    /**
     * 查询海运列表
     *
     * @param  ids
     * @return 海运集合
     */
    List<SeaTransport> selectSeaTransportListByIds(Long[] ids);

    /**
     * 查询海运列表
     * 
     * @param seaTransport 海运
     * @return 海运集合
     */
     List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport);

    /**
     * 新增海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
     SeaTransport insertSeaTransport(SeaTransport seaTransport);

    /**
     * 修改海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
     SeaTransport updateSeaTransport(SeaTransport seaTransport);

    /**
     * 批量删除海运
     * 
     * @param ids 需要删除的海运主键集合
     * @return 结果
     */
     int deleteSeaTransportByIds(Long[] ids);

    /**
     * 删除海运信息
     * 
     * @param id 海运主键
     * @return 结果
     */
     int deleteSeaTransportById(Long id);

    int countTotal(Date date);

    Long selectSeaTransportByVoyage(String voyage);
}
