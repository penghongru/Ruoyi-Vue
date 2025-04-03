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
import javax.print.DocFlavor;
import java.util.HashMap;
import java.util.Map;

/**
 * 心跳处理
 */
@ChannelHandler.Sharable
@Component
public class HeartbeatHandler extends BaseHandler<String> {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeartbeatHandler.class);

    @Resource
    private IBsGatewayService gatewayService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        if (msg.startsWith("4000041000")) {
            parseHeartBeatMsg(ctx.channel(), msg);
        } else {
            // 处理业务逻辑
            ctx.fireChannelRead(msg);
        }
    }

    private void parseHeartBeatMsg(Channel channel, String msg) {
        String[] split = msg.split("\\|");
        Map<String, Object> heartBeatMap = new HashMap<>();
        for (int i = 0; i < split.length; i++) {
            String item = split[i];
            switch (i) {
                case 1:
                    heartBeatMap.put("坐标", item);
                    break;
                case 2:
                    int signStrength = Integer.parseInt(hexToDecimal(stringToHexFast(item)));
                    if (signStrength >= 0 && signStrength <= 32) {
                        heartBeatMap.put("信号强度", signStrength);
                    }
                    break;
                case 0:
                default:
                    break;
            }
        }
        if (heartBeatMap.containsKey("信号强度")) {
            BsGateway gateway = gatewayService.selectBsGatewayByCode(getGatewayCode(channel));
            gateway.setSignStrength(heartBeatMap.get("信号强度").toString());
            gateway.setCoordinate(heartBeatMap.get("坐标").toString());
            gatewayService.updateBsGateway(gateway);
        }
        LOGGER.info("网关: {} 心跳包数据：{}", getGatewayCode(channel), JSONObject.toJSONString(heartBeatMap));
    }
}