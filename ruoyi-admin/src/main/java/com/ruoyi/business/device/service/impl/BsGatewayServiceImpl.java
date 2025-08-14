package com.ruoyi.business.device.service.impl;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.mapper.BsGatewayMapper;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.BelongType;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.handler.BaseHandler;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.util.GatewayStatus;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 网关管理Service业务层处理
 *
 * @author hongru
 * @date 2025-04-04
 */
@Service
public class BsGatewayServiceImpl implements IBsGatewayService {
    private static final Logger log = LoggerFactory.getLogger(BsGatewayServiceImpl.class);
    @Resource
    private BsGatewayMapper bsGatewayMapper;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsAgentService agentService;
    @Resource
    private IBsEndCustomerService endCustomerService;

    @Override
    public boolean checkCodeExist(String code) {
        return bsGatewayMapper.selectBsGatewayByCode(code) != null;
    }

    @Override
    public BsGateway selectBsGatewayById(String id) {
        return selectBsGatewayById(Long.parseLong(id));
    }

    /**
     * 查询网关管理
     *
     * @param id 网关管理主键
     * @return 网关管理
     */
    @Override
    public BsGateway selectBsGatewayById(Long id) {
        return Optional.ofNullable(bsGatewayMapper.selectBsGatewayById(id))
                .map(gateway -> {
                    BsDevice query = new BsDevice();
                    query.setGatewayId(String.valueOf(id));
                    gateway.setDeviceList(deviceService.selectBsDeviceList(query));
                    return gateway;
                })
                .orElse(null);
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

        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(bsGateway);

        int affect = bsGatewayMapper.insertBsGateway(bsGateway);
        Belong belong = belongUtil.getBelong();
        Optional.of(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .peek(device -> fillNewDeviceData(device, bsGateway, belong))
                .forEach(deviceService::insertBsDevice);
        gatewayCacheManager.getGatewayCache().put(bsGateway.getCode(), bsGateway);
        return affect;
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
    @Override
    public int updateBsGateway(BsGateway bsGateway) {
        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(bsGateway);

        Belong belong = belongUtil.getBelong();
        int affect = bsGatewayMapper.updateBsGateway(bsGateway);

        Map<Long, BsDevice> oldDeviceMap = Optional.ofNullable(bsGateway)
                .map(BsGateway::getId)
                .map(this::selectBsGatewayById)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(BsDevice::getId, v -> v));
        Optional.ofNullable(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> Objects.isNull(device.getId()))
                .peek(device -> fillNewDeviceData(device, bsGateway, belong))
                .forEach(deviceService::insertBsDevice);
        Optional.ofNullable(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> Objects.nonNull(device.getId()))
                .peek(device -> {
                    Optional.ofNullable(bsGateway.getId())
                            .ifPresent(gatewayId -> {
                                device.setGatewayId(gatewayId);
                                device.setGatewayName(bsGateway.getName());
                            });
                })
                .forEach(deviceService::updateBsDevice);
        Optional.ofNullable(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .forEach(device -> {
                    oldDeviceMap.remove(device.getId());
                });
        Optional.of(oldDeviceMap)
                .map(Map::values)
                .orElse(Collections.emptyList())
                .stream()
                .peek(device -> {
                    device.setGatewayId(null);
                    device.setGatewayName(null);
                })
                .forEach(deviceService::releaseGateway);

        // 强制同步网关下所有设备的归属信息（移到最后执行，避免被其他设备更新操作覆盖）
        syncDeviceBelongWithGateway(bsGateway);

        Optional.ofNullable(bsGateway)
                .map(BsGateway::getCode)
                .ifPresent(code -> gatewayCacheManager.getGatewayCache().put(code, bsGateway));
        return affect;
    }

    public void fillNewDeviceData(BsDevice device, BsGateway gateway, Belong belong) {
        Optional.ofNullable(gateway.getId())
                .ifPresent(gatewayId -> {
                    device.setGatewayId(gatewayId);
                    device.setGatewayName(gateway.getName());
                });

        // 直接使用网关的归属信息，确保设备与网关归属一致
        device.setCustomerId(gateway.getCustomerId());
        device.setCustomerName(gateway.getCustomerName());
        device.setAgentId(gateway.getAgentId());
        device.setAgentName(gateway.getAgentName());

        Optional.of(device)
                .map(BsDevice::getHardwareId)
                .map(hardwareService::selectBsHardwareById)
                .map(BsHardware::getName)
                .ifPresent(device::setHardwareName);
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
    @Override
    public int deleteBsGatewayByIds(Long[] ids) {
        deleteDevice(ids);
        int affect = bsGatewayMapper.deleteBsGatewayByIds(ids);
        for (Long id : ids) {
            Optional.ofNullable(selectBsGatewayById(id))
                    .map(BsGateway::getCode)
                    .ifPresent(code -> gatewayCacheManager.getGatewayCache().remove(code));
        }
        return affect;
    }

    /**
     * 删除网关管理信息
     *
     * @param id 网关管理主键
     * @return 结果
     */
    @Override
    public int deleteBsGatewayById(Long id) {
        deleteDevice(id);
        int affect = bsGatewayMapper.deleteBsGatewayById(id);
        Optional.ofNullable(selectBsGatewayById(id))
                .map(BsGateway::getCode)
                .ifPresent(code -> gatewayCacheManager.getGatewayCache().remove(code));
        return affect;
    }

    public void deleteDevice(Long... ids) {
        Stream.of(ids)
                .flatMap(gatewayId -> {
                    BsDevice query = new BsDevice();
                    query.setGatewayId(String.valueOf(gatewayId));
                    return Optional.of(query)
                            .map(deviceService::selectBsDeviceList)
                            .map(Collection::stream)
                            .orElse(Stream.empty());
                })
                .peek(device -> {
                    device.setGatewayId(null);
                    device.setGatewayName(null);
                })
                .forEach(deviceService::releaseGateway);
    }

    @Override
    public String sendCommand(String id, String command) {
        long gatewayId = Long.parseLong(id);
        return Optional.ofNullable(selectBsGatewayById(gatewayId))
                .map(gateway -> NettyServerHandler.sendCommandAndWait(gateway, command))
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

    @Override
    public int updateBsGatewayOrigin(BsGateway gateway) {
        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(gateway);

        int affect = bsGatewayMapper.updateBsGateway(gateway);

        // 强制同步网关下所有设备的归属信息
        syncDeviceBelongWithGateway(gateway);

        gatewayCacheManager.getGatewayCache().put(gateway.getCode(), gateway);
        return affect;
    }

    @Override
    public BsGateway fillListData(BsGateway bsGateway) {
        bsGateway.setSignStrength(Optional.ofNullable(bsGateway.getSignStrength())
                .map(Double::valueOf)
                .map(String::valueOf)
                .orElse("0"));

        Optional.ofNullable(bsGateway.getId())
                .map(deviceService::countGateWayDevice)
                .ifPresent(bsGateway::setDeviceCount);
        bsGateway.setGatewayStatus(BaseHandler.isGatewayOnline(bsGateway.getId()) ? GatewayStatus.RUNNING : GatewayStatus.OFFLINE);

        Optional.ofNullable(bsGateway.getId())
                .ifPresent(id -> {
                    bsGateway.setSignDate(gatewayCacheManager.gatewaySignCache.get(id));
                    bsGateway.setHeartbeatDate(gatewayCacheManager.gatewayHeartBeatCache.get(id));
                    bsGateway.setReadDate(gatewayCacheManager.gatewayReadCache.get(id));
                });

        return bsGateway;
    }

    @Override
    public void refreshGatewayStatus(String gatewayCode) {
        Optional.ofNullable(gatewayCacheManager.getGatewayByCode(gatewayCode))
                .filter(gateway -> !GatewayStatus.RUNNING.equals(gateway.getGatewayStatus()))
                .ifPresent(gateway -> {
                    gateway.setGatewayStatus(GatewayStatus.RUNNING);
                    updateBsGatewayOrigin(gateway);
                });
    }

    @Override
    public int insertBsGatewayOrigin(BsGateway gateway) {
        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(gateway);

        return bsGatewayMapper.insertBsGateway(gateway);
    }

    /**
     * 根据客户ID和代理商ID同步更新对应的名称
     *
     * @param bsGateway 网关对象
     */
    private void syncCustomerAndAgentNames(BsGateway bsGateway) {
        // 同步客户名称
        if (bsGateway.getCustomerId() != null) {
            try {
                BsEndCustomer customer = endCustomerService.selectBsEndCustomerById(bsGateway.getCustomerId());
                if (customer != null) {
                    bsGateway.setCustomerName(customer.getName());
                }
            } catch (Exception e) {
                // 如果查询客户失败，记录日志但不影响主流程
                log.warn("查询客户信息失败，客户ID: {}, 错误: {}", bsGateway.getCustomerId(), e.getMessage());
            }
        }

        // 同步代理商名称
        if (bsGateway.getAgentId() != null) {
            try {
                BsAgent agent = agentService.selectBsAgentById(bsGateway.getAgentId());
                if (agent != null) {
                    bsGateway.setAgentName(agent.getName());
                }
            } catch (Exception e) {
                // 如果查询代理商失败，记录日志但不影响主流程
                log.warn("查询代理商信息失败，代理商ID: {}, 错误: {}", bsGateway.getAgentId(), e.getMessage());
            }
        }
    }



    /**
     * 同步网关下设备的归属信息
     * 强制同步网关的归属信息到所有关联设备，不进行新旧数据对比
     *
     * @param gateway 网关信息
     */
    private void syncDeviceBelongWithGateway(BsGateway gateway) {
        long startTime = System.currentTimeMillis();

        try {
            log.info("开始同步网关[{}]下设备归属信息，网关归属：客户ID={}, 客户名称={}, 代理商ID={}, 代理商名称={}",
                    gateway.getCode(), gateway.getCustomerId(), gateway.getCustomerName(),
                    gateway.getAgentId(), gateway.getAgentName());

            // 获取当前用户和时间
            String updateBy = SecurityUtils.getUsername();
            Date updateTime = DateUtils.getNowDate();

            // 批量更新该网关下所有设备的归属信息
            int updatedCount = deviceService.updateDeviceBelongByGatewayId(
                String.valueOf(gateway.getId()),
                gateway.getCustomerId(),
                gateway.getCustomerName(),
                gateway.getAgentId(),
                gateway.getAgentName(),
                updateBy,
                updateTime
            );

            long endTime = System.currentTimeMillis();
            log.info("网关[{}]设备归属同步完成，共更新{}个关联设备，耗时{}ms",
                    gateway.getCode(), updatedCount, (endTime - startTime));

        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            log.error("同步网关[{}]下设备归属信息失败，耗时{}ms，错误信息: {}",
                    gateway.getCode(), (endTime - startTime), e.getMessage(), e);
            // 抛出异常以确保事务回滚
            throw new ServiceException("同步设备归属信息失败: " + e.getMessage());
        }
    }
}
