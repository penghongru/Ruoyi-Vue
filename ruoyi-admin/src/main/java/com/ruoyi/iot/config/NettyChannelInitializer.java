package com.ruoyi.iot.config;

import com.ruoyi.iot.encoder.CustomerStringDecoder;
import com.ruoyi.iot.encoder.HexEncoder;
import com.ruoyi.iot.handler.HeartbeatHandler;
import com.ruoyi.iot.handler.NettyServerHandler;
import com.ruoyi.iot.handler.RegisterHandler;
import com.ruoyi.iot.handler.StatusHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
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
    private RegisterHandler registerHandler;
    @Resource
    private StatusHandler statusHandler;

    @Override
    protected void initChannel(SocketChannel ch) {
        // 添加字符串编解码器
        ch.pipeline().addLast(new CustomerStringDecoder());
        // 添加16进制编码器
        ch.pipeline().addLast(new HexEncoder());
        // 添加状态监控器
        ch.pipeline().addLast(statusHandler);
        // 添加心跳处理器
        ch.pipeline().addLast(heartbeatHandler);
        // 添加注册处理器
        ch.pipeline().addLast(registerHandler);
        // 处理粘包/拆包 - 增加最大帧长度到8192避免异常
        ch.pipeline().addLast(new LengthFieldBasedFrameDecoder(8192, 4, 2));
        // 自定义业务处理器
        ch.pipeline().addLast(nettyServerHandler);
        // 空闲处理器
        ch.pipeline().addLast(new IdleStateHandler(60, 30, 0, TimeUnit.SECONDS));
    }
}