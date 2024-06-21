package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Suggestion;

/**
 * 投诉Service接口
 * 
 * @author hongru
 * @date 2024-06-21
 */
public interface ISuggestionService {
    /**
     * 查询投诉
     * 
     * @param suggestionId 投诉主键
     * @return 投诉
     */
    Suggestion selectSuggestionBySuggestionId(Long suggestionId);

    /**
     * 查询投诉列表
     * 
     * @param suggestion 投诉
     * @return 投诉集合
     */
    List<Suggestion> selectSuggestionList(Suggestion suggestion);

    /**
     * 新增投诉
     * 
     * @param suggestion 投诉
     * @return 结果
     */
    int insertSuggestion(Suggestion suggestion);

    /**
     * 批量新增投诉
     *
     * @param suggestionList 投诉集合
     * @return 结果
     */
    int insertSuggestionBatch(List<Suggestion> suggestionList);

    /**
     * 修改投诉
     * 
     * @param suggestion 投诉
     * @return 结果
     */
    int updateSuggestion(Suggestion suggestion);

    /**
     * 批量修改投诉
     * 
     * @param suggestionList 投诉集合
     * @return 结果
     */
    int updateSuggestionBatch(List<Suggestion> suggestionList);

    /**
     * 批量删除投诉
     * 
     * @param suggestionIds 需要删除的投诉主键集合
     * @return 结果
     */
    int deleteSuggestionBySuggestionIds(Long[] suggestionIds);

    /**
     * 删除投诉信息
     * 
     * @param suggestionId 投诉主键
     * @return 结果
     */
    int deleteSuggestionBySuggestionId(Long suggestionId);
}
