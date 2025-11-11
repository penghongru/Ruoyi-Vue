package com.ruoyi.constants;

/**
 * 固定指令
 */
public interface CommandConstant {

    /**
     * 读取启停状态
     */
    String READ_DEVICE_RUN_STATUS = "010100000001";

    /**
     * 启动命令
     */
    String SET_DEVICE_RUN = "01050000FFFF";

    /**
     * 停止命令
     */
    String SET_DEVICE_STOP = "010500000000";

    /**
     * 读取485开关状态
     */
    String READ_485_STATUS = "010101000001";

    /**
     * 设置485开
     */
    String SET_485_ON = "01050100FFFF";

    /**
     * 设置485关
     */
    String SET_485_OFF = "010501000000";

    /**
     * 参数设置指令模版  站号+功能码+地址+值
     */
    String PROPERTY_SET_TEMPLATE = "%s06%s%s";

}
