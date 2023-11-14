package fr.summumnetwork.skyblockmod.server.gameplay.azlink;

import fr.summumnetwork.skyblockmod.core.utils.HashUtils;
import fr.summumnetwork.skyblockmod.server.http.ServerHttpHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@ChannelHandler.Sharable
public class AzlinkHandler extends ServerHttpHandler {

    private final AzlinkManager azlinkManager;

    public AzlinkHandler(AzlinkManager azlinkManager) {
        this.azlinkManager = azlinkManager;
    }

    @Override
    protected void channelRead0(ChannelHandlerContext context, FullHttpRequest request) {
        String endpoint = request.uri();
        HttpMethod method = request.method();

        if (!endpoint.equals("/")) {
            this.send(context, this.response(HttpResponseStatus.NOT_FOUND, "Error: Not Found"));
            return;
        }

        if (method.equals(HttpMethod.GET)) {
            this.send(context, this.response(HttpResponseStatus.OK, "Status: OK"));
            return;
        }

        if (!method.equals(HttpMethod.POST)) {
            this.send(context, this.response(HttpResponseStatus.METHOD_NOT_ALLOWED, "Error: Method Not Allowed"));
            return;
        }

        String keyHash = HashUtils.SHA_256.hash(this.azlinkManager.getAzKey());

        if (!keyHash.equals(request.headers().get("Authorization"))) {
            this.send(context, this.response(HttpResponseStatus.FORBIDDEN, "Error: Invalid authorization"));
            return;
        }

        this.azlinkManager.fetch();

        this.send(context, this.response(HttpResponseStatus.OK, "Status: OK"));
    }
}
