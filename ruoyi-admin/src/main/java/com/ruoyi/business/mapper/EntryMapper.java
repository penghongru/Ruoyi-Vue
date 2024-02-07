package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.Entry;

import java.util.List;

/**
 * 入境信息Mapper接口
 * 
 * @author hongru
 * @date 2024-01-05
 */
public interface EntryMapper {
    /**
     * 查询入境信息
     * 
     * @param entryId 入境信息主键
     * @return 入境信息
     */
     Entry selectEntryByEntryId(Long entryId);

    /**
     * 查询入境信息列表
     * 
     * @param entry 入境信息
     * @return 入境信息集合
     */
     List<Entry> selectEntryList(Entry entry);

    /**
     * 查询入境信息列表
     *
     * @param  entryIds
     * @return 入境信息集合
     */
     List<Entry> selectEntryListByEntryIds(Long[] entryIds);

    /**
     * 新增入境信息
     * 
     * @param entry 入境信息
     * @return 结果
     */
     int insertEntry(Entry entry);

    /**
     * 修改入境信息
     * 
     * @param entry 入境信息
     * @return 结果
     */
     int updateEntry(Entry entry);

    /**
     * 删除入境信息
     * 
     * @param entryId 入境信息主键
     * @return 结果
     */
     int deleteEntryByEntryId(Long entryId);

    /**
     * 批量删除入境信息
     * 
     * @param entryIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteEntryByEntryIds(Long[] entryIds);

    Entry selectEntryByCustomerId(Long customerId);
}
