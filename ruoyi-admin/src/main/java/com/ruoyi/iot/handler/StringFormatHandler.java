package com.ruoyi.iot.handler;

import com.google.common.base.CharMatcher;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import org.springframework.stereotype.Component;


@ChannelHandler.Sharable
@Component
public class StringFormatHandler extends BaseHandler {
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        String cleanMsg = CharMatcher.javaIsoControl().removeFrom(msg);
        ;
        ctx.fireChannelRead(cleanMsg);
    }
}
