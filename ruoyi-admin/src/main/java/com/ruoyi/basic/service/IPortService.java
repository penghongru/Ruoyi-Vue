package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.Port;
import com.ruoyi.basic.domain.PortWrapper;

/**
 * 港口Service接口
 * 
 * @author hongru
 * @date 2023-12-07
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

    PortWrapper wrapper(Port company);

    /**
     * 新增港口
     * 
     * @param port 港口
     * @return 结果
     */
    PortWrapper insertPort(PortWrapper port);

    /**
     * 修改港口
     * 
     * @param port 港口
     * @return 结果
     */
    PortWrapper updatePort(PortWrapper port);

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
