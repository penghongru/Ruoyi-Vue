package com.ruoyi.storage.service.impl;

import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.Supplier;
import com.ruoyi.order.service.CommonService;
import com.ruoyi.storage.domain.*;
import com.ruoyi.storage.mapper.ReturnedMapper;
import com.ruoyi.storage.service.IReturnedService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 退货Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class ReturnedServiceImpl implements IReturnedService {
    @Resource
    private ReturnedMapper returnedMapper;
    @Resource
    private ImportService importService;
    @Resource
    private CommonService commonService;

    /**
     * 查询退货
     *
     * @param id 退货主键
     * @return 退货
     */
    @Override
    public Returned selectReturnedById(Long id) {
        return returnedMapper.selectReturnedById(id);
    }

    /**
     * 查询退货列表
     *
     * @param returned 退货
     * @return 退货
     */
    @Override
    public List<Returned> selectReturnedList(Returned returned) {
        return returnedMapper.selectReturnedList(returned);
    }

    /**
     * 新增退货
     *
     * @param returned 退货
     * @return 结果
     */
    @Transactional
    @Override
    public int insertReturned(Returned returned) {
        commonService.setReturnNo(returned);
        int rows = returnedMapper.insertReturned(returned);
        insertReturnedDetail(returned);
        return rows;
    }

    @Transactional
    @Override
    public int insertReturnedBatch(List<Returned> returnedList) {
        return StreamUtil.of(returnedList)
                .mapToInt(this::insertReturned)
                .sum();
    }

    /**
     * 修改退货
     *
     * @param returned 退货
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReturned(Returned returned) {
        returnedMapper.deleteReturnedDetailByReturnedId(returned.getId());
        insertReturnedDetail(returned);
        return returnedMapper.updateReturned(returned);
    }

    @Transactional
    @Override
    public int updateReturnedBatch(List<Returned> returnedList) {
        return StreamUtil.of(returnedList)
                .mapToInt(this::updateReturned)
                .sum();
    }

    /**
     * 批量删除退货
     *
     * @param ids 需要删除的退货主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReturnedByIds(Long[] ids) {
        returnedMapper.deleteReturnedDetailByReturnedIds(ids);
        return returnedMapper.deleteReturnedByIds(ids);
    }

    /**
     * 删除退货信息
     *
     * @param id 退货主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReturnedById(Long id) {
        returnedMapper.deleteReturnedDetailByReturnedId(id);
        return returnedMapper.deleteReturnedById(id);
    }

    @Override
    public List<Returned> reactImportData(List<ReturnedImport> importList) {
        Map<String, Returned> returnedMap = new HashMap<>();
        for (ReturnedImport returnedImport : importList) {
            Returned returned;
            if (returnedMap.containsKey(returnedImport.getReturnedNo())) {
                returned = returnedMap.get(returnedImport.getReturnedNo());
            } else {
                returned = new Returned();
                returned.setReturnedNo(returnedImport.getReturnedNo());
                returned.setReturnedDate(returnedImport.getReturnedDate());
                Storehouse storehouse = importService.getStorehouseByName(returnedImport.getStorehouseName());
                returned.setStorehouseId(storehouse.getId());
                returned.setStorehouseName(storehouse.getName());
                SysUser user = importService.getResponseUserByNickName(returnedImport.getResponseName());
                returned.setResponseId(user.getUserId());
                returned.setResponseName(user.getNickName());
                Supplier supplier = importService.getSupplierByName(returnedImport.getSupplierName());
                returned.setSupplierId(supplier.getId());
                returned.setSupplierName(supplier.getName());
                returned.setReturnedDetailList(new ArrayList<>());
                returnedMap.put(returned.getReturnedNo(), returned);
            }
            returned.getReturnedDetailList().add(reactDetail(returnedImport));
        }
        return new ArrayList<>(returnedMap.values());
    }

    @Override
    public List<ReturnedDetail> reactReturnImportData(List<ReturnedProductImport> importList) {
        return StreamUtil.of(importList)
                .map(this::reactDetail)
                .collect(Collectors.toList());
    }

    private ReturnedDetail reactDetail(ReturnedProductImport returnedProductImport) {
        ReturnedDetail returnedDetail = new ReturnedDetail();
        Product product = importService.getProductBySerialNo(returnedProductImport.getProductNo(), returnedProductImport.getStoreSku(), returnedProductImport.getSku(), returnedProductImport.getJan());
        returnedDetail.setProductId(product.getId());
        returnedDetail.setStoreSku(product.getStoreSku());
        returnedDetail.setSku(product.getSku());
        returnedDetail.setJan(product.getJan());
        returnedDetail.setUnitPrice(product.getUnitPrice());
        returnedDetail.setYear(product.getYear());
        returnedDetail.setTypeId(product.getTypeId());
        returnedDetail.setTypeName(product.getTypeName());
        returnedDetail.setCategoryId(product.getCategoryId());
        returnedDetail.setCategoryName(product.getCategoryName());
        returnedDetail.setCount(returnedProductImport.getCount());
        return returnedDetail;
    }

    /**
     * 新增退货详情信息
     *
     * @param returned 退货对象
     */
    public void insertReturnedDetail(Returned returned) {
        List<ReturnedDetail> returnedDetailList = returned.getReturnedDetailList();
        Long id = returned.getId();
        if (StringUtils.isNotNull(returnedDetailList)) {
            List<ReturnedDetail> list = new ArrayList<ReturnedDetail>();
            for (ReturnedDetail returnedDetail : returnedDetailList) {
                returnedDetail.setReturnedId(id);
                list.add(returnedDetail);
            }
            if (!list.isEmpty()) {
                returnedMapper.batchReturnedDetail(list);
            }
        }
    }
}
