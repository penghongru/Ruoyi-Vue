package com.ruoyi.iot.handler;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.service.GatewayHeartbeatService;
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
    @Resource
    private GatewayHeartbeatService gatewayHeartbeatService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
        LOGGER.info("[网关心跳] channelRead0 被调用，消息类型: {}", msg.getClass().getName());

        // 只处理String类型的心跳消息，其他类型透传
        if (msg instanceof String) {
            String strMsg = (String) msg;
            LOGGER.info("[网关心跳] 收到String消息: {}", strMsg.substring(0, Math.min(50, strMsg.length())) + "...");

            if (strMsg.startsWith("4000041000")) {
                LOGGER.info("[网关心跳] 收到心跳包，网关: {}", getGatewayCode(ctx.channel()));

                // 处理心跳消息
                parseHeartBeatMsg(ctx.channel(), strMsg);

                // 心跳消息在这里处理完毕，不再向下传递
                return;
            } else {
                LOGGER.info("[网关心跳] 不是心跳包，传递给下一个handler");
            }
        } else if (msg instanceof ByteBuf) {
            LOGGER.info("[网关心跳] 收到ByteBuf消息，传递给下一个handler");
            // 对于ByteBuf类型的消息，需要增加引用计数再传递
            ByteBuf byteBuf = (ByteBuf) msg;
            try {
                // 增加引用计数，然后传递给下一个处理器
                // 注意：fireChannelRead不会自动释放消息，但SimpleChannelInboundHandler会在处理完后释放
                LOGGER.info("[网关心跳] 传递ByteBuf消息，当前引用计数: {}", byteBuf.refCnt());
                ctx.fireChannelRead(byteBuf.retain());
                return;
            } catch (Exception e) {
                LOGGER.error("[网关心跳] 处理ByteBuf消息时发生错误", e);
            }
        }

        // 对于非心跳消息和ByteBuf消息，直接传递给下一个处理器
        // SimpleChannelInboundHandler默认会在此方法返回后自动释放消息
        // 但由于我们调用了fireChannelRead传递消息，需要禁止自动释放
        ctx.fireChannelRead(msg);
        LOGGER.info("[网关心跳] channelRead0 执行完成");
    }

    private void parseHeartBeatMsg(Channel channel, String msg) {
        String gatewayCode = getGatewayCode(channel);

        LOGGER.info("[网关心跳] 开始解析心跳包，网关: {}, 原始数据: {}", gatewayCode, msg);

        try {
            String[] split = msg.split("\\|");
            LOGGER.info("[网关心跳] 心跳包分段数量: {}", split.length);

            Map<String, Object> heartBeatMap = new HashMap<>();
            for (int i = 0; i < split.length; i++) {
                String item = split[i];
                LOGGER.info("[网关心跳] 分段[{}]: {}", i, item);

                switch (i) {
                    case 1:
                        heartBeatMap.put("坐标", item);
                        break;
                    case 2:
                        try {
                            int signStrength = Integer.parseInt(hexToDecimal(stringToHexFast(item)));
                            LOGGER.debug("[网关心跳] 解析到信号强度: {}", signStrength);
                            if (signStrength >= 0 && signStrength <= 32) {
                                heartBeatMap.put("信号强度", signStrength);
                            } else {
                                // 信号强度超出范围，使用默认值0，改为 DEBUG 级别
                                LOGGER.debug("[网关心跳] 网关[{}]信号强度超出范围: {}，使用默认值0", gatewayCode, signStrength);
                                heartBeatMap.put("信号强度", 0);
                            }
                        } catch (Exception e) {
                            // 解析失败，使用默认值0，改为 DEBUG 级别
                            LOGGER.debug("[网关心跳] 网关[{}]解析信号强度失败: {}，使用默认值0", gatewayCode, e.getMessage());
                            heartBeatMap.put("信号强度", 0);
                        }
                        break;
                    case 0:
                    default:
                        break;
                }
            }

            LOGGER.info("[网关心跳] 心跳包解析结果: {}", JSONObject.toJSONString(heartBeatMap));

            // 无论是否包含信号强度，都应该更新心跳时间
            BsGateway gateway = gatewayService.selectBsGatewayByCode(gatewayCode);

            if (gateway != null) {
                LOGGER.debug("[网关心跳] 网关[{}]更新前状态: {}", gatewayCode, gateway.getGatewayStatus());

                // 更新心跳包特有的信息
                if (heartBeatMap.containsKey("信号强度")) {
                    gateway.setSignStrength(heartBeatMap.get("信号强度").toString());
                }
                if (heartBeatMap.containsKey("坐标")) {
                    gateway.setCoordinate(heartBeatMap.get("坐标").toString());
                }
                // 注意：不要在这里设置 gateway.setGatewayStatus(GatewayStatus.RUNNING)
                // 状态更新由 GatewayHeartbeatService.updateHeartbeat() 根据数据库中的实际状态来决定
                // 否则会导致离线状态的网关无法正确恢复为运行状态

                // 使用统一的心跳服务更新心跳时间和状态
                gatewayHeartbeatService.updateHeartbeat(gateway, "heartbeat");

                LOGGER.debug("[网关心跳] 网关[{}]心跳包处理成功，信号强度: {}",
                    gatewayCode, heartBeatMap.getOrDefault("信号强度", "未知"));
            } else {
                LOGGER.warn("[网关心跳] 网关[{}]不存在，无法更新心跳数据", gatewayCode);
            }

        } catch (Exception e) {
            LOGGER.error("[网关心跳] 网关[{}]解析心跳包失败: {}", gatewayCode, e.getMessage(), e);
        }
    }

    /**
     * 更新缓存中的网关状态
     *
     * @param gateway 网关对象
     */
    private void updateGatewayCache(BsGateway gateway) {
        try {
            BsGateway cachedGateway = gatewayCacheManager.getGatewayCache().get(gateway.getCode());

            if (cachedGateway != null) {
                // 更新缓存中的网关状态和心跳时间
                cachedGateway.setGatewayStatus(gateway.getGatewayStatus());
                cachedGateway.setHeartbeatDate(gateway.getHeartbeatDate());
                cachedGateway.setSignStrength(gateway.getSignStrength());
                cachedGateway.setCoordinate(gateway.getCoordinate());

                LOGGER.debug("[网关心跳] 已同步更新缓存中的网关[{}]状态为: {}",
                    gateway.getCode(), gateway.getGatewayStatus());
            } else {
                LOGGER.warn("[网关心跳] 缓存中未找到网关[{}]，无法更新缓存", gateway.getCode());
            }
        } catch (Exception e) {
            LOGGER.error("[网关心跳] 更新缓存中的网关[{}]状态时发生异常: {}",
                gateway.getCode(), e.getMessage(), e);
        }
    }
}