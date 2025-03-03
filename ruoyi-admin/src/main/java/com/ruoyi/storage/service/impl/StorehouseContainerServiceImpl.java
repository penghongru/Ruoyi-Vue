package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorehouseContainerMapper;
import com.ruoyi.storage.domain.StorehouseContainer;
import com.ruoyi.storage.service.IStorehouseContainerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 在库集装箱Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorehouseContainerServiceImpl implements IStorehouseContainerService {
    @Resource
    private StorehouseContainerMapper storehouseContainerMapper;

    /**
     * 查询在库集装箱
     *
     * @param id 在库集装箱主键
     * @return 在库集装箱
     */
    @Override
    public StorehouseContainer selectStorehouseContainerById(Long id) {
        return storehouseContainerMapper.selectStorehouseContainerById(id);
    }

    /**
     * 查询在库集装箱列表
     *
     * @param storehouseContainer 在库集装箱
     * @return 在库集装箱
     */
    @Override
    public List<StorehouseContainer> selectStorehouseContainerList(StorehouseContainer storehouseContainer) {
        return storehouseContainerMapper.selectStorehouseContainerList(storehouseContainer);
    }

    /**
     * 新增在库集装箱
     *
     * @param storehouseContainer 在库集装箱
     * @return 结果
     */
    @Override
    public int insertStorehouseContainer(StorehouseContainer storehouseContainer) {
        return storehouseContainerMapper.insertStorehouseContainer(storehouseContainer);
    }

    @Transactional
    @Override
    public int insertStorehouseContainerBatch(List<StorehouseContainer> storehouseContainerList) {
        return StreamUtil.of(storehouseContainerList)
                .mapToInt(this::insertStorehouseContainer)
                .sum();
    }

    /**
     * 修改在库集装箱
     *
     * @param storehouseContainer 在库集装箱
     * @return 结果
     */
    @Override
    public int updateStorehouseContainer(StorehouseContainer storehouseContainer) {
        return storehouseContainerMapper.updateStorehouseContainer(storehouseContainer);
    }

    @Transactional
    @Override
    public int updateStorehouseContainerBatch(List<StorehouseContainer> storehouseContainerList) {
        return StreamUtil.of(storehouseContainerList)
                .mapToInt(this::updateStorehouseContainer)
                .sum();
    }

    /**
     * 批量删除在库集装箱
     *
     * @param ids 需要删除的在库集装箱主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseContainerByIds(Long[] ids) {
        return storehouseContainerMapper.deleteStorehouseContainerByIds(ids);
    }

    /**
     * 删除在库集装箱信息
     *
     * @param id 在库集装箱主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseContainerById(Long id) {
        return storehouseContainerMapper.deleteStorehouseContainerById(id);
    }
}
