package com.ruoyi.business.doc.service;

import java.util.List;
import com.ruoyi.business.doc.domain.HwGenerateSource;

/**
 * 产生源Service接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface IHwGenerateSourceService {
    /**
     * 查询产生源
     * 
     * @param id 产生源主键
     * @return 产生源
     */
    HwGenerateSource selectHwGenerateSourceById(Long id);

    /**
     * 查询产生源列表
     * 
     * @param hwGenerateSource 产生源
     * @return 产生源集合
     */
    List<HwGenerateSource> selectHwGenerateSourceList(HwGenerateSource hwGenerateSource);

    /**
     * 新增产生源
     * 
     * @param hwGenerateSource 产生源
     * @return 结果
     */
    int insertHwGenerateSource(HwGenerateSource hwGenerateSource);

    /**
     * 批量新增产生源
     *
     * @param hwGenerateSourceList 产生源集合
     * @return 结果
     */
    int insertHwGenerateSourceBatch(List<HwGenerateSource> hwGenerateSourceList);

    /**
     * 修改产生源
     * 
     * @param hwGenerateSource 产生源
     * @return 结果
     */
    int updateHwGenerateSource(HwGenerateSource hwGenerateSource);

    /**
     * 批量修改产生源
     * 
     * @param hwGenerateSourceList 产生源集合
     * @return 结果
     */
    int updateHwGenerateSourceBatch(List<HwGenerateSource> hwGenerateSourceList);

    /**
     * 批量删除产生源
     * 
     * @param ids 需要删除的产生源主键集合
     * @return 结果
     */
    int deleteHwGenerateSourceByIds(Long[] ids);

    /**
     * 删除产生源信息
     * 
     * @param id 产生源主键
     * @return 结果
     */
    int deleteHwGenerateSourceById(Long id);
}
