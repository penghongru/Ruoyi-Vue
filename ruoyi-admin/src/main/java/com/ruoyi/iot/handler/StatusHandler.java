package com.ruoyi.iot.handler;

import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.iot.util.GatewayStatus;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 状态监听器
 */
@ChannelHandler.Sharable
@Component
public class StatusHandler extends BaseHandler<Object> {
    private static final Logger LOGGER = LoggerFactory.getLogger(StatusHandler.class);
    @Resource
    private IBsGatewayService gatewayService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) {
         if (msg instanceof ByteBuf) {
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
        // 传递给下一个处理器
        ctx.fireChannelRead(msg);

    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        LOGGER.info("新设备登录{}", ctx);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        LOGGER.error("连接异常", cause);
        ctx.close();
        removeDeviceChannel(ctx);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        LOGGER.info("设备离线");
        removeDeviceChannel(ctx);
    }

    private void removeDeviceChannel(ChannelHandlerContext ctx) {
        Long gatewayId = gatewayChannelMap.inverse().remove(ctx.channel());
        gatewayChannelMap.remove(gatewayId);
        String gatewayCode = getGatewayCode(ctx.channel());

        if (gatewayCode != null && !gatewayCode.isEmpty()) {
            // 性能优化：只更新gateway_status字段，避免全表更新和不必要的业务逻辑
            int updateResult = gatewayService.updateGatewayStatusOnly(gatewayCode, GatewayStatus.OFFLINE);
            if (updateResult > 0) {
                LOGGER.info("网关[{}]连接断开，状态已更新为离线", gatewayCode);
            } else {
                LOGGER.warn("网关[{}]连接断开，状态更新失败", gatewayCode);
            }
        }
    }
}
