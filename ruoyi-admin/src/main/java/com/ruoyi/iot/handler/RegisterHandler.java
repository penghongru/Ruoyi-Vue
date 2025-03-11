package com.ruoyi.iot.handler;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@ChannelHandler.Sharable
@Component
public class RegisterHandler extends BaseHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterHandler.class);

    @Resource
    private IBsGatewayService gatewayService;

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) {
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        if (msg.startsWith("8000041000")) {
            LOGGER.info("收到客户端注册数据"); // 客户端正常响应
            parseRegisterMsg(ctx.channel(), msg);
        } else {
            // 处理业务逻辑
            ctx.fireChannelRead(msg);
        }

    }


    private void parseRegisterMsg(Channel channel, String msg) {
        String[] split = msg.split("\\|");
        Map<String, Object> registerMap = new HashMap<>();
        BsGateway gateway = null;
        if (split.length > 1) {
            registerMap.put("网关编号", split[1]);
            gateway = gatewayService.selectBsGatewayByCode(split[1]);
            if (gateway != null) {
                channel.attr(GATEWAY_CODE).set(gateway.getCode());
                channel.attr(GATEWAY_ID).set(gateway.getId());
                deviceChannelMap.put(gateway.getId(), channel);
            }
        }
        if (split.length > 2) {
            registerMap.put("CCID", split[2]);
            Optional.ofNullable(gateway).ifPresent(obj -> obj.setCcid(split[2]));
        }
        if (split.length > 3) {
            registerMap.put("MSI", split[3]);
        }
        if (split.length > 4) {
            registerMap.put("坐标", split[4]);
            Optional.ofNullable(gateway).ifPresent(obj -> obj.setCoordinate(split[4]));
        }
        if (split.length > 5) {
            registerMap.put("DTU版本号", split[5]);
        }
        Optional.ofNullable(gateway).ifPresent(gatewayService::updateBsGateway);
        LOGGER.info("网关: {} 注册包数据：{}", getGatewayCode(channel), JSONObject.toJSONString(registerMap));
    }
}