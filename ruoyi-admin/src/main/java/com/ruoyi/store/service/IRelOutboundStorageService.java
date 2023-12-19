package com.ruoyi.store.service;

import java.util.List;
import com.ruoyi.store.domain.RelOutboundStorage;
import com.ruoyi.store.domain.RelOutboundStorageWrapper;

/**
 * 出入关系库Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface IRelOutboundStorageService {
    RelOutboundStorageWrapper wrapper(RelOutboundStorage relOutboundStorage);

    /**
     * 查询出入关系库
     * 
     * @param storageId 出入关系库主键
     * @return 出入关系库
     */
     RelOutboundStorage selectRelOutboundStorageByStorageId(Long storageId);

    /**
     * 查询出入关系库列表
     *
     * @param  storageIds
     * @return 出入关系库集合
     */
    List<RelOutboundStorage> selectRelOutboundStorageListByStorageIds(Long[] storageIds);

    /**
     * 查询出入关系库列表
     * 
     * @param relOutboundStorage 出入关系库
     * @return 出入关系库集合
     */
     List<RelOutboundStorage> selectRelOutboundStorageList(RelOutboundStorage relOutboundStorage);

    /**
     * 新增出入关系库
     * 
     * @param relOutboundStorage 出入关系库
     * @return 结果
     */
     RelOutboundStorage insertRelOutboundStorage(RelOutboundStorage relOutboundStorage);

    /**
     * 修改出入关系库
     * 
     * @param relOutboundStorage 出入关系库
     * @return 结果
     */
     RelOutboundStorage updateRelOutboundStorage(RelOutboundStorage relOutboundStorage);

    /**
     * 批量删除出入关系库
     * 
     * @param storageIds 需要删除的出入关系库主键集合
     * @return 结果
     */
     int deleteRelOutboundStorageByStorageIds(Long[] storageIds);
     int deleteRelOutboundStorageByOutboundIds(Long[] storageIds);

    /**
     * 删除出入关系库信息
     * 
     * @param storageId 出入关系库主键
     * @return 结果
     */
     int deleteRelOutboundStorageByStorageId(Long storageId);
     int deleteRelOutboundStorageByOutboundId(Long storageId);
}
