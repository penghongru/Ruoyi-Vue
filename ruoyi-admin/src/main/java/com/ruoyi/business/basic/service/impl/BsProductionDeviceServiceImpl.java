package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;

import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.business.basic.mapper.BsProductionDeviceMapper;
import com.ruoyi.business.basic.domain.BsProductionDevice;
import com.ruoyi.business.basic.service.IBsProductionDeviceService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产设备Service业务层处理
 *
 * @author hongru
 * @date 2025-06-09
 */
@Service
public class BsProductionDeviceServiceImpl implements IBsProductionDeviceService {
    @Resource
    private BsProductionDeviceMapper bsProductionDeviceMapper;

    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询生产设备
     *
     * @param id 生产设备主键
     * @return 生产设备
     */
    @Override
    public BsProductionDevice selectBsProductionDeviceById(Long id) {
        return bsProductionDeviceMapper.selectBsProductionDeviceById(id);
    }

    /**
     * 查询生产设备列表
     *
     * @param bsProductionDevice 生产设备
     * @return 生产设备
     */
    @Override
    public List<BsProductionDevice> selectBsProductionDeviceList(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.selectBsProductionDeviceList(bsProductionDevice);
    }

    /**
     * 新增生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    @Override
    public int insertBsProductionDevice(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.insertBsProductionDevice(bsProductionDevice);
    }

    @Transactional
    @Override
    public int insertBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList) {
        if (bsProductionDeviceList == null || bsProductionDeviceList.isEmpty()) {
            return 0;
        }

        // 1. 去重处理：对于编码重复的数据，只保留第一个
        List<BsProductionDevice> deduplicatedList = deduplicateByCode(bsProductionDeviceList);

        // 2. 统一处理 belong 信息
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 3. 为每个生产设备设置 belong 信息和处理编码
        for (BsProductionDevice device : deduplicatedList) {
            device.setCustomerId(customerId);
            device.setAgentId(agentId);

            // 如果用户没有填写编码，则自动生成
            if (StringUtils.isEmpty(device.getCode())) {
                // 批量插入时使用UUID确保code的绝对唯一性
                // 格式：时间戳 + 简化UUID（8位）
                String timePrefix = com.ruoyi.common.utils.DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase();
                device.setCode(timePrefix + uuidSuffix);
            }
        }

        // 4. 过滤掉与数据库中已有数据重复的记录
        List<BsProductionDevice> finalList = filterExistingCodes(deduplicatedList);

        // 5. 分批处理，避免SQL过长，每批最多500条记录
        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < finalList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, finalList.size());
            List<BsProductionDevice> batch = finalList.subList(i, endIndex);
            totalInserted += bsProductionDeviceMapper.insertBsProductionDeviceBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 对导入数据按编码去重，保留第一个
     *
     * @param bsProductionDeviceList 生产设备列表
     * @return 去重后的列表
     */
    private List<BsProductionDevice> deduplicateByCode(List<BsProductionDevice> bsProductionDeviceList) {
        Set<String> seenCodes = new HashSet<>();
        List<BsProductionDevice> deduplicatedList = new ArrayList<>();

        for (BsProductionDevice device : bsProductionDeviceList) {
            String code = device.getCode();

            // 对于有编码的记录，检查是否重复
            if (StringUtils.isNotEmpty(code)) {
                if (seenCodes.add(code)) {
                    // 第一次出现，保留
                    deduplicatedList.add(device);
                }
                // 重复的直接忽略
            } else {
                // 没有编码的记录都保留（后续会自动生成唯一编码）
                deduplicatedList.add(device);
            }
        }

        return deduplicatedList;
    }

    /**
     * 过滤掉与数据库中已有数据重复编码的记录
     *
     * @param bsProductionDeviceList 生产设备列表
     * @return 过滤后的列表
     */
    private List<BsProductionDevice> filterExistingCodes(List<BsProductionDevice> bsProductionDeviceList) {
        List<String> codes = new ArrayList<>();
        for (BsProductionDevice device : bsProductionDeviceList) {
            if (StringUtils.isNotEmpty(device.getCode())) {
                codes.add(device.getCode());
            }
        }

        if (codes.isEmpty()) {
            return bsProductionDeviceList;
        }

        // 查询数据库中已存在的编码
        List<BsProductionDevice> existingDevices = bsProductionDeviceMapper.selectBsProductionDeviceByCodes(codes);
        Set<String> existingCodes = new HashSet<>();
        for (BsProductionDevice existing : existingDevices) {
            existingCodes.add(existing.getCode());
        }

        // 过滤掉重复的编码
        List<BsProductionDevice> filteredList = new ArrayList<>();
        for (BsProductionDevice device : bsProductionDeviceList) {
            if (StringUtils.isEmpty(device.getCode()) || !existingCodes.contains(device.getCode())) {
                filteredList.add(device);
            }
        }

        return filteredList;
    }

    /**
     * 修改生产设备
     *
     * @param bsProductionDevice 生产设备
     * @return 结果
     */
    @Override
    public int updateBsProductionDevice(BsProductionDevice bsProductionDevice) {
        return bsProductionDeviceMapper.updateBsProductionDevice(bsProductionDevice);
    }

    @Transactional
    @Override
    public int updateBsProductionDeviceBatch(List<BsProductionDevice> bsProductionDeviceList) {
        return StreamUtil.of(bsProductionDeviceList)
                .mapToInt(this::updateBsProductionDevice)
                .sum();
    }

    /**
     * 批量删除生产设备
     *
     * @param ids 需要删除的生产设备主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionDeviceByIds(Long[] ids) {
        return bsProductionDeviceMapper.deleteBsProductionDeviceByIds(ids);
    }

    /**
     * 删除生产设备信息
     *
     * @param id 生产设备主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionDeviceById(Long id) {
        return bsProductionDeviceMapper.deleteBsProductionDeviceById(id);
    }
}
