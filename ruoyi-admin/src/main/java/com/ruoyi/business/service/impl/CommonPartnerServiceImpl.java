package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.CommonPartnerContract;
import com.ruoyi.business.mapper.CommonPartnerMapper;
import com.ruoyi.business.domain.CommonPartner;
import com.ruoyi.business.service.ICommonPartnerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 其他合作商Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class CommonPartnerServiceImpl implements ICommonPartnerService {
    @Resource
    private CommonPartnerMapper commonPartnerMapper;

    /**
     * 查询其他合作商
     *
     * @param id 其他合作商主键
     * @return 其他合作商
     */
    @Override
    public CommonPartner selectCommonPartnerById(Long id) {
        return commonPartnerMapper.selectCommonPartnerById(id);
    }

    /**
     * 查询其他合作商列表
     *
     * @param commonPartner 其他合作商
     * @return 其他合作商
     */
    @Override
    public List<CommonPartner> selectCommonPartnerList(CommonPartner commonPartner) {
        return commonPartnerMapper.selectCommonPartnerList(commonPartner);
    }

    /**
     * 新增其他合作商
     *
     * @param commonPartner 其他合作商
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCommonPartner(CommonPartner commonPartner) {
        int rows = commonPartnerMapper.insertCommonPartner(commonPartner);
        insertCommonPartnerContract(commonPartner);
        return rows;
    }

    @Transactional
    @Override
    public int insertCommonPartnerBatch(List<CommonPartner> commonPartnerList) {
        return StreamUtil.of(commonPartnerList)
                .mapToInt(this::insertCommonPartner)
                .sum();
    }

    /**
     * 修改其他合作商
     *
     * @param commonPartner 其他合作商
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCommonPartner(CommonPartner commonPartner) {
        commonPartnerMapper.deleteCommonPartnerContractByPartnerId(commonPartner.getId());
        insertCommonPartnerContract(commonPartner);
        return commonPartnerMapper.updateCommonPartner(commonPartner);
    }

    @Transactional
    @Override
    public int updateCommonPartnerBatch(List<CommonPartner> commonPartnerList) {
        return StreamUtil.of(commonPartnerList)
                .mapToInt(this::updateCommonPartner)
                .sum();
    }

    /**
     * 批量删除其他合作商
     *
     * @param ids 需要删除的其他合作商主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCommonPartnerByIds(Long[] ids) {
        commonPartnerMapper.deleteCommonPartnerContractByPartnerIds(ids);
        return commonPartnerMapper.deleteCommonPartnerByIds(ids);
    }

    /**
     * 删除其他合作商信息
     *
     * @param id 其他合作商主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCommonPartnerById(Long id) {
        commonPartnerMapper.deleteCommonPartnerContractByPartnerId(id);
        return commonPartnerMapper.deleteCommonPartnerById(id);
    }

    /**
     * 新增其他合作商协议信息
     *
     * @param commonPartner 其他合作商对象
     */
    public void insertCommonPartnerContract(CommonPartner commonPartner) {
        List<CommonPartnerContract> commonPartnerContractList = commonPartner.getCommonPartnerContractList();
        Long id = commonPartner.getId();
        if (StringUtils.isNotNull(commonPartnerContractList)) {
            List<CommonPartnerContract> list = new ArrayList<CommonPartnerContract>();
            for (CommonPartnerContract commonPartnerContract : commonPartnerContractList) {
                commonPartnerContract.setPartnerId(id);
                commonPartnerContract.setCreateBy(commonPartner.getCreateBy());
                commonPartnerContract.setCreateTime(commonPartner.getCreateTime());
                commonPartnerContract.setUpdateBy(commonPartner.getUpdateBy());
                commonPartnerContract.setUpdateTime(commonPartner.getUpdateTime());
                list.add(commonPartnerContract);
            }
            if (!list.isEmpty()) {
                commonPartnerMapper.batchCommonPartnerContract(list);
            }
        }
    }
}
