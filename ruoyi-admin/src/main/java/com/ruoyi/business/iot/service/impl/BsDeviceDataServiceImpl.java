package com.ruoyi.business.iot.service.impl;

import com.ruoyi.business.iot.domain.BsDeviceData;
import com.ruoyi.business.iot.mapper.BsDeviceDataMapper;
import com.ruoyi.business.iot.service.IBsDeviceDataService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.config.TableManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 设备上报数据Service业务层处理
 *
 * @author hongru
 * @date 2025-03-12
 */
@Service
public class BsDeviceDataServiceImpl implements IBsDeviceDataService {
    @Resource
    private BsDeviceDataMapper bsDeviceDataMapper;
    @Resource
    private TableManager tableManager;

    /**
     * 查询设备上报数据
     *
     * @param id 设备上报数据主键
     * @return 设备上报数据
     */
    @Override
    public BsDeviceData selectBsDeviceDataById(Long id) {
        return bsDeviceDataMapper.selectBsDeviceDataById(id);
    }

    /**
     * 查询设备上报数据列表
     *
     * @param bsDeviceData 设备上报数据
     * @return 设备上报数据
     */
    @Override
    public List<BsDeviceData> selectBsDeviceDataList(BsDeviceData bsDeviceData) {
        return bsDeviceDataMapper.selectBsDeviceDataList(bsDeviceData);
    }

    /**
     * 新增设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int insertBsDeviceData(BsDeviceData bsDeviceData) {
        tableManager.createDeviceDataTableIfNotExist(bsDeviceData.getDeviceCode());
        return bsDeviceDataMapper.insertBsDeviceData(bsDeviceData);
    }

    @Transactional
    @Override
    public int insertBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        return StreamUtil.of(bsDeviceDataList)
                .mapToInt(this::insertBsDeviceData)
                .sum();
    }

    /**
     * 修改设备上报数据
     *
     * @param bsDeviceData 设备上报数据
     * @return 结果
     */
    @Override
    public int updateBsDeviceData(BsDeviceData bsDeviceData) {
        return bsDeviceDataMapper.updateBsDeviceData(bsDeviceData);
    }

    @Transactional
    @Override
    public int updateBsDeviceDataBatch(List<BsDeviceData> bsDeviceDataList) {
        return StreamUtil.of(bsDeviceDataList)
                .mapToInt(this::updateBsDeviceData)
                .sum();
    }

    /**
     * 批量删除设备上报数据
     *
     * @param ids 需要删除的设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataByIds(Long[] ids) {
        return bsDeviceDataMapper.deleteBsDeviceDataByIds(ids);
    }

    /**
     * 删除设备上报数据信息
     *
     * @param id 设备上报数据主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceDataById(Long id) {
        return bsDeviceDataMapper.deleteBsDeviceDataById(id);
    }
}
