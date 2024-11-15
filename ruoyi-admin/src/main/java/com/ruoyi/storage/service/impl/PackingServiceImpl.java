package com.ruoyi.storage.service.impl;

import com.ruoyi.business.service.ImportService;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.doc.domain.Product;
import com.ruoyi.doc.domain.Store;
import com.ruoyi.order.service.CommonService;
import com.ruoyi.storage.domain.*;
import com.ruoyi.storage.mapper.PackingMapper;
import com.ruoyi.storage.service.IOutboundService;
import com.ruoyi.storage.service.IPackingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 装箱Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class PackingServiceImpl implements IPackingService {
    @Resource
    private PackingMapper packingMapper;
    @Resource
    private ImportService importService;
    @Resource
    private CommonService commonService;
    @Resource
    private IOutboundService outboundService;

    /**
     * 查询装箱
     *
     * @param id 装箱主键
     * @return 装箱
     */
    @Override
    public Packing selectPackingById(Long id) {
        return packingMapper.selectPackingById(id);
    }

    /**
     * 查询装箱列表
     *
     * @param packing 装箱
     * @return 装箱
     */
    @Override
    public List<Packing> selectPackingList(Packing packing) {
        return packingMapper.selectPackingList(packing);
    }

    /**
     * 新增装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPacking(Packing packing) {
        commonService.setPackingNo(packing);
        int rows = packingMapper.insertPacking(packing);
        insertPackingDetail(packing);
        return rows;
    }

    @Transactional
    @Override
    public int insertPackingBatch(List<Packing> packingList) {
        return StreamUtil.of(packingList)
                .mapToInt(this::insertPacking)
                .sum();
    }

    /**
     * 修改装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePacking(Packing packing) {
        packingMapper.deletePackingDetailByPackingId(packing.getId());
        insertPackingDetail(packing);
        return packingMapper.updatePacking(packing);
    }

    @Transactional
    @Override
    public int updatePackingBatch(List<Packing> packingList) {
        return StreamUtil.of(packingList)
                .mapToInt(this::updatePacking)
                .sum();
    }

    /**
     * 批量删除装箱
     *
     * @param ids 需要删除的装箱主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePackingByIds(Long[] ids) {
        packingMapper.deletePackingDetailByPackingIds(ids);
        return packingMapper.deletePackingByIds(ids);
    }

    /**
     * 删除装箱信息
     *
     * @param id 装箱主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePackingById(Long id) {
        packingMapper.deletePackingDetailByPackingId(id);
        return packingMapper.deletePackingById(id);
    }

    @Override
    public List<Packing> reactImportData(List<PackingImport> importList) {
        Map<String, Packing> packingMap = new HashMap<>();
        for (PackingImport packingImport : importList) {
            Packing packing;
            if (packingMap.containsKey(packingImport.getPackingNo())) {
                packing = packingMap.get(packingImport.getPackingNo());
            } else {
                packing = new Packing();
                packing.setPackingNo(packingImport.getPackingNo());
                packing.setPackageNo(packingImport.getPackageNo());
                packing.setWeight(packingImport.getWeight());
                packing.setDeliveryType(importService.getOutboundDeliveryMethodKey(packingImport.getDeliveryType()));
                Storehouse storehouse = importService.getStorehouseByName(packingImport.getStorehouseName());
                packing.setStorehouseId(storehouse.getId());
                packing.setStorehouseName(storehouse.getName());
                SysUser user = importService.getResponseUserByNickName(packingImport.getResponseName());
                packing.setResponseId(user.getUserId());
                packing.setResponseName(user.getNickName());
                Store store = importService.getStoreByName(packingImport.getStoreName());
                packing.setStoreId(store.getId());
                packing.setStoreName(store.getName());
                packing.setOutboundDate(packingImport.getOutboundDate());
                packing.setDeliveryType(importService.getPackingDeliveryMethodKey(packingImport.getDeliveryType()));
                packing.setPackingDetailList(new ArrayList<>());
                packingMap.put(packing.getPackingNo(), packing);
            }
            packing.getPackingDetailList().add(reactDetail(packingImport));
        }
        return new ArrayList<>(packingMap.values());
    }

    @Override
    public List<PackingDetail> reactProductImportData(List<PackingProductImport> importList) {
        return StreamUtil.of(importList)
                .map(this::reactDetail)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public int trans2Outbound(Long packingId) {
        Packing packing = selectPackingById(packingId);
        if ("2".equals(packing.getStatus())) {
            throw new ServiceException("当前装箱已出库");
        }
        packing.setStatus("1");
        Outbound outbound = new Outbound();
        BeanUtils.copyProperties(packing, outbound);
        outbound.setOutboundDetailList(
                StreamUtil.of(packing.getPackingDetailList())
                        .map(detail -> {
                            OutboundDetail outboundDetail = new OutboundDetail();
                            BeanUtils.copyProperties(detail, outboundDetail);
                            return outboundDetail;
                        })
                        .collect(Collectors.toList()));
        outboundService.insertOutbound(outbound);
        return updatePacking(packing);
    }

    private PackingDetail reactDetail(PackingProductImport packingProductImport) {
        PackingDetail packingDetail = new PackingDetail();
        Product product = importService.getProductBySku(packingProductImport.getSku());
        BeanUtils.copyBeanProp(packingDetail, product);
        packingDetail.setProductId(product.getId());
        packingDetail.setId(null);
        packingDetail.setCount(packingProductImport.getCount());
        return packingDetail;
    }

    /**
     * 新增装箱详情信息
     *
     * @param packing 装箱对象
     */
    public void insertPackingDetail(Packing packing) {
        List<PackingDetail> packingDetailList = packing.getPackingDetailList();
        Long id = packing.getId();
        if (StringUtils.isNotNull(packingDetailList)) {
            List<PackingDetail> list = new ArrayList<PackingDetail>();
            for (PackingDetail packingDetail : packingDetailList) {
                packingDetail.setPackingId(id);
                list.add(packingDetail);
            }
            if (!list.isEmpty()) {
                packingMapper.batchPackingDetail(list);
            }
        }
    }
}
