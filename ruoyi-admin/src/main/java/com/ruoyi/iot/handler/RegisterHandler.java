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
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 注册处理
 */
@ChannelHandler.Sharable
@Component
public class RegisterHandler extends BaseHandler<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterHandler.class);

    @Resource
    private IBsGatewayService gatewayService;
    @Resource
    private GatewayCacheManager gatewayCacheManager;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
        // 只处理String类型的注册消息，其他类型透传
        if (msg instanceof String) {
            String strMsg = (String) msg;
            if (strMsg.startsWith("8000041000")) {// 客户端正常响应
                // 处理注册消息
                parseRegisterMsg(ctx.channel(), strMsg);
                // 注册消息在这里处理完毕，不再向下传递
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

        // 对于非注册消息和ByteBuf消息，直接传递给下一个处理器
        // SimpleChannelInboundHandler默认会在此方法返回后自动释放消息
        // 但由于我们调用了fireChannelRead传递消息，需要禁止自动释放
        ctx.fireChannelRead(msg);
    }

    private void parseRegisterMsg(Channel channel, String msg) {
        String[] split = msg.split("\\|");
        Map<String, Object> registerMap = new HashMap<>();
        BsGateway gateway = null;
        for (int i = 0; i < split.length; i++) {
            String item = split[i];
            switch (i) {
                case 1:
                    registerMap.put("网关编号", item);
                    gateway = gatewayService.selectBsGatewayByCode(item);
                    if (gateway == null) {
                        gateway = new BsGateway();
                        gateway.setCode(item);
                        gateway.setCcid(split[2]);
                        gateway.setCoordinate(split[4]);
                        gateway.setSignDate(new Date());
                        gateway.setGatewayStatus(GatewayStatus.RUNNING);
                        gatewayService.insertBsGatewayOrigin(gateway);
                        LOGGER.info("新注册网关: {} 注册包数据：{}", item, msg);
                    }
                    channel.attr(GATEWAY_CODE).set(gateway.getCode());
                    channel.attr(GATEWAY_ID).set(Long.parseLong(gateway.getId()));
                    gatewayChannelMap.put(Long.parseLong(gateway.getId()), channel);
                    gateway.setGatewayStatus(GatewayStatus.RUNNING);
                    break;
                case 2:
                    registerMap.put("CCID", item);
                    Optional.ofNullable(gateway).ifPresent(obj -> obj.setCcid(item));
                    break;
                case 3:
                    registerMap.put("MSI", item);
                    break;
                case 4:
                    registerMap.put("坐标", item);
                    Optional.ofNullable(gateway).ifPresent(obj -> obj.setCoordinate(item));
                    break;
                case 5:
                    registerMap.put("DTU版本号", splitByStream(stringToHexFast(item), 2)
                            .stream()
                            .map(Integer::parseInt)
                            .map(String::valueOf)
                            .collect(Collectors.joining(".")));
                    break;
                default:
                    break;
            }
        }
        Optional.ofNullable(gateway).ifPresent(data -> {
            data.setSignDate(new Date());
            int updateResult = gatewayService.updateBsGatewayOrigin(data);

            // 同步更新缓存中的网关状态
            if (updateResult > 0) {
                updateGatewayCache(data);
            }
        });
        LOGGER.info("网关: {} 注册包数据：{}", getGatewayCode(channel), JSONObject.toJSONString(registerMap));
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
                // 更新缓存中的网关状态和注册时间
                cachedGateway.setGatewayStatus(gateway.getGatewayStatus());
                cachedGateway.setSignDate(gateway.getSignDate());
                cachedGateway.setCcid(gateway.getCcid());
                cachedGateway.setCoordinate(gateway.getCoordinate());

                LOGGER.debug("[网关注册] 已同步更新缓存中的网关[{}]状态为: {}",
                    gateway.getCode(), gateway.getGatewayStatus());
            } else {
                LOGGER.warn("[网关注册] 缓存中未找到网关[{}]，无法更新缓存", gateway.getCode());
            }
        } catch (Exception e) {
            LOGGER.error("[网关注册] 更新缓存中的网关[{}]状态时发生异常: {}",
                gateway.getCode(), e.getMessage(), e);
        }
    }
}