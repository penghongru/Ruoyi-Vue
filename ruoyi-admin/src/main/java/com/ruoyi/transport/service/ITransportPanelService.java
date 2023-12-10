package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.TransportPanel;
import com.ruoyi.transport.domain.TransportPanelWrapper;

/**
 * 运输面板Service接口
 * 
 * @author hongru
 * @date 2023-12-10
 */
public interface ITransportPanelService {
    TransportPanelWrapper wrapper(TransportPanel transportPanel);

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
     TransportPanel insertTransportPanel(TransportPanel transportPanel);

    /**
     * 修改运输面板
     * 
     * @param transportPanel 运输面板
     * @return 结果
     */
     TransportPanel updateTransportPanel(TransportPanel transportPanel);

    /**
     * 批量删除运输面板
     * 
     * @param ids 需要删除的运输面板主键集合
     * @return 结果
     */
     int deleteTransportPanelByIds(Long[] ids);

    /**
     * 删除运输面板信息
     * 
     * @param id 运输面板主键
     * @return 结果
     */
     int deleteTransportPanelById(Long id);
}
