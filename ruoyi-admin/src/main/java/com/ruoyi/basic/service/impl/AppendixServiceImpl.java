package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.AppendixMapper;
import com.ruoyi.basic.domain.Appendix;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 附件Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-06
 */
@Service
public class AppendixServiceImpl implements IAppendixService {
    @Resource
    private AppendixMapper appendixMapper;

    /**
     * 查询附件
     * 
     * @param id 附件主键
     * @return 附件
     */
    @Override
    public Appendix selectAppendixById(Long id) {
        return appendixMapper.selectAppendixById(id);
    }

    /**
     * 查询附件列表
     * 
     * @param appendix 附件
     * @return 附件
     */
    @Override
    public List<Appendix> selectAppendixList(Appendix appendix) {
        return appendixMapper.selectAppendixList(appendix);
    }

    /**
     * 新增附件
     * 
     * @param appendix 附件
     * @return 结果
     */
    @Override
    public int insertAppendix(Appendix appendix) {
        appendix.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setCreateTime(DateUtils.getNowDate());
        appendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setUpdateTime(DateUtils.getNowDate());
        return appendixMapper.insertAppendix(appendix);
    }

    /**
     * 修改附件
     * 
     * @param appendix 附件
     * @return 结果
     */
    @Override
    public int updateAppendix(Appendix appendix) {
        appendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        appendix.setUpdateTime(DateUtils.getNowDate());
        return appendixMapper.updateAppendix(appendix);
    }

    /**
     * 批量删除附件
     * 
     * @param ids 需要删除的附件主键
     * @return 结果
     */
    @Override
    public int deleteAppendixByIds(Long[] ids) {
        return appendixMapper.deleteAppendixByIds(ids);
    }

    /**
     * 删除附件信息
     * 
     * @param id 附件主键
     * @return 结果
     */
    @Override
    public int deleteAppendixById(Long id) {
        return appendixMapper.deleteAppendixById(id);
    }
}
