package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.CommonPartnerContract;

/**
 * 其他合作商协议Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ICommonPartnerContractService {
    /**
     * 查询其他合作商协议
     * 
     * @param id 其他合作商协议主键
     * @return 其他合作商协议
     */
    CommonPartnerContract selectCommonPartnerContractById(Long id);

    /**
     * 查询其他合作商协议列表
     * 
     * @param commonPartnerContract 其他合作商协议
     * @return 其他合作商协议集合
     */
    List<CommonPartnerContract> selectCommonPartnerContractList(CommonPartnerContract commonPartnerContract);

    /**
     * 新增其他合作商协议
     * 
     * @param commonPartnerContract 其他合作商协议
     * @return 结果
     */
    int insertCommonPartnerContract(CommonPartnerContract commonPartnerContract);

    /**
     * 批量新增其他合作商协议
     *
     * @param commonPartnerContractList 其他合作商协议集合
     * @return 结果
     */
    int insertCommonPartnerContractBatch(List<CommonPartnerContract> commonPartnerContractList);

    /**
     * 修改其他合作商协议
     * 
     * @param commonPartnerContract 其他合作商协议
     * @return 结果
     */
    int updateCommonPartnerContract(CommonPartnerContract commonPartnerContract);

    /**
     * 批量修改其他合作商协议
     * 
     * @param commonPartnerContractList 其他合作商协议集合
     * @return 结果
     */
    int updateCommonPartnerContractBatch(List<CommonPartnerContract> commonPartnerContractList);

    /**
     * 批量删除其他合作商协议
     * 
     * @param ids 需要删除的其他合作商协议主键集合
     * @return 结果
     */
    int deleteCommonPartnerContractByIds(Long[] ids);

    /**
     * 删除其他合作商协议信息
     * 
     * @param id 其他合作商协议主键
     * @return 结果
     */
    int deleteCommonPartnerContractById(Long id);
}
