package com.ruoyi.business.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.storage.mapper.StorehouseContractMapper;
import com.ruoyi.business.storage.domain.StorehouseContract;
import com.ruoyi.business.storage.service.IStorehouseContractService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 仓库协议Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class StorehouseContractServiceImpl implements IStorehouseContractService {
    @Resource
    private StorehouseContractMapper storehouseContractMapper;

    /**
     * 查询仓库协议
     *
     * @param id 仓库协议主键
     * @return 仓库协议
     */
    @Override
    public StorehouseContract selectStorehouseContractById(Long id) {
        return storehouseContractMapper.selectStorehouseContractById(id);
    }

    /**
     * 查询仓库协议列表
     *
     * @param storehouseContract 仓库协议
     * @return 仓库协议
     */
    @Override
    public List<StorehouseContract> selectStorehouseContractList(StorehouseContract storehouseContract) {
        return storehouseContractMapper.selectStorehouseContractList(storehouseContract);
    }

    /**
     * 新增仓库协议
     *
     * @param storehouseContract 仓库协议
     * @return 结果
     */
    @Override
    public int insertStorehouseContract(StorehouseContract storehouseContract) {
        return storehouseContractMapper.insertStorehouseContract(storehouseContract);
    }

    @Transactional
    @Override
    public int insertStorehouseContractBatch(List<StorehouseContract> storehouseContractList) {
        return StreamUtil.of(storehouseContractList)
                .mapToInt(this::insertStorehouseContract)
                .sum();
    }

    /**
     * 修改仓库协议
     *
     * @param storehouseContract 仓库协议
     * @return 结果
     */
    @Override
    public int updateStorehouseContract(StorehouseContract storehouseContract) {
        return storehouseContractMapper.updateStorehouseContract(storehouseContract);
    }

    @Transactional
    @Override
    public int updateStorehouseContractBatch(List<StorehouseContract> storehouseContractList) {
        return StreamUtil.of(storehouseContractList)
                .mapToInt(this::updateStorehouseContract)
                .sum();
    }

    /**
     * 批量删除仓库协议
     *
     * @param ids 需要删除的仓库协议主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseContractByIds(Long[] ids) {
        return storehouseContractMapper.deleteStorehouseContractByIds(ids);
    }

    /**
     * 删除仓库协议信息
     *
     * @param id 仓库协议主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseContractById(Long id) {
        return storehouseContractMapper.deleteStorehouseContractById(id);
    }
}
