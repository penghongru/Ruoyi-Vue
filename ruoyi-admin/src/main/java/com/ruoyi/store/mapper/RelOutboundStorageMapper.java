package com.ruoyi.store.mapper;

import java.util.List;
import com.ruoyi.store.domain.RelOutboundStorage;

/**
 * 出入关系库Mapper接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface RelOutboundStorageMapper {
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
     * @param relOutboundStorage 出入关系库
     * @return 出入关系库集合
     */
     List<RelOutboundStorage> selectRelOutboundStorageList(RelOutboundStorage relOutboundStorage);

    /**
     * 查询出入关系库列表
     *
     * @param  storageIds
     * @return 出入关系库集合
     */
     List<RelOutboundStorage> selectRelOutboundStorageListByStorageIds(Long[] storageIds);

    /**
     * 新增出入关系库
     * 
     * @param relOutboundStorage 出入关系库
     * @return 结果
     */
     int insertRelOutboundStorage(RelOutboundStorage relOutboundStorage);

    /**
     * 修改出入关系库
     * 
     * @param relOutboundStorage 出入关系库
     * @return 结果
     */
     int updateRelOutboundStorage(RelOutboundStorage relOutboundStorage);

    /**
     * 删除出入关系库
     * 
     * @param storageId 出入关系库主键
     * @return 结果
     */
     int deleteRelOutboundStorageByStorageId(Long storageId);

    /**
     * 批量删除出入关系库
     * 
     * @param storageIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteRelOutboundStorageByStorageIds(Long[] storageIds);

    int deleteRelOutboundStorageByOutboundIds(Long[] storageIds);

    int deleteRelOutboundStorageByOutboundId(Long storageId);
}
