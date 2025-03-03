package com.ruoyi.transport.service.impl;

import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.WrapperFunction;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerPound;
import com.ruoyi.transport.domain.ContainerProduct;
import com.ruoyi.transport.domain.ContainerQuality;
import com.ruoyi.transport.domain.wrapper.ContainerWrapper;
import com.ruoyi.transport.mapper.ContainerMapper;
import com.ruoyi.transport.service.IContainerPoundService;
import com.ruoyi.transport.service.IContainerQualityService;
import com.ruoyi.transport.service.IContainerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
    @Resource
    private IContainerPoundService containerPoundService;
    @Resource
    private IContainerQualityService containerQualityService;

    @Override
    public ContainerWrapper wrapper(Container container) {
        ContainerWrapper wrapper = new ContainerWrapper(container);
        Stream.of(() -> {
                    ContainerPound query = new ContainerPound();
                    query.setContainerId(container.getId());
                    wrapper.setPounds(containerPoundService.selectContainerPoundList(query));
                }, (Runnable) () -> {
                    ContainerQuality query = new ContainerQuality();
                    query.setContainerId(container.getId());
                    wrapper.setQualities(containerQualityService.selectContainerQualityList(query));
                })
                .parallel()
                .peek(Runnable::run)
                .collect(Collectors.toList());
        return wrapper;
    }


    @Transactional
    public int addRel(ContainerWrapper wrapper, WrapperFunction<ContainerWrapper> function) {
        int result = function.apply(wrapper);
        containerPoundService.insertContainerPoundBatch(wrapper.getPounds());
        containerQualityService.insertContainerQualityBatch(wrapper.getQualities());
        return result;
    }

    @Transactional
    public void deleteRel(Long containerId) {
        containerQualityService.deleteContainerQualityByIContainerId(containerId);
        containerPoundService.deleteContainerPoundByContainerId(containerId);
    }


    /**
     * 查询集装箱
     *
     * @param id 集装箱主键
     * @return 集装箱
     */
    @Override
    public ContainerWrapper selectContainerById(Long id) {
        return wrapper(containerMapper.selectContainerById(id));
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
    public int insertContainer(ContainerWrapper container) {
        return addRel(container, (wrapper) -> {
            int rows = containerMapper.insertContainer(container);
            insertContainerProduct(container);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertContainerBatch(List<ContainerWrapper> containerList) {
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
    public int updateContainer(ContainerWrapper container) {
        return addRel(container, (wrapper) -> {
            containerMapper.deleteContainerProductByContainerId(container.getId());
            insertContainerProduct(container);
            return containerMapper.updateContainer(container);
        });
    }

    @Transactional
    @Override
    public int updateContainerBatch(List<ContainerWrapper> containerList) {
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
        Stream.of(ids).forEach(this::deleteRel);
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
        deleteRel(id);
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
