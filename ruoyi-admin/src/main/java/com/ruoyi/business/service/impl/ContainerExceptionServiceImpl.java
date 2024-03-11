package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.ContainerExceptionMapper;
import com.ruoyi.business.domain.ContainerException;
import com.ruoyi.business.service.IContainerExceptionService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 集装箱异常Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class ContainerExceptionServiceImpl implements IContainerExceptionService {
    @Resource
    private ContainerExceptionMapper containerExceptionMapper;

    /**
     * 查询集装箱异常
     * 
     * @param containerExceptionId 集装箱异常主键
     * @return 集装箱异常
     */
    @Override
    public ContainerException selectContainerExceptionByContainerExceptionId(Long containerExceptionId) {
        return containerExceptionMapper.selectContainerExceptionByContainerExceptionId(containerExceptionId);
    }

    /**
     * 查询集装箱异常列表
     * 
     * @param containerException 集装箱异常
     * @return 集装箱异常
     */
    @Override
    public List<ContainerException> selectContainerExceptionList(ContainerException containerException) {
        return containerExceptionMapper.selectContainerExceptionList(containerException);
    }

    /**
     * 新增集装箱异常
     * 
     * @param containerException 集装箱异常
     * @return 结果
     */
    @Override
    public int insertContainerException(ContainerException containerException) {
        return containerExceptionMapper.insertContainerException(containerException);
    }

    @Transactional
    @Override
    public int insertContainerExceptionBatch(List<ContainerException> containerExceptionList) {
        return StreamUtil.of(containerExceptionList)
                .mapToInt(this::insertContainerException)
                .sum();
    }

    /**
     * 修改集装箱异常
     * 
     * @param containerException 集装箱异常
     * @return 结果
     */
    @Override
    public int updateContainerException(ContainerException containerException) {
        return containerExceptionMapper.updateContainerException(containerException);
    }

    @Transactional
    @Override
    public int updateContainerExceptionBatch(List<ContainerException> containerExceptionList) {
        return StreamUtil.of(containerExceptionList)
                .mapToInt(this::updateContainerException)
                .sum();
    }

    /**
     * 批量删除集装箱异常
     * 
     * @param containerExceptionIds 需要删除的集装箱异常主键
     * @return 结果
     */
    @Override
    public int deleteContainerExceptionByContainerExceptionIds(Long[] containerExceptionIds) {
        return containerExceptionMapper.deleteContainerExceptionByContainerExceptionIds(containerExceptionIds);
    }

    /**
     * 删除集装箱异常信息
     * 
     * @param containerExceptionId 集装箱异常主键
     * @return 结果
     */
    @Override
    public int deleteContainerExceptionByContainerExceptionId(Long containerExceptionId) {
        return containerExceptionMapper.deleteContainerExceptionByContainerExceptionId(containerExceptionId);
    }
}
