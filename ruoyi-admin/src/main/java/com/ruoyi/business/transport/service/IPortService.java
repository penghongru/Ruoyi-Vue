package com.ruoyi.business.transport.service;

import java.util.List;
import com.ruoyi.business.transport.domain.Port;

/**
 * 港口Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface IPortService {
    /**
     * 查询港口
     * 
     * @param id 港口主键
     * @return 港口
     */
    Port selectPortById(Long id);

    /**
     * 查询港口列表
     * 
     * @param port 港口
     * @return 港口集合
     */
    List<Port> selectPortList(Port port);

    /**
     * 新增港口
     * 
     * @param port 港口
     * @return 结果
     */
    int insertPort(Port port);

    /**
     * 批量新增港口
     *
     * @param portList 港口集合
     * @return 结果
     */
    int insertPortBatch(List<Port> portList);

    /**
     * 修改港口
     * 
     * @param port 港口
     * @return 结果
     */
    int updatePort(Port port);

    /**
     * 批量修改港口
     * 
     * @param portList 港口集合
     * @return 结果
     */
    int updatePortBatch(List<Port> portList);

    /**
     * 批量删除港口
     * 
     * @param ids 需要删除的港口主键集合
     * @return 结果
     */
    int deletePortByIds(Long[] ids);

    /**
     * 删除港口信息
     * 
     * @param id 港口主键
     * @return 结果
     */
    int deletePortById(Long id);
}
