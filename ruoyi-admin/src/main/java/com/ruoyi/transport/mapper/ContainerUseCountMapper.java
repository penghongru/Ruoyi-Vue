package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ContainerUseCount;

/**
 * 集装箱使用次数Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ContainerUseCountMapper {
    /**
     * 查询集装箱使用次数
     * 
     * @param containerCode 集装箱使用次数主键
     * @return 集装箱使用次数
     */
    ContainerUseCount selectContainerUseCountByContainerCode(String containerCode);

    /**
     * 查询集装箱使用次数列表
     * 
     * @param containerUseCount 集装箱使用次数
     * @return 集装箱使用次数集合
     */
    List<ContainerUseCount> selectContainerUseCountList(ContainerUseCount containerUseCount);

    /**
     * 新增集装箱使用次数
     * 
     * @param containerUseCount 集装箱使用次数
     * @return 结果
     */
    int insertContainerUseCount(ContainerUseCount containerUseCount);

    /**
     * 修改集装箱使用次数
     * 
     * @param containerUseCount 集装箱使用次数
     * @return 结果
     */
    int updateContainerUseCount(ContainerUseCount containerUseCount);

    /**
     * 删除集装箱使用次数
     * 
     * @param containerCode 集装箱使用次数主键
     * @return 结果
     */
    int deleteContainerUseCountByContainerCode(String containerCode);

    /**
     * 批量删除集装箱使用次数
     * 
     * @param containerCodes 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerUseCountByContainerCodes(String[] containerCodes);
}
