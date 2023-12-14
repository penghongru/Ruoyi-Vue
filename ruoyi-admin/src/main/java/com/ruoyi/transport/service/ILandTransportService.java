package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.domain.LandTransportWrapper;

/**
 * 陆路运输Service接口
 * 
 * @author hongru
 * @date 2023-12-14
 */
public interface ILandTransportService {
    LandTransportWrapper wrapper(LandTransport landTransport);

    /**
     * 查询陆路运输
     * 
     * @param id 陆路运输主键
     * @return 陆路运输
     */
     LandTransport selectLandTransportById(Long id);

    /**
     * 查询陆路运输列表
     *
     * @param  ids
     * @return 陆路运输集合
     */
    List<LandTransport> selectLandTransportListByIds(Long[] ids);

    /**
     * 查询陆路运输列表
     * 
     * @param landTransport 陆路运输
     * @return 陆路运输集合
     */
     List<LandTransport> selectLandTransportList(LandTransport landTransport);

    /**
     * 新增陆路运输
     * 
     * @param landTransport 陆路运输
     * @return 结果
     */
     LandTransport insertLandTransport(LandTransport landTransport);

    /**
     * 修改陆路运输
     * 
     * @param landTransport 陆路运输
     * @return 结果
     */
     LandTransport updateLandTransport(LandTransport landTransport);

    /**
     * 批量删除陆路运输
     * 
     * @param ids 需要删除的陆路运输主键集合
     * @return 结果
     */
     int deleteLandTransportByIds(Long[] ids);

    /**
     * 删除陆路运输信息
     * 
     * @param id 陆路运输主键
     * @return 结果
     */
     int deleteLandTransportById(Long id);
}
