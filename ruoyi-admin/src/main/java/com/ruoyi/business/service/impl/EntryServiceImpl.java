package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Entry;
import com.ruoyi.business.mapper.EntryMapper;
import com.ruoyi.business.service.IEntryService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.RequestThreadLocalUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 入境信息Service业务层处理
 * 
 * @author hongru
 * @date 2024-01-05
 */
@Service
public class EntryServiceImpl implements IEntryService {
    @Resource
    private EntryMapper entryMapper;

    /**
     * 查询入境信息
     * 
     * @param entryId 入境信息主键
     * @return 入境信息
     */
    @Override
    public Entry selectEntryByEntryId(Long entryId) {
        return entryMapper.selectEntryByEntryId(entryId);
    }

    /**
     * 查询入境信息列表
     * 
     * @param entry 入境信息
     * @return 入境信息
     */
    @Override
    public List<Entry> selectEntryList(Entry entry) {
        return entryMapper.selectEntryList(entry);
    }


    /**
     * 查询入境信息列表
     *
     * @param  entryIds
     * @return 入境信息集合
     */
    @Override
    public List<Entry> selectEntryListByEntryIds(Long[] entryIds){
        return entryMapper.selectEntryListByEntryIds(entryIds);
    }

    /**
     * 新增入境信息
     * 
     * @param entry 入境信息
     * @return 结果
     */
    @Override
    public Entry insertEntry(Entry entry) {
        entry.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        entry.setCreateTime(DateUtils.getNowDate());
        entry.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        entry.setUpdateTime(DateUtils.getNowDate());
        entryMapper.insertEntry(entry);
        return entry;
    }

    /**
     * 修改入境信息
     * 
     * @param entry 入境信息
     * @return 结果
     */
    @Override
    public Entry updateEntry(Entry entry) {
        entry.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        entry.setUpdateTime(DateUtils.getNowDate());
        entryMapper.updateEntry(entry);
        return entry;
    }

    /**
     * 批量删除入境信息
     * 
     * @param entryIds 需要删除的入境信息主键
     * @return 结果
     */
    @Override
    public int deleteEntryByEntryIds(Long[] entryIds) {
        return entryMapper.deleteEntryByEntryIds(entryIds);
    }

    /**
     * 删除入境信息信息
     * 
     * @param entryId 入境信息主键
     * @return 结果
     */
    @Override
    public int deleteEntryByEntryId(Long entryId) {
        return entryMapper.deleteEntryByEntryId(entryId);
    }
}
