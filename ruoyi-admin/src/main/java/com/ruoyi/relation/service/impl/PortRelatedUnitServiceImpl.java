package com.ruoyi.relation.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.relation.mapper.PortRelatedUnitMapper;
import com.ruoyi.relation.domain.PortRelatedUnit;
import com.ruoyi.relation.service.IPortRelatedUnitService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 港口相关单位Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class PortRelatedUnitServiceImpl implements IPortRelatedUnitService {
    @Resource
    private PortRelatedUnitMapper portRelatedUnitMapper;

    /**
     * 查询港口相关单位
     * 
     * @param id 港口相关单位主键
     * @return 港口相关单位
     */
    @Override
    public PortRelatedUnit selectPortRelatedUnitById(Long id) {
        return portRelatedUnitMapper.selectPortRelatedUnitById(id);
    }

    /**
     * 查询港口相关单位列表
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 港口相关单位
     */
    @Override
    public List<PortRelatedUnit> selectPortRelatedUnitList(PortRelatedUnit portRelatedUnit) {
        return portRelatedUnitMapper.selectPortRelatedUnitList(portRelatedUnit);
    }

    /**
     * 新增港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
    @Override
    public int insertPortRelatedUnit(PortRelatedUnit portRelatedUnit) {
        portRelatedUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portRelatedUnit.setCreateTime(DateUtils.getNowDate());
        portRelatedUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portRelatedUnit.setUpdateTime(DateUtils.getNowDate());
        return portRelatedUnitMapper.insertPortRelatedUnit(portRelatedUnit);
    }

    /**
     * 修改港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
    @Override
    public int updatePortRelatedUnit(PortRelatedUnit portRelatedUnit) {
        portRelatedUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portRelatedUnit.setUpdateTime(DateUtils.getNowDate());
        return portRelatedUnitMapper.updatePortRelatedUnit(portRelatedUnit);
    }

    /**
     * 批量删除港口相关单位
     * 
     * @param ids 需要删除的港口相关单位主键
     * @return 结果
     */
    @Override
    public int deletePortRelatedUnitByIds(Long[] ids) {
        return portRelatedUnitMapper.deletePortRelatedUnitByIds(ids);
    }

    /**
     * 删除港口相关单位信息
     * 
     * @param id 港口相关单位主键
     * @return 结果
     */
    @Override
    public int deletePortRelatedUnitById(Long id) {
        return portRelatedUnitMapper.deletePortRelatedUnitById(id);
    }
}
