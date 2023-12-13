package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.PortPound;

/**
 * 港口过磅Mapper接口
 * 
 * @author hongru
 * @date 2023-12-14
 */
public interface PortPoundMapper {
    /**
     * 查询港口过磅
     * 
     * @param id 港口过磅主键
     * @return 港口过磅
     */
     PortPound selectPortPoundById(Long id);

    /**
     * 查询港口过磅列表
     * 
     * @param portPound 港口过磅
     * @return 港口过磅集合
     */
     List<PortPound> selectPortPoundList(PortPound portPound);

    /**
     * 查询港口过磅列表
     *
     * @param  ids
     * @return 港口过磅集合
     */
     List<PortPound> selectPortPoundListByIds(Long[] ids);

    /**
     * 新增港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
     int insertPortPound(PortPound portPound);

    /**
     * 修改港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
     int updatePortPound(PortPound portPound);

    /**
     * 删除港口过磅
     * 
     * @param id 港口过磅主键
     * @return 结果
     */
     int deletePortPoundById(Long id);

    /**
     * 批量删除港口过磅
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deletePortPoundByIds(Long[] ids);
}
