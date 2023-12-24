package com.ruoyi.transport.mapper;

import com.ruoyi.transport.domain.SeaTransport;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 海运Mapper接口
 * 
 * @author hongru
 * @date 2023-12-21
 */
public interface SeaTransportMapper {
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
     * @param seaTransport 海运
     * @return 海运集合
     */
     List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport);

    /**
     * 查询海运列表
     *
     * @param  ids
     * @return 海运集合
     */
     List<SeaTransport> selectSeaTransportListByIds(Long[] ids);

    /**
     * 新增海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
     int insertSeaTransport(SeaTransport seaTransport);

    /**
     * 修改海运
     * 
     * @param seaTransport 海运
     * @return 结果
     */
     int updateSeaTransport(SeaTransport seaTransport);

    /**
     * 删除海运
     * 
     * @param id 海运主键
     * @return 结果
     */
     int deleteSeaTransportById(Long id);

    /**
     * 批量删除海运
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteSeaTransportByIds(Long[] ids);

    int countTotal(Date date);

    Long selectSeaTransportByVoyage(@Param("voyage") String voyage);
}
