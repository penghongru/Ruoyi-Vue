package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Pound;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 磅单Mapper接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface PoundMapper {
    /**
     * 查询磅单
     *
     * @param poundId 磅单主键
     * @return 磅单
     */
    Pound selectPoundByPoundId(Long poundId);

    /**
     * 查询磅单列表
     *
     * @param pound 磅单
     * @return 磅单集合
     */
    List<Pound> selectPoundList(Pound pound);

    /**
     * 新增磅单
     *
     * @param pound 磅单
     * @return 结果
     */
    int insertPound(Pound pound);

    /**
     * 修改磅单
     *
     * @param pound 磅单
     * @return 结果
     */
    int updatePound(Pound pound);

    /**
     * 删除磅单
     *
     * @param poundId 磅单主键
     * @return 结果
     */
    int deletePoundByPoundId(Long poundId);

    /**
     * 批量删除磅单
     *
     * @param poundIds 需要删除的数据主键集合
     * @return 结果
     */
    int deletePoundByPoundIds(Long[] poundIds);

    List<Pound> selectPoundByContainerId(@Param("containerId") Long containerId);

    int deletePoundByContainerIds(@Param("containerIds") Long[] containerIds);
}
