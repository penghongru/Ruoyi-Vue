package com.ruoyi.iot.handler;

import com.google.common.base.CharMatcher;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import org.springframework.stereotype.Component;

/**
 * 字符串格式化处理， 去除控制字符
 */
@ChannelHandler.Sharable
@Component
public class StringFormatHandler extends BaseHandler {
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, String msg) {
        ctx.fireChannelRead(msg);
//        ctx.fireChannelRead(CharMatcher.javaIsoControl().removeFrom(msg));
    }
}
