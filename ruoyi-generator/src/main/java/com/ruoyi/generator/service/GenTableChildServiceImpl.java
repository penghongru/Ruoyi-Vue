package com.ruoyi.generator.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.generator.mapper.GenTableChildMapper;
import com.ruoyi.generator.domain.GenTableChild;

import javax.annotation.Resource;
import java.util.Optional;
import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 代码生成业务子Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-22
 */
@Service
public class GenTableChildServiceImpl extends BaseService<GenTableChild> implements IGenTableChildService {
    @Resource
    private GenTableChildMapper genTableChildMapper;

    /**
     * 查询代码生成业务子
     *
     * @param id 代码生成业务子主键
     * @return 代码生成业务子
     */
    @Override
    public GenTableChild selectGenTableChildById(Long id) {
        return genTableChildMapper.selectGenTableChildById(id);
    }

    /**
     * 查询代码生成业务子列表
     *
     * @param genTableChild 代码生成业务子
     * @return 代码生成业务子
     */
    @Override
    public List<GenTableChild> selectGenTableChildList(GenTableChild genTableChild) {
        return genTableChildMapper.selectGenTableChildList(genTableChild);
    }

    /**
     * 新增代码生成业务子
     *
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    @Transactional
    @Override
    public int insertGenTableChild(GenTableChild genTableChild) {
            genTableChild.setTenantId(getTenantId());
            return genTableChildMapper.insertGenTableChild(genTableChild);
    }

    @Transactional
    @Override
    public int insertGenTableChildBatch(List<GenTableChild> genTableChildList) {
        return StreamUtil.of(genTableChildList)
                .mapToInt(this::insertGenTableChild)
                .sum();
    }

    /**
     * 修改代码生成业务子
     *
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    @Transactional
    @Override
    public int updateGenTableChild(GenTableChild genTableChild) {
        genTableChild.setVersion(genTableChild.getVersion() + 1);
        return checkVersion(genTableChildMapper.updateGenTableChild(genTableChild));
    }

    /**
     * 修改代码生成业务子 不包含子表数据
     *
     * @param genTableChild 代码生成业务子
     * @return 结果
     */
    @Transactional
    @Override
    public int updateGenTableChildOrigin(GenTableChild genTableChild) {
        genTableChild.setVersion(genTableChild.getVersion() + 1);
        return checkVersion(genTableChildMapper.updateGenTableChild(genTableChild));
    }

    @Transactional
    @Override
    public int updateGenTableChildBatch(List<GenTableChild> genTableChildList) {
        return StreamUtil.of(genTableChildList)
                .mapToInt(this::updateGenTableChild)
                .sum();
    }

    /**
     * 批量删除代码生成业务子 - (逻辑删除)
     *
     * @param ids 需要删除的代码生成业务子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGenTableChildByIds(Long[] ids) {
        return genTableChildMapper.deleteGenTableChildByIds(ids);
    }

    /**
     * 批量删除代码生成业务子 - (物理删除)
     *
     * @param ids 需要删除的代码生成业务子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGenTableChildByIdsReal(Long[] ids) {
        return genTableChildMapper.deleteGenTableChildByIdsReal(ids);
    }

    /**
     * 删除代码生成业务子信息 - (逻辑删除)
     *
     * @param id 代码生成业务子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGenTableChildById(Long id) {
        return genTableChildMapper.deleteGenTableChildById(id);
    }

    /**
     * 删除代码生成业务子信息 - (物理删除)
     *
     * @param id 代码生成业务子主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGenTableChildByIdReal(Long id) {
        return genTableChildMapper.deleteGenTableChildByIdReal(id);
    }
}
