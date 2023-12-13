package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.RelPackagePortPoundMapper;
import com.ruoyi.transport.domain.RelPackagePortPound;
import com.ruoyi.transport.service.IRelPackagePortPoundService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 关系-集装箱-港口过磅Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class RelPackagePortPoundServiceImpl implements IRelPackagePortPoundService {
    @Resource
    private RelPackagePortPoundMapper relPackagePortPoundMapper;

    /**
     * 查询关系-集装箱-港口过磅
     * 
     * @param packageId 关系-集装箱-港口过磅主键
     * @return 关系-集装箱-港口过磅
     */
    @Override
    public RelPackagePortPound selectRelPackagePortPoundByPackageId(Long packageId) {
        return relPackagePortPoundMapper.selectRelPackagePortPoundByPackageId(packageId);
    }

    /**
     * 查询关系-集装箱-港口过磅列表
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 关系-集装箱-港口过磅
     */
    @Override
    public List<RelPackagePortPound> selectRelPackagePortPoundList(RelPackagePortPound relPackagePortPound) {
        return relPackagePortPoundMapper.selectRelPackagePortPoundList(relPackagePortPound);
    }


    /**
     * 查询关系-集装箱-港口过磅列表
     *
     * @param  packageIds
     * @return 关系-集装箱-港口过磅集合
     */
    @Override
    public List<RelPackagePortPound> selectRelPackagePortPoundListByPackageIds(Long[] packageIds){
        return relPackagePortPoundMapper.selectRelPackagePortPoundListByPackageIds(packageIds);
    }

    /**
     * 新增关系-集装箱-港口过磅
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 结果
     */
    @Override
    public RelPackagePortPound insertRelPackagePortPound(RelPackagePortPound relPackagePortPound) {
        relPackagePortPound.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relPackagePortPound.setCreateTime(DateUtils.getNowDate());
        relPackagePortPound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relPackagePortPound.setUpdateTime(DateUtils.getNowDate());
        relPackagePortPoundMapper.insertRelPackagePortPound(relPackagePortPound);
        return relPackagePortPound;
    }

    /**
     * 修改关系-集装箱-港口过磅
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 结果
     */
    @Override
    public RelPackagePortPound updateRelPackagePortPound(RelPackagePortPound relPackagePortPound) {
        relPackagePortPound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relPackagePortPound.setUpdateTime(DateUtils.getNowDate());
        relPackagePortPoundMapper.updateRelPackagePortPound(relPackagePortPound);
        return relPackagePortPound;
    }

    /**
     * 批量删除关系-集装箱-港口过磅
     * 
     * @param packageIds 需要删除的关系-集装箱-港口过磅主键
     * @return 结果
     */
    @Override
    public int deleteRelPackagePortPoundByPackageIds(Long[] packageIds) {
        return relPackagePortPoundMapper.deleteRelPackagePortPoundByPackageIds(packageIds);
    }

    /**
     * 删除关系-集装箱-港口过磅信息
     * 
     * @param packageId 关系-集装箱-港口过磅主键
     * @return 结果
     */
    @Override
    public int deleteRelPackagePortPoundByPortPoundId(Long packageId) {
        return relPackagePortPoundMapper.deleteRelPackagePortPoundByPortPoundId(packageId);
    }

    /**
     * 批量删除关系-集装箱-港口过磅
     *
     * @param packageIds 需要删除的关系-集装箱-港口过磅主键
     * @return 结果
     */
    @Override
    public int deleteRelPackagePortPoundByPortPoundIds(Long[] packageIds) {
        return relPackagePortPoundMapper.deleteRelPackagePortPoundByPortPoundIds(packageIds);
    }

    /**
     * 删除关系-集装箱-港口过磅信息
     *
     * @param packageId 关系-集装箱-港口过磅主键
     * @return 结果
     */
    @Override
    public int deleteRelPackagePortPoundByPackageId(Long packageId) {
        return relPackagePortPoundMapper.deleteRelPackagePortPoundByPackageId(packageId);
    }
}
