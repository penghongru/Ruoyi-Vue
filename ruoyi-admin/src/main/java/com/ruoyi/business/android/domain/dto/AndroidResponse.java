package com.ruoyi.business.android.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * Android接口统一响应格式
 * 
 * @author ruoyi
 * @date 2025-01-07
 */
@ApiModel("Android接口响应")
public class AndroidResponse<T>
{
    /** 状态 */
    @ApiModelProperty(value = "状态", required = true)
    private Boolean status;

    /** 消息 */
    @ApiModelProperty(value = "消息", required = true)
    private String msg;

    /** 数据 */
    @ApiModelProperty(value = "数据")
    private T info;

    public AndroidResponse()
    {
    }

    public AndroidResponse(Boolean status, String msg)
    {
        this.status = status;
        this.msg = msg;
    }

    public AndroidResponse(Boolean status, String msg, T info)
    {
        this.status = status;
        this.msg = msg;
        this.info = info;
    }

    public static <T> AndroidResponse<T> success()
    {
        return new AndroidResponse<>(true, "操作成功");
    }

    public static <T> AndroidResponse<T> success(String msg)
    {
        return new AndroidResponse<>(true, msg);
    }

    public static <T> AndroidResponse<T> success(T info)
    {
        return new AndroidResponse<>(true, "操作成功", info);
    }

    public static <T> AndroidResponse<T> success(String msg, T info)
    {
        return new AndroidResponse<>(true, msg, info);
    }

    public static <T> AndroidResponse<T> error()
    {
        return new AndroidResponse<>(false, "操作失败");
    }

    public static <T> AndroidResponse<T> error(String msg)
    {
        return new AndroidResponse<>(false, msg);
    }

    public Boolean getStatus()
    {
        return status;
    }

    public void setStatus(Boolean status)
    {
        this.status = status;
    }

    public String getMsg()
    {
        return msg;
    }

    public void setMsg(String msg)
    {
        this.msg = msg;
    }

    public T getInfo()
    {
        return info;
    }

    public void setInfo(T info)
    {
        this.info = info;
    }
}

