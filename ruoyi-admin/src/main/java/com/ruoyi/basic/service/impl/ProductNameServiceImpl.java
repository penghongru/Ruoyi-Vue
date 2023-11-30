package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.ProductNameMapper;
import com.ruoyi.basic.domain.ProductName;
import com.ruoyi.basic.service.IProductNameService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 品名Service业务层处理
 * 
 * @author hongru
 * @date 2023-11-30
 */
@Service
public class ProductNameServiceImpl implements IProductNameService {
    @Resource
    private ProductNameMapper productNameMapper;

    /**
     * 查询品名
     * 
     * @param id 品名主键
     * @return 品名
     */
    @Override
    public ProductName selectProductNameById(Long id) {
        return productNameMapper.selectProductNameById(id);
    }

    /**
     * 查询品名列表
     * 
     * @param productName 品名
     * @return 品名
     */
    @Override
    public List<ProductName> selectProductNameList(ProductName productName) {
        return productNameMapper.selectProductNameList(productName);
    }

    /**
     * 新增品名
     * 
     * @param productName 品名
     * @return 结果
     */
    @Override
    public int insertProductName(ProductName productName) {
        productName.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        productName.setCreateTime(DateUtils.getNowDate());
        productName.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        productName.setUpdateTime(DateUtils.getNowDate());
        return productNameMapper.insertProductName(productName);
    }

    /**
     * 修改品名
     * 
     * @param productName 品名
     * @return 结果
     */
    @Override
    public int updateProductName(ProductName productName) {
        productName.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        productName.setUpdateTime(DateUtils.getNowDate());
        return productNameMapper.updateProductName(productName);
    }

    /**
     * 批量删除品名
     * 
     * @param ids 需要删除的品名主键
     * @return 结果
     */
    @Override
    public int deleteProductNameByIds(Long[] ids) {
        return productNameMapper.deleteProductNameByIds(ids);
    }

    /**
     * 删除品名信息
     * 
     * @param id 品名主键
     * @return 结果
     */
    @Override
    public int deleteProductNameById(Long id) {
        return productNameMapper.deleteProductNameById(id);
    }
}
