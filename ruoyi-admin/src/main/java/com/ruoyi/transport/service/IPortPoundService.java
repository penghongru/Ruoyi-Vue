package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.PortPound;
import com.ruoyi.transport.domain.PortPoundWrapper;

/**
 * 港口过磅Service接口
 * 
 * @author hongru
 * @date 2023-12-14
 */
public interface IPortPoundService {
    PortPoundWrapper wrapper(PortPound storeOutboundDetail);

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
     * @param  ids
     * @return 港口过磅集合
     */
    List<PortPound> selectPortPoundListByIds(Long[] ids);

    /**
     * 查询港口过磅列表
     * 
     * @param portPound 港口过磅
     * @return 港口过磅集合
     */
     List<PortPound> selectPortPoundList(PortPound portPound);

    /**
     * 新增港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
    PortPoundWrapper insertPortPound(PortPoundWrapper portPound);

    /**
     * 修改港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
    PortPoundWrapper updatePortPound(PortPoundWrapper portPound);

    /**
     * 批量删除港口过磅
     * 
     * @param ids 需要删除的港口过磅主键集合
     * @return 结果
     */
     int deletePortPoundByIds(Long[] ids);

    /**
     * 删除港口过磅信息
     * 
     * @param id 港口过磅主键
     * @return 结果
     */
     int deletePortPoundById(Long id);
}
