package com.ruoyi.business.device.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.mapper.BsProductModelMapper;
import com.ruoyi.business.device.domain.BsProductModel;
import com.ruoyi.business.device.service.IBsProductModelService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产品型号Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductModelServiceImpl implements IBsProductModelService {
    @Resource
    private BsProductModelMapper bsProductModelMapper;

    /**
     * 查询产品型号
     *
     * @param id 产品型号主键
     * @return 产品型号
     */
    @Override
    public BsProductModel selectBsProductModelById(Long id) {
        return bsProductModelMapper.selectBsProductModelById(id);
    }

    /**
     * 查询产品型号列表
     *
     * @param bsProductModel 产品型号
     * @return 产品型号
     */
    @Override
    public List<BsProductModel> selectBsProductModelList(BsProductModel bsProductModel) {
        return bsProductModelMapper.selectBsProductModelList(bsProductModel);
    }

    /**
     * 新增产品型号
     *
     * @param bsProductModel 产品型号
     * @return 结果
     */
    @Override
    public int insertBsProductModel(BsProductModel bsProductModel) {
        return bsProductModelMapper.insertBsProductModel(bsProductModel);
    }

    @Transactional
    @Override
    public int insertBsProductModelBatch(List<BsProductModel> bsProductModelList) {
        return StreamUtil.of(bsProductModelList)
                .mapToInt(this::insertBsProductModel)
                .sum();
    }

    /**
     * 修改产品型号
     *
     * @param bsProductModel 产品型号
     * @return 结果
     */
    @Override
    public int updateBsProductModel(BsProductModel bsProductModel) {
        return bsProductModelMapper.updateBsProductModel(bsProductModel);
    }

    @Transactional
    @Override
    public int updateBsProductModelBatch(List<BsProductModel> bsProductModelList) {
        return StreamUtil.of(bsProductModelList)
                .mapToInt(this::updateBsProductModel)
                .sum();
    }

    /**
     * 批量删除产品型号
     *
     * @param ids 需要删除的产品型号主键
     * @return 结果
     */
    @Override
    public int deleteBsProductModelByIds(Long[] ids) {
        return bsProductModelMapper.deleteBsProductModelByIds(ids);
    }

    /**
     * 删除产品型号信息
     *
     * @param id 产品型号主键
     * @return 结果
     */
    @Override
    public int deleteBsProductModelById(Long id) {
        return bsProductModelMapper.deleteBsProductModelById(id);
    }
}
