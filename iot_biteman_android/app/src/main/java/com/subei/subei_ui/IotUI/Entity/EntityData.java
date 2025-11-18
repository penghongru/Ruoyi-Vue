package com.subei.subei_ui.IotUI.Entity;

import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchFlag;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchType;


public class EntityData {


    /**
     * id
     *
     * @return
     */
    public int id= 0;

    /**
     * 分控编号
     *
     * @return
     */
    public String tapNo ="";

    /**
     * 分控名称
     *
     * @return
     */
    public String tapName ="";

    /**
     * 字段分组
     *
     * @return
     */
    public String group ="";

    /**
     * 字段编号
     *
     * @return
     */
    public String code ="";

    /**
     * 字段名称
     *
     * @return
     */
    public String name= "";

    /**
     * 字段名称
     *
     * @return
     */
    public int order= 0;

    /**
     * 字段数值
     *
     * @return
     */
    public String value= "";

    /**
     * 字段单位
     *
     * @return
     */
    public String unit= "";


    /**
     * 字段类型 string qty1,qty2,qty3,qty4,switch,
     *
     * @return
     */
    public String type= "";

    /**
     * 开关编号
     *
     * @return
     */
    public int switchNo= 0;

    /**
     * 开关方式
     *
     * @return
     */
    public EnumSwitchFlag switchFlag= EnumSwitchFlag.Flag1;


    /**
     * 开关类型
     *
     * @return
     */
    public EnumSwitchType switchType= EnumSwitchType.Normal;
}