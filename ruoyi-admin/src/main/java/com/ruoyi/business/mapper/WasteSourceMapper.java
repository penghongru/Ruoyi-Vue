package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.WasteSource;

/**
 * 产废源Mapper接口
 * 
 * @author hongru
 * @date 2024-10-01
 */
public interface WasteSourceMapper {
    /**
     * 查询产废源
     * 
     * @param id 产废源主键
     * @return 产废源
     */
    WasteSource selectWasteSourceById(Long id);

    /**
     * 查询产废源列表
     * 
     * @param wasteSource 产废源
     * @return 产废源集合
     */
    List<WasteSource> selectWasteSourceList(WasteSource wasteSource);

    /**
     * 新增产废源
     * 
     * @param wasteSource 产废源
     * @return 结果
     */
    int insertWasteSource(WasteSource wasteSource);

    /**
     * 修改产废源
     * 
     * @param wasteSource 产废源
     * @return 结果
     */
    int updateWasteSource(WasteSource wasteSource);

    /**
     * 删除产废源
     * 
     * @param id 产废源主键
     * @return 结果
     */
    int deleteWasteSourceById(Long id);

    /**
     * 批量删除产废源
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteWasteSourceByIds(Long[] ids);
}
