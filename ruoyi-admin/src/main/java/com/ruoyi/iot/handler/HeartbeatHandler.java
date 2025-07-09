package com.ruoyi.iot.handler;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.util.GatewayStatus;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 心跳处理
 */
@ChannelHandler.Sharable
@Component
public class HeartbeatHandler extends BaseHandler<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeartbeatHandler.class);

    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private GatewayCacheManager gatewayCacheManager;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
        // 只处理String类型的心跳消息，其他类型透传
        if (msg instanceof String) {
            String strMsg = (String) msg;
            if (strMsg.startsWith("4000041000")) {
                // 处理心跳消息
                parseHeartBeatMsg(ctx.channel(), strMsg);
                // 心跳消息在这里处理完毕，不再向下传递
                return;
            }
        } else if (msg instanceof ByteBuf) {
            // 对于ByteBuf类型的消息，需要增加引用计数再传递
            ByteBuf byteBuf = (ByteBuf) msg;
            try {
                // 增加引用计数，然后传递给下一个处理器
                // 注意：fireChannelRead不会自动释放消息，但SimpleChannelInboundHandler会在处理完后释放
                LOGGER.debug("传递ByteBuf消息，当前引用计数: {}", byteBuf.refCnt());
                ctx.fireChannelRead(byteBuf.retain());
                return;
            } catch (Exception e) {
                LOGGER.error("处理ByteBuf消息时发生错误", e);
            }
        }

        // 对于非心跳消息和ByteBuf消息，直接传递给下一个处理器
        // SimpleChannelInboundHandler默认会在此方法返回后自动释放消息
        // 但由于我们调用了fireChannelRead传递消息，需要禁止自动释放
        ctx.fireChannelRead(msg);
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
            gateway.setGatewayStatus(GatewayStatus.RUNNING);
            gatewayCacheManager.gatewayHeartBeatCache.put(gateway.getId(), new Date());
            gatewayService.updateBsGatewayOrigin(gateway);
        }
        LOGGER.debug("网关: {} 心跳包数据：{}", getGatewayCode(channel), JSONObject.toJSONString(heartBeatMap));
    }
}