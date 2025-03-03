package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.ContainerQuality;
import org.apache.ibatis.annotations.Param;

/**
 * 集装箱质检Mapper接口
 * 
 * @author hongru
 * @date 2025-03-03
 */
public interface ContainerQualityMapper {
    /**
     * 查询集装箱质检
     * 
     * @param id 集装箱质检主键
     * @return 集装箱质检
     */
    ContainerQuality selectContainerQualityById(Long id);

    /**
     * 查询集装箱质检列表
     * 
     * @param containerQuality 集装箱质检
     * @return 集装箱质检集合
     */
    List<ContainerQuality> selectContainerQualityList(ContainerQuality containerQuality);

    /**
     * 新增集装箱质检
     * 
     * @param containerQuality 集装箱质检
     * @return 结果
     */
    int insertContainerQuality(ContainerQuality containerQuality);

    /**
     * 修改集装箱质检
     * 
     * @param containerQuality 集装箱质检
     * @return 结果
     */
    int updateContainerQuality(ContainerQuality containerQuality);

    /**
     * 删除集装箱质检
     * 
     * @param id 集装箱质检主键
     * @return 结果
     */
    int deleteContainerQualityById(Long id);

    /**
     * 批量删除集装箱质检
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteContainerQualityByIds(Long[] ids);

    int deleteContainerQualityByIContainerId(@Param("containerId") Long containerId);
}
