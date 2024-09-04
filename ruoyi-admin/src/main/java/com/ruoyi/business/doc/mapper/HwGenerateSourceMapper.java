package com.ruoyi.business.doc.mapper;

import java.util.List;
import com.ruoyi.business.doc.domain.HwGenerateSource;

/**
 * 产生源Mapper接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface HwGenerateSourceMapper {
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
     * 修改产生源
     * 
     * @param hwGenerateSource 产生源
     * @return 结果
     */
    int updateHwGenerateSource(HwGenerateSource hwGenerateSource);

    /**
     * 删除产生源
     * 
     * @param id 产生源主键
     * @return 结果
     */
    int deleteHwGenerateSourceById(Long id);

    /**
     * 批量删除产生源
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwGenerateSourceByIds(Long[] ids);
}
