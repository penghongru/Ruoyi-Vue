package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.CommonPartner;

/**
 * 其他合作商Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ICommonPartnerService {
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
     * 批量新增其他合作商
     *
     * @param commonPartnerList 其他合作商集合
     * @return 结果
     */
    int insertCommonPartnerBatch(List<CommonPartner> commonPartnerList);

    /**
     * 修改其他合作商
     * 
     * @param commonPartner 其他合作商
     * @return 结果
     */
    int updateCommonPartner(CommonPartner commonPartner);

    /**
     * 批量修改其他合作商
     * 
     * @param commonPartnerList 其他合作商集合
     * @return 结果
     */
    int updateCommonPartnerBatch(List<CommonPartner> commonPartnerList);

    /**
     * 批量删除其他合作商
     * 
     * @param ids 需要删除的其他合作商主键集合
     * @return 结果
     */
    int deleteCommonPartnerByIds(Long[] ids);

    /**
     * 删除其他合作商信息
     * 
     * @param id 其他合作商主键
     * @return 结果
     */
    int deleteCommonPartnerById(Long id);
}
