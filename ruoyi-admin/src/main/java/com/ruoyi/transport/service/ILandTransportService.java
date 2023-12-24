package com.ruoyi.transport.service;

import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.domain.LandTransportWrapper;

import java.util.Date;
import java.util.List;

/**
 * 陆运Service接口
 * 
 * @author hongru
 * @date 2023-12-21
 */
public interface ILandTransportService {
    LandTransportWrapper wrapper(LandTransport landTransport);

    /**
     * 查询陆运
     * 
     * @param id 陆运主键
     * @return 陆运
     */
     LandTransport selectLandTransportById(Long id);

    /**
     * 查询陆运列表
     *
     * @param  ids
     * @return 陆运集合
     */
    List<LandTransport> selectLandTransportListByIds(Long[] ids);

    /**
     * 查询陆运列表
     * 
     * @param landTransport 陆运
     * @return 陆运集合
     */
     List<LandTransport> selectLandTransportList(LandTransport landTransport);

    /**
     * 新增陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
     LandTransport insertLandTransport(LandTransport landTransport);

    /**
     * 修改陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
     LandTransport updateLandTransport(LandTransport landTransport);

    /**
     * 批量删除陆运
     * 
     * @param ids 需要删除的陆运主键集合
     * @return 结果
     */
     int deleteLandTransportByIds(Long[] ids);

    /**
     * 删除陆运信息
     * 
     * @param id 陆运主键
     * @return 结果
     */
     int deleteLandTransportById(Long id);

    int countTotal(Date date);

    Long selectLandTransportByNum(String num);
}
