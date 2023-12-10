package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.TransportPanel;

/**
 * 运输面板Mapper接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface TransportPanelMapper {
    /**
     * 查询运输面板
     * 
     * @param id 运输面板主键
     * @return 运输面板
     */
     TransportPanel selectTransportPanelById(Long id);

    /**
     * 查询运输面板列表
     * 
     * @param transportPanel 运输面板
     * @return 运输面板集合
     */
     List<TransportPanel> selectTransportPanelList(TransportPanel transportPanel);

    /**
     * 新增运输面板
     * 
     * @param transportPanel 运输面板
     * @return 结果
     */
     int insertTransportPanel(TransportPanel transportPanel);

    /**
     * 修改运输面板
     * 
     * @param transportPanel 运输面板
     * @return 结果
     */
     int updateTransportPanel(TransportPanel transportPanel);

    /**
     * 删除运输面板
     * 
     * @param id 运输面板主键
     * @return 结果
     */
     int deleteTransportPanelById(Long id);

    /**
     * 批量删除运输面板
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteTransportPanelByIds(Long[] ids);
}
