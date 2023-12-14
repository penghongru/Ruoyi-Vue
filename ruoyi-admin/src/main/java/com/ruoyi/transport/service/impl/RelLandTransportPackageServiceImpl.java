package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.RelLandTransportPackageMapper;
import com.ruoyi.transport.domain.RelLandTransportPackage;
import com.ruoyi.transport.service.IRelLandTransportPackageService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 关系-陆路运输-集装箱Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-14
 */
@Service
public class RelLandTransportPackageServiceImpl implements IRelLandTransportPackageService {
    @Resource
    private RelLandTransportPackageMapper relLandTransportPackageMapper;

    /**
     * 查询关系-陆路运输-集装箱
     * 
     * @param shipPackageId 关系-陆路运输-集装箱主键
     * @return 关系-陆路运输-集装箱
     */
    @Override
    public RelLandTransportPackage selectRelLandTransportPackageByShipPackageId(Long shipPackageId) {
        return relLandTransportPackageMapper.selectRelLandTransportPackageByShipPackageId(shipPackageId);
    }

    /**
     * 查询关系-陆路运输-集装箱列表
     * 
     * @param relLandTransportPackage 关系-陆路运输-集装箱
     * @return 关系-陆路运输-集装箱
     */
    @Override
    public List<RelLandTransportPackage> selectRelLandTransportPackageList(RelLandTransportPackage relLandTransportPackage) {
        return relLandTransportPackageMapper.selectRelLandTransportPackageList(relLandTransportPackage);
    }


    /**
     * 查询关系-陆路运输-集装箱列表
     *
     * @param  shipPackageIds
     * @return 关系-陆路运输-集装箱集合
     */
    @Override
    public List<RelLandTransportPackage> selectRelLandTransportPackageListByShipPackageIds(Long[] shipPackageIds){
        return relLandTransportPackageMapper.selectRelLandTransportPackageListByShipPackageIds(shipPackageIds);
    }

    /**
     * 新增关系-陆路运输-集装箱
     * 
     * @param relLandTransportPackage 关系-陆路运输-集装箱
     * @return 结果
     */
    @Override
    public RelLandTransportPackage insertRelLandTransportPackage(RelLandTransportPackage relLandTransportPackage) {
        relLandTransportPackage.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relLandTransportPackage.setCreateTime(DateUtils.getNowDate());
        relLandTransportPackage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relLandTransportPackage.setUpdateTime(DateUtils.getNowDate());
        relLandTransportPackageMapper.insertRelLandTransportPackage(relLandTransportPackage);
        return relLandTransportPackage;
    }

    /**
     * 修改关系-陆路运输-集装箱
     * 
     * @param relLandTransportPackage 关系-陆路运输-集装箱
     * @return 结果
     */
    @Override
    public RelLandTransportPackage updateRelLandTransportPackage(RelLandTransportPackage relLandTransportPackage) {
        relLandTransportPackage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        relLandTransportPackage.setUpdateTime(DateUtils.getNowDate());
        relLandTransportPackageMapper.updateRelLandTransportPackage(relLandTransportPackage);
        return relLandTransportPackage;
    }

    /**
     * 批量删除关系-陆路运输-集装箱
     * 
     * @param shipPackageIds 需要删除的关系-陆路运输-集装箱主键
     * @return 结果
     */
    @Override
    public int deleteRelLandTransportPackageByShipPackageIds(Long[] shipPackageIds) {
        return relLandTransportPackageMapper.deleteRelLandTransportPackageByShipPackageIds(shipPackageIds);
    }

    /**
     * 删除关系-陆路运输-集装箱信息
     * 
     * @param shipPackageId 关系-陆路运输-集装箱主键
     * @return 结果
     */
    @Override
    public int deleteRelLandTransportPackageByShipPackageId(Long shipPackageId) {
        return relLandTransportPackageMapper.deleteRelLandTransportPackageByShipPackageId(shipPackageId);
    }
}
