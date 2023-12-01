package com.ruoyi.relation.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.relation.mapper.FinancingCompanyMapper;
import com.ruoyi.relation.domain.FinancingCompany;
import com.ruoyi.relation.service.IFinancingCompanyService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 融资公司Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class FinancingCompanyServiceImpl implements IFinancingCompanyService {
    @Resource
    private FinancingCompanyMapper financingCompanyMapper;

    /**
     * 查询融资公司
     * 
     * @param id 融资公司主键
     * @return 融资公司
     */
    @Override
    public FinancingCompany selectFinancingCompanyById(Long id) {
        return financingCompanyMapper.selectFinancingCompanyById(id);
    }

    /**
     * 查询融资公司列表
     * 
     * @param financingCompany 融资公司
     * @return 融资公司
     */
    @Override
    public List<FinancingCompany> selectFinancingCompanyList(FinancingCompany financingCompany) {
        return financingCompanyMapper.selectFinancingCompanyList(financingCompany);
    }

    /**
     * 新增融资公司
     * 
     * @param financingCompany 融资公司
     * @return 结果
     */
    @Override
    public int insertFinancingCompany(FinancingCompany financingCompany) {
        financingCompany.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financingCompany.setCreateTime(DateUtils.getNowDate());
        financingCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financingCompany.setUpdateTime(DateUtils.getNowDate());
        return financingCompanyMapper.insertFinancingCompany(financingCompany);
    }

    /**
     * 修改融资公司
     * 
     * @param financingCompany 融资公司
     * @return 结果
     */
    @Override
    public int updateFinancingCompany(FinancingCompany financingCompany) {
        financingCompany.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financingCompany.setUpdateTime(DateUtils.getNowDate());
        return financingCompanyMapper.updateFinancingCompany(financingCompany);
    }

    /**
     * 批量删除融资公司
     * 
     * @param ids 需要删除的融资公司主键
     * @return 结果
     */
    @Override
    public int deleteFinancingCompanyByIds(Long[] ids) {
        return financingCompanyMapper.deleteFinancingCompanyByIds(ids);
    }

    /**
     * 删除融资公司信息
     * 
     * @param id 融资公司主键
     * @return 结果
     */
    @Override
    public int deleteFinancingCompanyById(Long id) {
        return financingCompanyMapper.deleteFinancingCompanyById(id);
    }
}
