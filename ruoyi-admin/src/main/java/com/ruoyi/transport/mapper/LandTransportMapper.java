package com.ruoyi.transport.mapper;

import com.ruoyi.transport.domain.LandTransport;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 陆运Mapper接口
 * 
 * @author hongru
 * @date 2023-12-21
 */
public interface LandTransportMapper {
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
     * @param landTransport 陆运
     * @return 陆运集合
     */
     List<LandTransport> selectLandTransportList(LandTransport landTransport);

    /**
     * 查询陆运列表
     *
     * @param  ids
     * @return 陆运集合
     */
     List<LandTransport> selectLandTransportListByIds(Long[] ids);

    /**
     * 新增陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
     int insertLandTransport(LandTransport landTransport);

    /**
     * 修改陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
     int updateLandTransport(LandTransport landTransport);

    /**
     * 删除陆运
     * 
     * @param id 陆运主键
     * @return 结果
     */
     int deleteLandTransportById(Long id);

    /**
     * 批量删除陆运
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteLandTransportByIds(Long[] ids);

    int countTotal(Date date);

    Long selectLandTransportByNum(@Param("num") String num);
}
