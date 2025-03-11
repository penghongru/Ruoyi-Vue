package com.ruoyi.iot.handler;

import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.service.IBsGatewayService;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Optional;

/**
 * 状态监听器
 */
@ChannelHandler.Sharable
@Component
public class StatusHandler extends BaseHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(StatusHandler.class);
    @Resource
    private IBsGatewayService gatewayService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        LOGGER.info("----------------------------- 收到客户端消息：{} ----------------------------------------------", msg);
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
        Optional.ofNullable(gatewayCode)
                .map(gatewayService::selectBsGatewayByCode)
                .map(gateway -> {
                    gateway.setGatewayStatus("离线");
                    return gateway;
                })
                .ifPresent(gatewayService::updateBsGateway);
    }
}
