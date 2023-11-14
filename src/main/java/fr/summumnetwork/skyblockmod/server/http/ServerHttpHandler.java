package fr.summumnetwork.skyblockmod.server.http;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.*;

import java.nio.charset.StandardCharsets;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class ServerHttpHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    public FullHttpResponse response(HttpResponseStatus status, String content) {
        DefaultFullHttpResponse response = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, status);
        response.content().writeBytes(content.getBytes(StandardCharsets.UTF_8));
        return response;
    }

    public void send(ChannelHandlerContext context, FullHttpResponse response) {
        context.channel().writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);
    }
}
