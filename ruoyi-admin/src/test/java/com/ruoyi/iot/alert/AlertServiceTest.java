package com.ruoyi.iot.alert;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.service.IBsDeviceAlertService;
import com.ruoyi.business.after.service.IBsFaultBillService;
import com.ruoyi.business.after.domain.BsFaultBill;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * AlertService 测试类
 * 测试新的告警和故障管理逻辑
 * 
 * @author system
 * @date 2025-09-06
 */
@ExtendWith(MockitoExtension.class)
public class AlertServiceTest {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AlertServiceTest.class);
    
    @Mock
    private IBsDeviceAlertService deviceAlertService;
    
    @Mock
    private IBsFaultBillService faultBillService;
    
    @InjectMocks
    private AlertService alertService;
    
    private BsDevice testDevice;
    private BsProductProperty testProperty;
    
    @BeforeEach
    void setUp() {
        // 创建测试设备
        testDevice = new BsDevice();
        testDevice.setId(1L);
        testDevice.setName("测试设备001");
        testDevice.setBsDeviceAlarmList(new ArrayList<>());
        
        // 创建测试属性
        testProperty = new BsProductProperty();
        testProperty.setId(1L);
        testProperty.setCode("temperature");
        testProperty.setName("温度");
        testProperty.setIsAlarm("1");
        testProperty.setAlarm1(">=80|温度过高一级告警");
        testProperty.setAlarm2(">=90|温度过高二级告警");
        testProperty.setAlarm3(">=100|温度过高三级告警");
        testProperty.setAllowCustomerAlarm("0");
    }
    
    /**
     * 测试首次触发告警的场景
     * 应该创建故障管理单和设备告警记录
     */
    @Test
    void testFirstTimeAlarmTrigger() {
        LOGGER.info("测试首次触发告警场景");
        
        // 模拟故障管理单创建成功
        BsFaultBill mockFaultBill = new BsFaultBill();
        mockFaultBill.setId(1L);
        when(faultBillService.insertBsFaultBill(any(BsFaultBill.class))).thenReturn(1);
        
        // 模拟设备告警创建成功
        when(deviceAlertService.insertBsDeviceAlert(any())).thenReturn(1);
        
        // 触发告警（温度值为105，超过三级告警阈值100）
        alertService.addAlertTask(testDevice, testProperty, "105");
        
        // 等待异步处理完成
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 验证故障管理单被创建
        verify(faultBillService, times(1)).insertBsFaultBill(any(BsFaultBill.class));
        
        // 验证设备告警被创建
        verify(deviceAlertService, times(1)).insertBsDeviceAlert(any());
        
        LOGGER.info("首次触发告警测试完成");
    }
    
    /**
     * 测试重复告警的场景
     * 应该不重复创建故障管理单
     */
    @Test
    void testRepeatedAlarmTrigger() {
        LOGGER.info("测试重复告警场景");
        
        // 先触发一次告警
        testFirstTimeAlarmTrigger();
        
        // 重置mock计数
        reset(faultBillService, deviceAlertService);
        
        // 再次触发相同告警
        alertService.addAlertTask(testDevice, testProperty, "105");
        
        // 等待异步处理完成
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 验证故障管理单没有被重复创建
        verify(faultBillService, never()).insertBsFaultBill(any(BsFaultBill.class));
        
        // 验证设备告警没有被重复创建
        verify(deviceAlertService, never()).insertBsDeviceAlert(any());
        
        LOGGER.info("重复告警测试完成");
    }
    
    /**
     * 测试告警恢复的场景
     * 应该结束故障管理单
     */
    @Test
    void testAlarmRecovery() {
        LOGGER.info("测试告警恢复场景");
        
        // 先触发告警
        testFirstTimeAlarmTrigger();
        
        // 模拟查询故障管理单
        BsFaultBill mockFaultBill = new BsFaultBill();
        mockFaultBill.setId(1L);
        mockFaultBill.setStatus("进行中");
        when(faultBillService.selectBsFaultBillById(1L)).thenReturn(mockFaultBill);
        
        // 模拟更新故障管理单成功
        when(faultBillService.updateBsFaultBill(any(BsFaultBill.class))).thenReturn(1);
        
        // 触发正常值（温度值为75，不触发任何告警）
        alertService.addAlertTask(testDevice, testProperty, "75");
        
        // 等待异步处理完成
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 验证故障管理单被更新（结束）
        verify(faultBillService, times(1)).updateBsFaultBill(any(BsFaultBill.class));
        
        LOGGER.info("告警恢复测试完成");
    }
    
    /**
     * 测试不同告警级别的场景
     */
    @Test
    void testDifferentAlarmLevels() {
        LOGGER.info("测试不同告警级别场景");
        
        // 模拟故障管理单创建成功
        when(faultBillService.insertBsFaultBill(any(BsFaultBill.class))).thenReturn(1);
        when(deviceAlertService.insertBsDeviceAlert(any())).thenReturn(1);
        
        // 测试一级告警（温度85）
        alertService.addAlertTask(testDevice, testProperty, "85");
        
        // 等待处理
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 测试二级告警（温度95）
        alertService.addAlertTask(testDevice, testProperty, "95");
        
        // 等待处理
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 测试三级告警（温度105）
        alertService.addAlertTask(testDevice, testProperty, "105");
        
        // 等待处理
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        LOGGER.info("不同告警级别测试完成");
    }
    
    /**
     * 测试无效数据的场景
     */
    @Test
    void testInvalidData() {
        LOGGER.info("测试无效数据场景");
        
        // 测试非数字值
        alertService.addAlertTask(testDevice, testProperty, "invalid");
        
        // 测试空值
        alertService.addAlertTask(testDevice, testProperty, null);
        
        // 测试空字符串
        alertService.addAlertTask(testDevice, testProperty, "");
        
        // 等待处理
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // 验证没有创建故障管理单
        verify(faultBillService, never()).insertBsFaultBill(any(BsFaultBill.class));
        
        LOGGER.info("无效数据测试完成");
    }
}
