package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.CommonPartner;
import com.ruoyi.business.basic.domain.CommonPartnerContract;

/**
 * 其他合作商Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface CommonPartnerMapper {
    /**
     * 查询其他合作商
     * 
     * @param id 其他合作商主键
     * @return 其他合作商
     */
    CommonPartner selectCommonPartnerById(Long id);

    /**
     * 查询其他合作商列表
     * 
     * @param commonPartner 其他合作商
     * @return 其他合作商集合
     */
    List<CommonPartner> selectCommonPartnerList(CommonPartner commonPartner);

    /**
     * 新增其他合作商
     * 
     * @param commonPartner 其他合作商
     * @return 结果
     */
    int insertCommonPartner(CommonPartner commonPartner);

    /**
     * 修改其他合作商
     * 
     * @param commonPartner 其他合作商
     * @return 结果
     */
    int updateCommonPartner(CommonPartner commonPartner);

    /**
     * 删除其他合作商
     * 
     * @param id 其他合作商主键
     * @return 结果
     */
    int deleteCommonPartnerById(Long id);

    /**
     * 批量删除其他合作商
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCommonPartnerByIds(Long[] ids);

    /**
     * 批量删除其他合作商协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCommonPartnerContractByPartnerIds(Long[] ids);
    
    /**
     * 批量新增其他合作商协议
     * 
     * @param commonPartnerContractList 其他合作商协议列表
     * @return 结果
     */
    int batchCommonPartnerContract(List<CommonPartnerContract> commonPartnerContractList);
    

    /**
     * 通过其他合作商主键删除其他合作商协议信息
     * 
     * @param id 其他合作商ID
     * @return 结果
     */
    int deleteCommonPartnerContractByPartnerId(Long id);
}
