package com.ruoyi.business.android.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty("success")  // JSON序列化时使用"success"字段名
    private Boolean status;

    /** 状态码 */
    @ApiModelProperty(value = "状态码", required = true)
    @JsonProperty("code")  // JSON序列化时使用"code"字段名
    private Integer code;

    /** 消息 */
    @ApiModelProperty(value = "消息", required = true)
    @JsonProperty("message")  // JSON序列化时使用"message"字段名
    private String msg;

    /** 数据 */
    @ApiModelProperty(value = "数据")
    @JsonProperty("data")  // JSON序列化时使用"data"字段名
    private T info;

    public AndroidResponse()
    {
        this.code = 200;  // 默认状态码200
    }

    public AndroidResponse(Boolean status, String msg)
    {
        this.status = status;
        this.code = status ? 200 : 500;  // 成功200,失败500
        this.msg = msg;
    }

    public AndroidResponse(Boolean status, String msg, T info)
    {
        this.status = status;
        this.code = status ? 200 : 500;  // 成功200,失败500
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

    public Integer getCode()
    {
        return code;
    }

    public void setCode(Integer code)
    {
        this.code = code;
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

