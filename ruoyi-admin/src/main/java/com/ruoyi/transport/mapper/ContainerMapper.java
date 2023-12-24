package com.ruoyi.transport.mapper;

import com.ruoyi.transport.domain.Container;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 集装箱Mapper接口
 * 
 * @author hongru
 * @date 2023-12-21
 */
public interface ContainerMapper {
    /**
     * 查询集装箱
     * 
     * @param id 集装箱主键
     * @return 集装箱
     */
     Container selectContainerById(Long id);

    /**
     * 查询集装箱列表
     * 
     * @param container 集装箱
     * @return 集装箱集合
     */
     List<Container> selectContainerList(Container container);

    /**
     * 查询集装箱列表
     *
     * @param  ids
     * @return 集装箱集合
     */
     List<Container> selectContainerListByIds(Long[] ids);

    /**
     * 新增集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
     int insertContainer(Container container);

    /**
     * 修改集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
     int updateContainer(Container container);

    /**
     * 删除集装箱
     * 
     * @param id 集装箱主键
     * @return 结果
     */
     int deleteContainerById(Long id);

    /**
     * 批量删除集装箱
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteContainerByIds(Long[] ids);

    int countTotal(Date date);

    Long selectContainerByNum(@Param("num") String num);
}
