package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.Suggestion;

/**
 * 投诉Mapper接口
 * 
 * @author hongru
 * @date 2024-06-21
 */
public interface SuggestionMapper {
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
     * 修改投诉
     * 
     * @param suggestion 投诉
     * @return 结果
     */
    int updateSuggestion(Suggestion suggestion);

    /**
     * 删除投诉
     * 
     * @param suggestionId 投诉主键
     * @return 结果
     */
    int deleteSuggestionBySuggestionId(Long suggestionId);

    /**
     * 批量删除投诉
     * 
     * @param suggestionIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSuggestionBySuggestionIds(Long[] suggestionIds);
}
