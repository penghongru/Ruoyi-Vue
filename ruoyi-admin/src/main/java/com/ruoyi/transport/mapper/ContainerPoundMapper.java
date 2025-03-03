package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ContainerPound;
import org.apache.ibatis.annotations.Param;

/**
 * 集装箱称重Mapper接口
 * 
 * @author hongru
 * @date 2025-03-03
 */
public interface ContainerPoundMapper {
    /**
     * 查询集装箱称重
     * 
     * @param id 集装箱称重主键
     * @return 集装箱称重
     */
    ContainerPound selectContainerPoundById(Long id);

    /**
     * 查询集装箱称重列表
     * 
     * @param containerPound 集装箱称重
     * @return 集装箱称重集合
     */
    List<ContainerPound> selectContainerPoundList(ContainerPound containerPound);

    /**
     * 新增集装箱称重
     * 
     * @param containerPound 集装箱称重
     * @return 结果
     */
    int insertContainerPound(ContainerPound containerPound);

    /**
     * 修改集装箱称重
     * 
     * @param containerPound 集装箱称重
     * @return 结果
     */
    int updateContainerPound(ContainerPound containerPound);

    /**
     * 删除集装箱称重
     * 
     * @param id 集装箱称重主键
     * @return 结果
     */
    int deleteContainerPoundById(Long id);

    /**
     * 批量删除集装箱称重
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerPoundByIds(Long[] ids);

    int deleteContainerPoundByContainerId(@Param("containerId") Long containerId);
}
