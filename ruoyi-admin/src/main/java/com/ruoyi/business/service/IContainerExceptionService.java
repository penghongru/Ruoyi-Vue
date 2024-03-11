package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.ContainerException;

/**
 * 集装箱异常Service接口
 * 
 * @author hongru
 * @date 2024-03-12
 */
public interface IContainerExceptionService {
    /**
     * 查询集装箱异常
     * 
     * @param containerExceptionId 集装箱异常主键
     * @return 集装箱异常
     */
    ContainerException selectContainerExceptionByContainerExceptionId(Long containerExceptionId);

    /**
     * 查询集装箱异常列表
     * 
     * @param containerException 集装箱异常
     * @return 集装箱异常集合
     */
    List<ContainerException> selectContainerExceptionList(ContainerException containerException);

    /**
     * 新增集装箱异常
     * 
     * @param containerException 集装箱异常
     * @return 结果
     */
    int insertContainerException(ContainerException containerException);

    /**
     * 批量新增集装箱异常
     *
     * @param containerExceptionList 集装箱异常集合
     * @return 结果
     */
    int insertContainerExceptionBatch(List<ContainerException> containerExceptionList);

    /**
     * 修改集装箱异常
     * 
     * @param containerException 集装箱异常
     * @return 结果
     */
    int updateContainerException(ContainerException containerException);

    /**
     * 批量修改集装箱异常
     * 
     * @param containerExceptionList 集装箱异常集合
     * @return 结果
     */
    int updateContainerExceptionBatch(List<ContainerException> containerExceptionList);

    /**
     * 批量删除集装箱异常
     * 
     * @param containerExceptionIds 需要删除的集装箱异常主键集合
     * @return 结果
     */
    int deleteContainerExceptionByContainerExceptionIds(Long[] containerExceptionIds);

    /**
     * 删除集装箱异常信息
     * 
     * @param containerExceptionId 集装箱异常主键
     * @return 结果
     */
    int deleteContainerExceptionByContainerExceptionId(Long containerExceptionId);
}
