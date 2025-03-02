package com.ruoyi.transport.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerProduct;
import com.ruoyi.transport.mapper.ContainerMapper;
import com.ruoyi.transport.service.IContainerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 集装箱Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class ContainerServiceImpl implements IContainerService {
    @Resource
    private ContainerMapper containerMapper;

    /**
     * 查询集装箱
     *
     * @param id 集装箱主键
     * @return 集装箱
     */
    @Override
    public Container selectContainerById(Long id) {
        return containerMapper.selectContainerById(id);
    }

    /**
     * 查询集装箱列表
     *
     * @param container 集装箱
     * @return 集装箱
     */
    @Override
    public List<Container> selectContainerList(Container container) {
        return containerMapper.selectContainerList(container);
    }

    /**
     * 新增集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int insertContainer(Container container) {
        int rows = containerMapper.insertContainer(container);
        insertContainerProduct(container);
        return rows;
    }

    @Transactional
    @Override
    public int insertContainerBatch(List<Container> containerList) {
        return StreamUtil.of(containerList)
                .mapToInt(this::insertContainer)
                .sum();
    }

    /**
     * 修改集装箱
     *
     * @param container 集装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int updateContainer(Container container) {
        containerMapper.deleteContainerProductByContainerId(container.getId());
        insertContainerProduct(container);
        return containerMapper.updateContainer(container);
    }

    @Transactional
    @Override
    public int updateContainerBatch(List<Container> containerList) {
        return StreamUtil.of(containerList)
                .mapToInt(this::updateContainer)
                .sum();
    }

    /**
     * 批量删除集装箱
     *
     * @param ids 需要删除的集装箱主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteContainerByIds(Long[] ids) {
        containerMapper.deleteContainerProductByContainerIds(ids);
        return containerMapper.deleteContainerByIds(ids);
    }

    /**
     * 删除集装箱信息
     *
     * @param id 集装箱主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteContainerById(Long id) {
        containerMapper.deleteContainerProductByContainerId(id);
        return containerMapper.deleteContainerById(id);
    }

    /**
     * 新增集装箱商品信息
     *
     * @param container 集装箱对象
     */
    public void insertContainerProduct(Container container) {
        List<ContainerProduct> containerProductList = container.getContainerProductList();
        Long id = container.getId();
        if (StringUtils.isNotNull(containerProductList)) {
            List<ContainerProduct> list = new ArrayList<ContainerProduct>();
            for (ContainerProduct containerProduct : containerProductList) {
                containerProduct.setContainerId(id);
                containerProduct.setCreateBy(container.getCreateBy());
                containerProduct.setCreateTime(container.getCreateTime());
                containerProduct.setUpdateBy(container.getUpdateBy());
                containerProduct.setUpdateTime(container.getUpdateTime());
                list.add(containerProduct);
            }
            if (!list.isEmpty()) {
                containerMapper.batchContainerProduct(list);
            }
        }
    }
}
