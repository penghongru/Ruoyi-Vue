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
import java.util.stream.Collectors;

/**
 * 注册处理
 */
@ChannelHandler.Sharable
@Component
public class RegisterHandler extends BaseHandler<String> {
    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterHandler.class);

    @Resource
    private IBsGatewayService gatewayService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        if (msg.startsWith("8000041000")) {// 客户端正常响应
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
        for (int i = 0; i < split.length; i++) {
            String item = split[i];
            switch (i) {
                case 1:
                    registerMap.put("网关编号", item);
                    gateway = gatewayService.selectBsGatewayByCode(item);
                    if (gateway != null) {
                        channel.attr(GATEWAY_CODE).set(gateway.getCode());
                        channel.attr(GATEWAY_ID).set(gateway.getId());
                        gatewayChannelMap.put(gateway.getId(), channel);
                        gateway.setGatewayStatus("正常");
                    }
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
        Optional.ofNullable(gateway).ifPresent(gatewayService::updateBsGateway);
        LOGGER.info("网关: {} 注册包数据：{}", getGatewayCode(channel), JSONObject.toJSONString(registerMap));
    }
}