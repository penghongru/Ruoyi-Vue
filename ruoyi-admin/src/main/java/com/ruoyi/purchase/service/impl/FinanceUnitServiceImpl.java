package com.ruoyi.purchase.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.FinanceUnitMapper;
import com.ruoyi.purchase.domain.FinanceUnit;
import com.ruoyi.purchase.service.IFinanceUnitService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 融资单位Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class FinanceUnitServiceImpl implements IFinanceUnitService {
    @Resource
    private FinanceUnitMapper financeUnitMapper;

    /**
     * 查询融资单位
     * 
     * @param id 融资单位主键
     * @return 融资单位
     */
    @Override
    public FinanceUnit selectFinanceUnitById(Long id) {
        return financeUnitMapper.selectFinanceUnitById(id);
    }

    /**
     * 查询融资单位列表
     * 
     * @param financeUnit 融资单位
     * @return 融资单位
     */
    @Override
    public List<FinanceUnit> selectFinanceUnitList(FinanceUnit financeUnit) {
        return financeUnitMapper.selectFinanceUnitList(financeUnit);
    }

    /**
     * 新增融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
    @Override
    public FinanceUnit insertFinanceUnit(FinanceUnit financeUnit) {
        financeUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeUnit.setCreateTime(DateUtils.getNowDate());
        financeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeUnit.setUpdateTime(DateUtils.getNowDate());
        financeUnitMapper.insertFinanceUnit(financeUnit);
        return financeUnit;
    }

    /**
     * 修改融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
    @Override
    public FinanceUnit updateFinanceUnit(FinanceUnit financeUnit) {
        financeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeUnit.setUpdateTime(DateUtils.getNowDate());
        financeUnitMapper.updateFinanceUnit(financeUnit);
        return financeUnit;
    }

    /**
     * 批量删除融资单位
     * 
     * @param ids 需要删除的融资单位主键
     * @return 结果
     */
    @Override
    public int deleteFinanceUnitByIds(Long[] ids) {
        return financeUnitMapper.deleteFinanceUnitByIds(ids);
    }

    /**
     * 删除融资单位信息
     * 
     * @param id 融资单位主键
     * @return 结果
     */
    @Override
    public int deleteFinanceUnitById(Long id) {
        return financeUnitMapper.deleteFinanceUnitById(id);
    }
}
