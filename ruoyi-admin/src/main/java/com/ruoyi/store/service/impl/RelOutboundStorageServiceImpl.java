package com.ruoyi.store.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.store.mapper.RelOutboundStorageMapper;
import com.ruoyi.store.domain.RelOutboundStorage;
import com.ruoyi.store.service.IRelOutboundStorageService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 出入关系库Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class RelOutboundStorageServiceImpl implements IRelOutboundStorageService {
    @Resource
    private RelOutboundStorageMapper relOutboundStorageMapper;

    /**
     * 查询出入关系库
     * 
     * @param storageId 出入关系库主键
     * @return 出入关系库
     */
    @Override
    public RelOutboundStorage selectRelOutboundStorageByStorageId(Long storageId) {
        return relOutboundStorageMapper.selectRelOutboundStorageByStorageId(storageId);
    }

    /**
     * 查询出入关系库列表
     * 
     * @param relOutboundStorage 出入关系库
     * @return 出入关系库
     */
    @Override
    public List<RelOutboundStorage> selectRelOutboundStorageList(RelOutboundStorage relOutboundStorage) {
        return relOutboundStorageMapper.selectRelOutboundStorageList(relOutboundStorage);
    }


    /**
     * 查询出入关系库列表
     *
     * @param  storageIds
     * @return 出入关系库集合
     */
    @Override
    public List<RelOutboundStorage> selectRelOutboundStorageListByStorageIds(Long[] storageIds){
        return relOutboundStorageMapper.selectRelOutboundStorageListByStorageIds(storageIds);
    }

    /**
     * 新增出入关系库
     * 
     * @param relOutboundStorage 出入关系库
     * @return 结果
     */
    @Override
    public RelOutboundStorage insertRelOutboundStorage(RelOutboundStorage relOutboundStorage) {
        relOutboundStorageMapper.insertRelOutboundStorage(relOutboundStorage);
        return relOutboundStorage;
    }

    /**
     * 修改出入关系库
     * 
     * @param relOutboundStorage 出入关系库
     * @return 结果
     */
    @Override
    public RelOutboundStorage updateRelOutboundStorage(RelOutboundStorage relOutboundStorage) {
        relOutboundStorageMapper.updateRelOutboundStorage(relOutboundStorage);
        return relOutboundStorage;
    }

    /**
     * 批量删除出入关系库
     * 
     * @param storageIds 需要删除的出入关系库主键
     * @return 结果
     */
    @Override
    public int deleteRelOutboundStorageByStorageIds(Long[] storageIds) {
        return relOutboundStorageMapper.deleteRelOutboundStorageByStorageIds(storageIds);
    }

    /**
     * 删除出入关系库信息
     * 
     * @param storageId 出入关系库主键
     * @return 结果
     */
    @Override
    public int deleteRelOutboundStorageByStorageId(Long storageId) {
        return relOutboundStorageMapper.deleteRelOutboundStorageByStorageId(storageId);
    }
}
