package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.RelLandTransportPackage;

/**
 * 关系-陆路运输-集装箱Mapper接口
 * 
 * @author hongru
 * @date 2023-12-14
 */
public interface RelLandTransportPackageMapper {
    /**
     * 查询关系-陆路运输-集装箱
     * 
     * @param shipPackageId 关系-陆路运输-集装箱主键
     * @return 关系-陆路运输-集装箱
     */
     RelLandTransportPackage selectRelLandTransportPackageByShipPackageId(Long shipPackageId);

    /**
     * 查询关系-陆路运输-集装箱列表
     * 
     * @param relLandTransportPackage 关系-陆路运输-集装箱
     * @return 关系-陆路运输-集装箱集合
     */
     List<RelLandTransportPackage> selectRelLandTransportPackageList(RelLandTransportPackage relLandTransportPackage);

    /**
     * 查询关系-陆路运输-集装箱列表
     *
     * @param  shipPackageIds
     * @return 关系-陆路运输-集装箱集合
     */
     List<RelLandTransportPackage> selectRelLandTransportPackageListByShipPackageIds(Long[] shipPackageIds);

    /**
     * 新增关系-陆路运输-集装箱
     * 
     * @param relLandTransportPackage 关系-陆路运输-集装箱
     * @return 结果
     */
     int insertRelLandTransportPackage(RelLandTransportPackage relLandTransportPackage);

    /**
     * 修改关系-陆路运输-集装箱
     * 
     * @param relLandTransportPackage 关系-陆路运输-集装箱
     * @return 结果
     */
     int updateRelLandTransportPackage(RelLandTransportPackage relLandTransportPackage);

    /**
     * 删除关系-陆路运输-集装箱
     * 
     * @param shipPackageId 关系-陆路运输-集装箱主键
     * @return 结果
     */
     int deleteRelLandTransportPackageByShipPackageId(Long shipPackageId);

    /**
     * 批量删除关系-陆路运输-集装箱
     * 
     * @param shipPackageIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteRelLandTransportPackageByShipPackageIds(Long[] shipPackageIds);
}
