package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.LandTransport;

/**
 * 陆路运输Mapper接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface LandTransportMapper {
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
     * @param landTransport 陆路运输
     * @return 陆路运输集合
     */
     List<LandTransport> selectLandTransportList(LandTransport landTransport);

    /**
     * 查询陆路运输列表
     *
     * @param  ids
     * @return 陆路运输集合
     */
     List<LandTransport> selectLandTransportListByIds(Long[] ids);

    /**
     * 新增陆路运输
     * 
     * @param landTransport 陆路运输
     * @return 结果
     */
     int insertLandTransport(LandTransport landTransport);

    /**
     * 修改陆路运输
     * 
     * @param landTransport 陆路运输
     * @return 结果
     */
     int updateLandTransport(LandTransport landTransport);

    /**
     * 删除陆路运输
     * 
     * @param id 陆路运输主键
     * @return 结果
     */
     int deleteLandTransportById(Long id);

    /**
     * 批量删除陆路运输
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteLandTransportByIds(Long[] ids);
}
