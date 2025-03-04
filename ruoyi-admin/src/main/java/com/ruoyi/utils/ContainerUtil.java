package com.ruoyi.utils;

import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.transport.domain.ContainerStatus;
import com.ruoyi.transport.service.IContainerStatusService;

public class ContainerUtil {

    private static IContainerStatusService statusService;

    /**
     * 检查集装箱号是否可用
     *
     * @param containerCode 集装箱号
     * @return 结果
     */
    public static boolean checkContainerCodeUseful(String containerCode) {
        synchronized (ContainerUtil.class) {
            if (statusService == null) {
                statusService = SpringUtils.getBean(IContainerStatusService.class);
            }
        }
        ContainerStatus containerStatus = statusService.selectContainerStatusByContainerCode(containerCode);
        return containerStatus == null || "可用".equals(containerStatus.getStatus());
    }

}
