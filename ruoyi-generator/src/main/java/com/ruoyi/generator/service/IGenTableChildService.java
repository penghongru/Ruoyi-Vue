package com.ruoyi.generator.service;

import java.util.List;

import com.ruoyi.generator.domain.GenTableChild;

/**
 * 代码生成业务子Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-22
 */
public interface IGenTableChildService {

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
     * 批量新增代码生成业务子
     *
     * @param genTableChildList 代码生成业务子集合
     * @return 结果
     */
    int insertGenTableChildBatch(List<GenTableChild> genTableChildList);

    /**
     * 修改代码生成业务子
     *
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    int updateGenTableChild(GenTableChild genTableChild);

    /**
     * 修改代码生成业务子 不包含子表数据
     *
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    int updateGenTableChildOrigin(GenTableChild genTableChild);

    /**
     * 批量修改代码生成业务子
     *
     * @param genTableChildList 代码生成业务子集合
     * @return 结果
     */
    int updateGenTableChildBatch(List<GenTableChild> genTableChildList);

    /**
     * 批量删除代码生成业务子 - (逻辑删除)
     *
     * @param ids 需要删除的代码生成业务子主键集合
     * @return 结果
     */
    int deleteGenTableChildByIds(Long[] ids);

    /**
     * 批量删除代码生成业务子 - (物理删除)
     *
     * @param ids 需要删除的代码生成业务子主键集合
     * @return 结果
     */
    int deleteGenTableChildByIdsReal(Long[] ids);

    /**
     * 删除代码生成业务子信息 - (逻辑删除)
     *
     * @param id 代码生成业务子主键
     * @return 结果
     */
    int deleteGenTableChildById(Long id);

    /**
     * 删除代码生成业务子信息 - (物理删除)
     *
     * @param id 代码生成业务子主键
     * @return 结果
     */
    int deleteGenTableChildByIdReal(Long id);
}
