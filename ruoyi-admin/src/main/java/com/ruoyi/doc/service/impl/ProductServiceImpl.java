package com.ruoyi.doc.service.impl;

import java.util.*;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.doc.domain.ProductSpec;
import com.ruoyi.doc.mapper.ProductMapper;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.wrapper.ProductWrapper;
import com.ruoyi.doc.service.IProductService;

import javax.annotation.Resource;
import java.util.List;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 产品管理Service业务层处理
 *
 * @author hongru.super@gmail.comd
 * @date 2025-03-14
 */
@Service
public class ProductServiceImpl extends BaseService<ProductWrapper> implements IProductService {
    @Resource
    private ProductMapper productMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        Product query = new Product();
        query.setCode(code);
        return Optional.of(query)
                .map(productMapper::selectProductList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ProductWrapper wrapper(Product product) {
        ProductWrapper wrapper = new ProductWrapper(product);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ProductWrapper wrapper, ServiceFunction<ProductWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询产品管理
     *
     * @param id 产品管理主键
     * @return 产品管理
     */
    @Override
    public ProductWrapper selectProductById(Long id) {
        return this.wrapper(productMapper.selectProductById(id));
    }

    /**
     * 查询产品管理列表
     *
     * @param product 产品管理
     * @return 产品管理
     */
    @Override
    public List<Product> selectProductList(Product product) {
        return productMapper.selectProductList(product);
    }

    /**
     * 新增产品管理
     *
     * @param product 产品管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProduct(ProductWrapper product) {
        product.setCode(Seq.getId("PD"));
        setSoptMetadata(product);
        return this.addRel(product, wrapper -> {
            int rows = productMapper.insertProduct(product);
            insertProductSpec(product);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertProductBatch(List<ProductWrapper> productList) {
        return StreamUtil.of(productList)
                .mapToInt(this::insertProduct)
                .sum();
    }

    /**
     * 修改产品管理
     *
     * @param product 产品管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProduct(ProductWrapper product) {
        setSoptMetadata(product);
        this.deleteRel(product.getId());
        productMapper.deleteProductSpecByProductId(product.getId());
        insertProductSpec(product);
        product.setVersion(product.getVersion() + 1);
        return checkVersion(this.addRel(product, productMapper::updateProduct));
    }

    /**
     * 修改产品管理 不包含子表数据
     *
     * @param product 产品管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductOrigin(ProductWrapper product) {
        product.setVersion(product.getVersion() + 1);
        return checkVersion(productMapper.updateProduct(product));
    }

    @Transactional
    @Override
    public int updateProductBatch(List<ProductWrapper> productList) {
        return StreamUtil.of(productList)
                .mapToInt(this::updateProduct)
                .sum();
    }

    /**
     * 批量删除产品管理 - (逻辑删除)
     *
     * @param ids 需要删除的产品管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productMapper.deleteProductByIds(ids);
    }

    /**
     * 批量删除产品管理 - (物理删除)
     *
     * @param ids 需要删除的产品管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductByIdsReal(Long[] ids) {
        productMapper.deleteProductSpecByProductIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return productMapper.deleteProductByIdsReal(ids);
    }

    /**
     * 删除产品管理信息 - (逻辑删除)
     *
     * @param id 产品管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductById(Long id) {
        this.deleteRel(id);
        return productMapper.deleteProductById(id);
    }

    /**
     * 删除产品管理信息 - (物理删除)
     *
     * @param id 产品管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductByIdReal(Long id) {
        productMapper.deleteProductSpecByProductId(id);
        this.deleteRel(id);
        return productMapper.deleteProductByIdReal(id);
    }

    /**
     * 新增产品规格管理信息
     *
     * @param product 产品管理对象
     */
    public void insertProductSpec(Product product) {
        List<ProductSpec> productSpecList = product.getProductSpecList();
        Long id = product.getId();
        if (StringUtils.isNotNull(productSpecList)) {
            List<ProductSpec> list = new ArrayList<ProductSpec>();
            for (ProductSpec productSpec : productSpecList) {
                productSpec.setProductId(id);
                productSpec.setCreateBy(product.getCreateBy());
                productSpec.setCreateTime(product.getCreateTime());
                productSpec.setUpdateBy(product.getUpdateBy());
                productSpec.setUpdateTime(product.getUpdateTime());
                productSpec.setDelFlag("0");
                list.add(productSpec);
            }
            if (!list.isEmpty()) {
                productMapper.batchProductSpec(list);
            }
        }
    }


    public void setSoptMetadata(Product product) {
        if (product == null) {
            return;
        }
        JSONArray formula = JSONArray.parse(product.getOperationFormula());
        JSONObject specModal = JSONObject.parseObject(product.getSpecModal());
        String metadata = JSONObject.toJSONString(ImmutableMap.of(
                "operationFormula", formula,
                "specModal", specModal
        ));
        Optional.of(product)
                .map(Product::getProductSpecList)
                .orElse(Collections.emptyList())
                .forEach(spot -> {
                    spot.setProductId(product.getId());
                    spot.setProductName(product.getName());
                    spot.setMetadata(metadata);
                });

    }
}
