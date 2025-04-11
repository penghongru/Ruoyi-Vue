package com.ruoyi.business.basic.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsMaterialMapper;
import com.ruoyi.business.basic.domain.BsMaterial;
import com.ruoyi.business.basic.service.IBsMaterialService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 组态素材管理Service业务层处理
 *
 * @author hongru
 * @date 2025-04-10
 */
@Service
public class BsMaterialServiceImpl implements IBsMaterialService {
    @Resource
    private BsMaterialMapper bsMaterialMapper;

    /**
     * 查询组态素材管理
     *
     * @param id 组态素材管理主键
     * @return 组态素材管理
     */
    @Override
    public BsMaterial selectBsMaterialById(Long id) {
        return bsMaterialMapper.selectBsMaterialById(id);
    }

    /**
     * 查询组态素材管理列表
     *
     * @param bsMaterial 组态素材管理
     * @return 组态素材管理
     */
    @Override
    public List<BsMaterial> selectBsMaterialList(BsMaterial bsMaterial) {
        return bsMaterialMapper.selectBsMaterialList(bsMaterial);
    }

    /**
     * 新增组态素材管理
     *
     * @param bsMaterial 组态素材管理
     * @return 结果
     */
    @Override
    public int insertBsMaterial(BsMaterial bsMaterial) {
        bsMaterial.setCode(Seq.getId());
        return bsMaterialMapper.insertBsMaterial(bsMaterial);
    }

    @Transactional
    @Override
    public int insertBsMaterialBatch(List<BsMaterial> bsMaterialList) {
        return StreamUtil.of(bsMaterialList)
                .mapToInt(this::insertBsMaterial)
                .sum();
    }

    /**
     * 修改组态素材管理
     *
     * @param bsMaterial 组态素材管理
     * @return 结果
     */
    @Override
    public int updateBsMaterial(BsMaterial bsMaterial) {
        return bsMaterialMapper.updateBsMaterial(bsMaterial);
    }

    @Transactional
    @Override
    public int updateBsMaterialBatch(List<BsMaterial> bsMaterialList) {
        return StreamUtil.of(bsMaterialList)
                .mapToInt(this::updateBsMaterial)
                .sum();
    }

    /**
     * 批量删除组态素材管理
     *
     * @param ids 需要删除的组态素材管理主键
     * @return 结果
     */
    @Override
    public int deleteBsMaterialByIds(Long[] ids) {
        return bsMaterialMapper.deleteBsMaterialByIds(ids);
    }

    /**
     * 删除组态素材管理信息
     *
     * @param id 组态素材管理主键
     * @return 结果
     */
    @Override
    public int deleteBsMaterialById(Long id) {
        return bsMaterialMapper.deleteBsMaterialById(id);
    }
}
