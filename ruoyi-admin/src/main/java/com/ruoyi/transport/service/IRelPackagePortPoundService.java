package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.RelPackagePortPound;

/**
 * 关系-集装箱-港口过磅Service接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface IRelPackagePortPoundService {
    /**
     * 查询关系-集装箱-港口过磅
     * 
     * @param packageId 关系-集装箱-港口过磅主键
     * @return 关系-集装箱-港口过磅
     */
     RelPackagePortPound selectRelPackagePortPoundByPackageId(Long packageId);

    /**
     * 查询关系-集装箱-港口过磅列表
     *
     * @param  packageIds
     * @return 关系-集装箱-港口过磅集合
     */
    List<RelPackagePortPound> selectRelPackagePortPoundListByPackageIds(Long[] packageIds);

    /**
     * 查询关系-集装箱-港口过磅列表
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 关系-集装箱-港口过磅集合
     */
     List<RelPackagePortPound> selectRelPackagePortPoundList(RelPackagePortPound relPackagePortPound);

    /**
     * 新增关系-集装箱-港口过磅
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 结果
     */
     RelPackagePortPound insertRelPackagePortPound(RelPackagePortPound relPackagePortPound);

    /**
     * 修改关系-集装箱-港口过磅
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 结果
     */
     RelPackagePortPound updateRelPackagePortPound(RelPackagePortPound relPackagePortPound);

    /**
     * 批量删除关系-集装箱-港口过磅
     * 
     * @param packageIds 需要删除的关系-集装箱-港口过磅主键集合
     * @return 结果
     */
     int deleteRelPackagePortPoundByPackageIds(Long[] packageIds);

    int deleteRelPackagePortPoundByPortPoundId(Long packageId);

    int deleteRelPackagePortPoundByPortPoundIds(Long[] packageIds);

    /**
     * 删除关系-集装箱-港口过磅信息
     * 
     * @param packageId 关系-集装箱-港口过磅主键
     * @return 结果
     */
     int deleteRelPackagePortPoundByPackageId(Long packageId);
}
