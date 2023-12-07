package com.ruoyi.store.mapper;

import java.util.List;
import com.ruoyi.store.domain.StoreAgreement;

/**
 * 仓储协议Mapper接口
 * 
 * @author hongru
 * @date 2023-12-08
 */
public interface StoreAgreementMapper {
    /**
     * 查询仓储协议
     * 
     * @param id 仓储协议主键
     * @return 仓储协议
     */
     StoreAgreement selectStoreAgreementById(Long id);

    /**
     * 查询仓储协议列表
     * 
     * @param storeAgreement 仓储协议
     * @return 仓储协议集合
     */
     List<StoreAgreement> selectStoreAgreementList(StoreAgreement storeAgreement);

    /**
     * 新增仓储协议
     * 
     * @param storeAgreement 仓储协议
     * @return 结果
     */
     int insertStoreAgreement(StoreAgreement storeAgreement);

    /**
     * 修改仓储协议
     * 
     * @param storeAgreement 仓储协议
     * @return 结果
     */
     int updateStoreAgreement(StoreAgreement storeAgreement);

    /**
     * 删除仓储协议
     * 
     * @param id 仓储协议主键
     * @return 结果
     */
     int deleteStoreAgreementById(Long id);

    /**
     * 批量删除仓储协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteStoreAgreementByIds(Long[] ids);
}
