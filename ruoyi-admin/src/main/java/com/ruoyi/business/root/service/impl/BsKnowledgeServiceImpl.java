package com.ruoyi.business.root.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.root.mapper.BsKnowledgeMapper;
import com.ruoyi.business.root.domain.BsKnowledge;
import com.ruoyi.business.root.service.IBsKnowledgeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 知识库Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsKnowledgeServiceImpl implements IBsKnowledgeService {
    @Resource
    private BsKnowledgeMapper bsKnowledgeMapper;

    /**
     * 查询知识库
     *
     * @param id 知识库主键
     * @return 知识库
     */
    @Override
    public BsKnowledge selectBsKnowledgeById(Long id) {
        return bsKnowledgeMapper.selectBsKnowledgeById(id);
    }

    /**
     * 查询知识库列表
     *
     * @param bsKnowledge 知识库
     * @return 知识库
     */
    @Override
    public List<BsKnowledge> selectBsKnowledgeList(BsKnowledge bsKnowledge) {
        return bsKnowledgeMapper.selectBsKnowledgeList(bsKnowledge);
    }

    /**
     * 新增知识库
     *
     * @param bsKnowledge 知识库
     * @return 结果
     */
    @Override
    public int insertBsKnowledge(BsKnowledge bsKnowledge) {
        return bsKnowledgeMapper.insertBsKnowledge(bsKnowledge);
    }

    @Transactional
    @Override
    public int insertBsKnowledgeBatch(List<BsKnowledge> bsKnowledgeList) {
        return StreamUtil.of(bsKnowledgeList)
                .mapToInt(this::insertBsKnowledge)
                .sum();
    }

    /**
     * 修改知识库
     *
     * @param bsKnowledge 知识库
     * @return 结果
     */
    @Override
    public int updateBsKnowledge(BsKnowledge bsKnowledge) {
        return bsKnowledgeMapper.updateBsKnowledge(bsKnowledge);
    }

    @Transactional
    @Override
    public int updateBsKnowledgeBatch(List<BsKnowledge> bsKnowledgeList) {
        return StreamUtil.of(bsKnowledgeList)
                .mapToInt(this::updateBsKnowledge)
                .sum();
    }

    /**
     * 批量删除知识库
     *
     * @param ids 需要删除的知识库主键
     * @return 结果
     */
    @Override
    public int deleteBsKnowledgeByIds(Long[] ids) {
        return bsKnowledgeMapper.deleteBsKnowledgeByIds(ids);
    }

    /**
     * 删除知识库信息
     *
     * @param id 知识库主键
     * @return 结果
     */
    @Override
    public int deleteBsKnowledgeById(Long id) {
        return bsKnowledgeMapper.deleteBsKnowledgeById(id);
    }
}
