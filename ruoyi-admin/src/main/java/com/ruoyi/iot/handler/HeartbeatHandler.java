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

/**
 * 心跳处理
 */
@ChannelHandler.Sharable
@Component
public class HeartbeatHandler extends BaseHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeartbeatHandler.class);

    @Resource
    private IBsGatewayService gatewayService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        if (msg.startsWith("4000041000")) {
            LOGGER.info("收到客户端心跳响应"); // 客户端正常响应
            parseHeartBeatMsg(ctx.channel(), msg);
        } else {
            // 处理业务逻辑
            ctx.fireChannelRead(msg);
        }
    }

    private void parseHeartBeatMsg(Channel channel, String msg) {
        String[] split = msg.split("\\|");
        Map<String, Object> heartBeatMap = new HashMap<>();
        BsGateway gateway = null;
        if (split.length > 1) {
            heartBeatMap.put("坐标", split[1]);
            gateway = gatewayService.selectBsGatewayByCode(getGatewayCode(channel));
            gateway.setCoordinate(split[1]);
        }
        if (split.length > 2) {
            heartBeatMap.put("信号强度", split[2]);
            gateway.setSignStrength(split[2]);
        }
        if (gateway != null) {
            gatewayService.updateBsGateway(gateway);
        }
        LOGGER.info("网关: {} 心跳包数据：{}", getGatewayCode(channel), JSONObject.toJSONString(heartBeatMap));
    }
}