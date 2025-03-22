package com.ruoyi.generator.mapper;

import java.util.List;
import com.ruoyi.generator.domain.GenTableChild;
import org.apache.ibatis.annotations.Param;

/**
 * 代码生成业务子Mapper接口
 * 
 * @author hongru.super@gmail.com
 * @date 2025-03-22
 */
public interface GenTableChildMapper {
    /**
     * 查询代码生成业务子
     * 
     * @param id 代码生成业务子主键
     * @return 代码生成业务子
     */
    GenTableChild selectGenTableChildById(Long id);

    /**
     * 查询代码生成业务子列表
     * 
     * @param genTableChild 代码生成业务子
     * @return 代码生成业务子集合
     */
    List<GenTableChild> selectGenTableChildList(GenTableChild genTableChild);

    /**
     * 新增代码生成业务子
     * 
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    int insertGenTableChild(GenTableChild genTableChild);

    /**
     * 修改代码生成业务子
     * 
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    int updateGenTableChild(GenTableChild genTableChild);

    /**
     * 删除代码生成业务子 - (逻辑删除)
     * 
     * @param id 代码生成业务子主键
     * @return 结果
     */
    int deleteGenTableChildById(Long id);

    /**
     * 删除代码生成业务子 - (物理删除)
     *
     * @param id 代码生成业务子主键
     * @return 结果
     */
    int deleteGenTableChildByIdReal(Long id);

    /**
     * 批量删除代码生成业务子 - (逻辑删除)
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGenTableChildByIds(Long[] ids);

    /**
     * 批量删除代码生成业务子 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGenTableChildByIdsReal(Long[] ids);

    List<GenTableChild> selectGenTableChildByParentId(@Param("tableId") Long tableId);

    int deleteGenTableChildByTableIdReal(@Param("tableId") Long tableId);
}
