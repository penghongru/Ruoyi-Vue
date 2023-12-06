package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.RelCompanyAppendixMapper;
import com.ruoyi.basic.domain.RelCompanyAppendix;
import com.ruoyi.basic.service.IRelCompanyAppendixService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 公司附件关联Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-06
 */
@Service
public class RelCompanyAppendixServiceImpl implements IRelCompanyAppendixService {
    @Resource
    private RelCompanyAppendixMapper relCompanyAppendixMapper;

    /**
     * 查询公司附件关联
     * 
     * @param companyId 公司附件关联主键
     * @return 公司附件关联
     */
    @Override
    public RelCompanyAppendix selectRelCompanyAppendixByCompanyId(Long companyId) {
        return relCompanyAppendixMapper.selectRelCompanyAppendixByCompanyId(companyId);
    }

    /**
     * 查询公司附件关联列表
     * 
     * @param relCompanyAppendix 公司附件关联
     * @return 公司附件关联
     */
    @Override
    public List<RelCompanyAppendix> selectRelCompanyAppendixList(RelCompanyAppendix relCompanyAppendix) {
        return relCompanyAppendixMapper.selectRelCompanyAppendixList(relCompanyAppendix);
    }

    /**
     * 新增公司附件关联
     * 
     * @param relCompanyAppendix 公司附件关联
     * @return 结果
     */
    @Override
    public int insertRelCompanyAppendix(RelCompanyAppendix relCompanyAppendix) {
        relCompanyAppendix.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relCompanyAppendix.setCreateTime(DateUtils.getNowDate());
        relCompanyAppendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relCompanyAppendix.setUpdateTime(DateUtils.getNowDate());
        return relCompanyAppendixMapper.insertRelCompanyAppendix(relCompanyAppendix);
    }

    /**
     * 修改公司附件关联
     * 
     * @param relCompanyAppendix 公司附件关联
     * @return 结果
     */
    @Override
    public int updateRelCompanyAppendix(RelCompanyAppendix relCompanyAppendix) {
        relCompanyAppendix.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relCompanyAppendix.setUpdateTime(DateUtils.getNowDate());
        return relCompanyAppendixMapper.updateRelCompanyAppendix(relCompanyAppendix);
    }

    /**
     * 批量删除公司附件关联
     * 
     * @param companyIds 需要删除的公司附件关联主键
     * @return 结果
     */
    @Override
    public int deleteRelCompanyAppendixByCompanyIds(Long[] companyIds) {
        return relCompanyAppendixMapper.deleteRelCompanyAppendixByCompanyIds(companyIds);
    }

    /**
     * 删除公司附件关联信息
     * 
     * @param companyId 公司附件关联主键
     * @return 结果
     */
    @Override
    public int deleteRelCompanyAppendixByCompanyId(Long companyId) {
        return relCompanyAppendixMapper.deleteRelCompanyAppendixByCompanyId(companyId);
    }
}
