package com.ruoyi.business.device.service.impl;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsGatewayDevice;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.business.device.mapper.BsGatewayMapper;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.iot.handler.NettyServerHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 网关管理Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsGatewayServiceImpl implements IBsGatewayService {
    @Resource
    private BsGatewayMapper bsGatewayMapper;
    @Resource
    private NettyServerHandler nettyServerHandler;

    @Override
    public boolean checkCodeExist(String code) {
        return bsGatewayMapper.selectBsGatewayByCode(code) != null;
    }

    /**
     * 查询网关管理
     *
     * @param id 网关管理主键
     * @return 网关管理
     */
    @Override
    public BsGateway selectBsGatewayById(Long id) {
        return bsGatewayMapper.selectBsGatewayById(id);
    }

    /**
     * 查询网关管理列表
     *
     * @param bsGateway 网关管理
     * @return 网关管理
     */
    @Override
    public List<BsGateway> selectBsGatewayList(BsGateway bsGateway) {
        return bsGatewayMapper.selectBsGatewayList(bsGateway);
    }

    /**
     * 新增网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsGateway(BsGateway bsGateway) {
        if (checkCodeExist(bsGateway.getCode())) {
            throw new ServiceException("网关编码已存在");
        }
        int rows = bsGatewayMapper.insertBsGateway(bsGateway);
        insertBsGatewayDevice(bsGateway);
        return rows;
    }

    @Transactional
    @Override
    public int insertBsGatewayBatch(List<BsGateway> bsGatewayList) {
        return StreamUtil.of(bsGatewayList)
                .mapToInt(this::insertBsGateway)
                .sum();
    }

    /**
     * 修改网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsGateway(BsGateway bsGateway) {
        bsGateway.setCode(null);
        bsGatewayMapper.deleteBsGatewayDeviceByGatewayId(bsGateway.getId());
        insertBsGatewayDevice(bsGateway);
        return bsGatewayMapper.updateBsGateway(bsGateway);
    }

    @Transactional
    @Override
    public int updateBsGatewayBatch(List<BsGateway> bsGatewayList) {
        return StreamUtil.of(bsGatewayList)
                .mapToInt(this::updateBsGateway)
                .sum();
    }

    /**
     * 批量删除网关管理
     *
     * @param ids 需要删除的网关管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsGatewayByIds(Long[] ids) {
        bsGatewayMapper.deleteBsGatewayDeviceByGatewayIds(ids);
        return bsGatewayMapper.deleteBsGatewayByIds(ids);
    }

    /**
     * 删除网关管理信息
     *
     * @param id 网关管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsGatewayById(Long id) {
        bsGatewayMapper.deleteBsGatewayDeviceByGatewayId(id);
        return bsGatewayMapper.deleteBsGatewayById(id);
    }

    @Override
    public String sendCommand(String id, String command) {
        long gatewayId = Long.parseLong(id);
        return Optional.ofNullable(selectBsGatewayById(gatewayId))
                .map(gateway -> nettyServerHandler.sendCommandAndWait(gateway, command))
                .orElse("");
    }

    @Override
    public BsGateway selectBsGatewayByCode(String gatewayCode) {
        return bsGatewayMapper.selectBsGatewayByCode(gatewayCode);
    }

    @Override
    public BsGateway selectBsGatewayByDeviceId(Long deviceId) {
        return bsGatewayMapper.selectBsGatewayByDeviceId(deviceId);
    }

    /**
     * 新增网关设备信息
     *
     * @param bsGateway 网关管理对象
     */
    public void insertBsGatewayDevice(BsGateway bsGateway) {
        List<BsGatewayDevice> bsGatewayDeviceList = bsGateway.getBsGatewayDeviceList();
        Long id = bsGateway.getId();
        if (StringUtils.isNotNull(bsGatewayDeviceList)) {
            List<BsGatewayDevice> list = new ArrayList<BsGatewayDevice>();
            for (BsGatewayDevice bsGatewayDevice : bsGatewayDeviceList) {
                bsGatewayDevice.setGatewayId(id);
                bsGatewayDevice.setCreateBy(bsGateway.getCreateBy());
                bsGatewayDevice.setCreateTime(bsGateway.getCreateTime());
                bsGatewayDevice.setUpdateBy(bsGateway.getUpdateBy());
                bsGatewayDevice.setUpdateTime(bsGateway.getUpdateTime());
                list.add(bsGatewayDevice);
            }
            if (!list.isEmpty()) {
                bsGatewayMapper.batchBsGatewayDevice(list);
            }
        }
    }
}
