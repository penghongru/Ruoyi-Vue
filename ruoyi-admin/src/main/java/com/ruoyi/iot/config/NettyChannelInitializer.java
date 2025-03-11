package com.ruoyi.iot.config;

import com.ruoyi.iot.handler.*;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;
import io.netty.handler.timeout.IdleStateHandler;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Component
public class NettyChannelInitializer extends ChannelInitializer<SocketChannel> {
    @Resource
    private NettyServerHandler nettyServerHandler;
    @Resource
    private HeartbeatHandler heartbeatHandler;
    @Resource
    private StringFormatHandler stringFormatHandler;
    @Resource
    private RegisterHandler registerHandler;
    @Resource
    private StatusHandler statusHandler;

    @Override
    protected void initChannel(SocketChannel ch) {
        // 1. 添加字符串编解码器
        ch.pipeline().addLast(new StringDecoder());
        ch.pipeline().addLast(new StringEncoder());
        // 2. 添加状态监控器
        ch.pipeline().addLast(statusHandler);
        // 3. 添加控制字符清理器
        ch.pipeline().addLast(stringFormatHandler);
        // 4. 添加心跳处理器
        ch.pipeline().addLast(heartbeatHandler);
        // 5. 添加注册处理器
        ch.pipeline().addLast(registerHandler);
        // 6. 自定义业务处理器
        ch.pipeline().addLast(nettyServerHandler);
        // 7. 空闲处理器
        ch.pipeline().addLast(new IdleStateHandler(60, 30, 0, TimeUnit.SECONDS));
    }
}