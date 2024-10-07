package com.ruoyi.business.basic.service;

import com.ruoyi.adapter.service.*;
import com.ruoyi.business.basic.domain.HwPlatformConfig;
import com.ruoyi.business.service.IWasteService;
import com.ruoyi.business.service.IWasteSourceService;
import com.ruoyi.common.exception.ServiceException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Optional;

@Service
public class InitialService {
    @Resource
    private IHwPlatformConfigService platformConfigService;
    @Resource
    private IWasteService wasteService;
    @Resource
    private IWasteSourceService wasteSourceService;
    @Resource
    private JZPlatformService jzPlatformService;
    @Resource
    private GDPlatformService gdPlatformService;
    @Resource
    private JXPlatformService jxPlatformService;
    @Resource
    private HNPlatformService hnPlatformService;
    @Resource
    private AHPlatformService ahPlatformService;


    public int initialWaste() {
        HwPlatformConfig query  = new HwPlatformConfig();
        query.setDefFlag("1");
        HwPlatformConfig currentConfig = Optional.ofNullable(platformConfigService.selectHwPlatformConfigList(query))
                .orElse(Collections.emptyList())
                .stream()
                .findFirst()
                .orElse(null);
        if (currentConfig == null) {
            throw new ServiceException("未配置当前省平台");
        }
        switch (currentConfig.getFlag()) {
            case "浙江":
                return initialJZWaste();
            case "广东":
                return initialGDWaste();
            case "江西":
                return initialJXWaste();
            case "湖南":
                return initialHNWaste();
            case "安徽":
                return initialAHWaste();
            default:
                throw new ServiceException("平台标识不正确");
        }
    }

    private int initialAHWaste() {
        return 0;
    }

    private int initialHNWaste() {
        return 0;
    }

    private int initialJXWaste() {
        return 0;
    }

    private int initialGDWaste() {
        return 0;
    }

    private int initialJZWaste() {

        return 0;
    }
}
