package com.ruoyi.storage.service;

import com.ruoyi.storage.domain.Outbound;
import com.ruoyi.storage.domain.OutboundDetail;
import com.ruoyi.storage.domain.OutboundImport;
import com.ruoyi.storage.domain.OutboundProductImport;

import java.util.List;

/**
 * 出库Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IOutboundService {
    /**
     * 查询出库
     *
     * @param id 出库主键
     * @return 出库
     */
    Outbound selectOutboundById(Long id);

    /**
     * 查询出库列表
     *
     * @param outbound 出库
     * @return 出库集合
     */
    List<Outbound> selectOutboundList(Outbound outbound);

    /**
     * 新增出库
     *
     * @param outbound 出库
     * @return 结果
     */
    int insertOutbound(Outbound outbound);

    /**
     * 批量新增出库
     *
     * @param outboundList 出库集合
     * @return 结果
     */
    int insertOutboundBatch(List<Outbound> outboundList);

    /**
     * 修改出库
     *
     * @param outbound 出库
     * @return 结果
     */
    int updateOutbound(Outbound outbound);

    /**
     * 批量修改出库
     *
     * @param outboundList 出库集合
     * @return 结果
     */
    int updateOutboundBatch(List<Outbound> outboundList);

    /**
     * 批量删除出库
     *
     * @param ids 需要删除的出库主键集合
     * @return 结果
     */
    int deleteOutboundByIds(Long[] ids);

    /**
     * 删除出库信息
     *
     * @param id 出库主键
     * @return 结果
     */
    int deleteOutboundById(Long id);

    List<Outbound> reactImportData(List<OutboundImport> importList);

    List<OutboundDetail> reactProductImportData(List<OutboundProductImport> importList);
}
