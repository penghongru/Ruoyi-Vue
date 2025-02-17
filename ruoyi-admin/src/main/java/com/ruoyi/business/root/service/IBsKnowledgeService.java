package com.ruoyi.business.root.service;

import java.util.List;
import com.ruoyi.business.root.domain.BsKnowledge;

/**
 * 知识库Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsKnowledgeService {
    /**
     * 查询知识库
     * 
     * @param id 知识库主键
     * @return 知识库
     */
    BsKnowledge selectBsKnowledgeById(Long id);

    /**
     * 查询知识库列表
     * 
     * @param bsKnowledge 知识库
     * @return 知识库集合
     */
    List<BsKnowledge> selectBsKnowledgeList(BsKnowledge bsKnowledge);

    /**
     * 新增知识库
     * 
     * @param bsKnowledge 知识库
     * @return 结果
     */
    int insertBsKnowledge(BsKnowledge bsKnowledge);

    /**
     * 批量新增知识库
     *
     * @param bsKnowledgeList 知识库集合
     * @return 结果
     */
    int insertBsKnowledgeBatch(List<BsKnowledge> bsKnowledgeList);

    /**
     * 修改知识库
     * 
     * @param bsKnowledge 知识库
     * @return 结果
     */
    int updateBsKnowledge(BsKnowledge bsKnowledge);

    /**
     * 批量修改知识库
     * 
     * @param bsKnowledgeList 知识库集合
     * @return 结果
     */
    int updateBsKnowledgeBatch(List<BsKnowledge> bsKnowledgeList);

    /**
     * 批量删除知识库
     * 
     * @param ids 需要删除的知识库主键集合
     * @return 结果
     */
    int deleteBsKnowledgeByIds(Long[] ids);

    /**
     * 删除知识库信息
     * 
     * @param id 知识库主键
     * @return 结果
     */
    int deleteBsKnowledgeById(Long id);
}
