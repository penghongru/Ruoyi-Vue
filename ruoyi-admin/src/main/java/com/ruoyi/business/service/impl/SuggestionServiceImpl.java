package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.SuggestionMapper;
import com.ruoyi.business.domain.Suggestion;
import com.ruoyi.business.service.ISuggestionService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 投诉Service业务层处理
 * 
 * @author hongru
 * @date 2024-06-21
 */
@Service
public class SuggestionServiceImpl implements ISuggestionService {
    @Resource
    private SuggestionMapper suggestionMapper;

    /**
     * 查询投诉
     * 
     * @param suggestionId 投诉主键
     * @return 投诉
     */
    @Override
    public Suggestion selectSuggestionBySuggestionId(Long suggestionId) {
        return suggestionMapper.selectSuggestionBySuggestionId(suggestionId);
    }

    /**
     * 查询投诉列表
     * 
     * @param suggestion 投诉
     * @return 投诉
     */
    @Override
    public List<Suggestion> selectSuggestionList(Suggestion suggestion) {
        return suggestionMapper.selectSuggestionList(suggestion);
    }

    /**
     * 新增投诉
     * 
     * @param suggestion 投诉
     * @return 结果
     */
    @Override
    public int insertSuggestion(Suggestion suggestion) {
        return suggestionMapper.insertSuggestion(suggestion);
    }

    @Transactional
    @Override
    public int insertSuggestionBatch(List<Suggestion> suggestionList) {
        return StreamUtil.of(suggestionList)
                .mapToInt(this::insertSuggestion)
                .sum();
    }

    /**
     * 修改投诉
     * 
     * @param suggestion 投诉
     * @return 结果
     */
    @Override
    public int updateSuggestion(Suggestion suggestion) {
        return suggestionMapper.updateSuggestion(suggestion);
    }

    @Transactional
    @Override
    public int updateSuggestionBatch(List<Suggestion> suggestionList) {
        return StreamUtil.of(suggestionList)
                .mapToInt(this::updateSuggestion)
                .sum();
    }

    /**
     * 批量删除投诉
     * 
     * @param suggestionIds 需要删除的投诉主键
     * @return 结果
     */
    @Override
    public int deleteSuggestionBySuggestionIds(Long[] suggestionIds) {
        return suggestionMapper.deleteSuggestionBySuggestionIds(suggestionIds);
    }

    /**
     * 删除投诉信息
     * 
     * @param suggestionId 投诉主键
     * @return 结果
     */
    @Override
    public int deleteSuggestionBySuggestionId(Long suggestionId) {
        return suggestionMapper.deleteSuggestionBySuggestionId(suggestionId);
    }
}
