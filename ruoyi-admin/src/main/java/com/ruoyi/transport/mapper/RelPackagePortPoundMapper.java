package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.RelPackagePortPound;

/**
 * 关系-集装箱-港口过磅Mapper接口
 * 
 * @author hongru
 * @date 2023-12-13
 */
public interface RelPackagePortPoundMapper {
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
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 关系-集装箱-港口过磅集合
     */
     List<RelPackagePortPound> selectRelPackagePortPoundList(RelPackagePortPound relPackagePortPound);

    /**
     * 查询关系-集装箱-港口过磅列表
     *
     * @param  packageIds
     * @return 关系-集装箱-港口过磅集合
     */
     List<RelPackagePortPound> selectRelPackagePortPoundListByPackageIds(Long[] packageIds);

    /**
     * 新增关系-集装箱-港口过磅
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 结果
     */
     int insertRelPackagePortPound(RelPackagePortPound relPackagePortPound);

    /**
     * 修改关系-集装箱-港口过磅
     * 
     * @param relPackagePortPound 关系-集装箱-港口过磅
     * @return 结果
     */
     int updateRelPackagePortPound(RelPackagePortPound relPackagePortPound);

    /**
     * 删除关系-集装箱-港口过磅
     * 
     * @param packageId 关系-集装箱-港口过磅主键
     * @return 结果
     */
     int deleteRelPackagePortPoundByPackageId(Long packageId);

    /**
     * 批量删除关系-集装箱-港口过磅
     * 
     * @param packageIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteRelPackagePortPoundByPackageIds(Long[] packageIds);

    /**
     * 删除关系-集装箱-港口过磅
     *
     * @param portPoundId 关系-集装箱-港口过磅主键
     * @return 结果
     */
     int deleteRelPackagePortPoundByPortPoundId(Long portPoundId);

    /**
     * 批量删除关系-集装箱-港口过磅
     *
     * @param portPoundIds 需要删除的数据主键集合
     * @return 结果
     */
     int deleteRelPackagePortPoundByPortPoundIds(Long[] portPoundIds);
}
