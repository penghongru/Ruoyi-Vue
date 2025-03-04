package com.ruoyi.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.basic.mapper.CommonPartnerMapper;
import com.ruoyi.basic.domain.CommonPartner;
import com.ruoyi.basic.service.ICommonPartnerService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 其他合作商Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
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
    @Override
    public int insertCommonPartner(CommonPartner commonPartner) {
        return commonPartnerMapper.insertCommonPartner(commonPartner);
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
    @Override
    public int updateCommonPartner(CommonPartner commonPartner) {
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
    @Override
    public int deleteCommonPartnerByIds(Long[] ids) {
        return commonPartnerMapper.deleteCommonPartnerByIds(ids);
    }

    /**
     * 删除其他合作商信息
     *
     * @param id 其他合作商主键
     * @return 结果
     */
    @Override
    public int deleteCommonPartnerById(Long id) {
        return commonPartnerMapper.deleteCommonPartnerById(id);
    }
}
