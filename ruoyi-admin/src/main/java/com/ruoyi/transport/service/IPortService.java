package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.Port;

/**
 * 港口管理Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IPortService {
    /**
     * 查询港口管理
     * 
     * @param id 港口管理主键
     * @return 港口管理
     */
    Port selectPortById(Long id);

    /**
     * 查询港口管理列表
     * 
     * @param port 港口管理
     * @return 港口管理集合
     */
    List<Port> selectPortList(Port port);

    /**
     * 新增港口管理
     * 
     * @param port 港口管理
     * @return 结果
     */
    int insertPort(Port port);

    /**
     * 批量新增港口管理
     *
     * @param portList 港口管理集合
     * @return 结果
     */
    int insertPortBatch(List<Port> portList);

    /**
     * 修改港口管理
     * 
     * @param port 港口管理
     * @return 结果
     */
    int updatePort(Port port);

    /**
     * 批量修改港口管理
     * 
     * @param portList 港口管理集合
     * @return 结果
     */
    int updatePortBatch(List<Port> portList);

    /**
     * 批量删除港口管理
     * 
     * @param ids 需要删除的港口管理主键集合
     * @return 结果
     */
    int deletePortByIds(Long[] ids);

    /**
     * 删除港口管理信息
     * 
     * @param id 港口管理主键
     * @return 结果
     */
    int deletePortById(Long id);
}
