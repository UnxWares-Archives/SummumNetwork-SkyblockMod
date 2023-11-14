package fr.summumnetwork.skyblockmod.server.http;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpRequestDecoder;
import io.netty.handler.codec.http.HttpResponseEncoder;

import java.net.InetSocketAddress;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class ServerHttpService {

    private final EventLoopGroup bossGroup;
    private final EventLoopGroup workerGroup;

    private Channel channel;

    public ServerHttpService() {
        this.bossGroup = new NioEventLoopGroup(1);
        this.workerGroup = new NioEventLoopGroup();
    }

    public void start(int port, ServerHttpHandler handler) {
        final InetSocketAddress address = new InetSocketAddress(port);

        try {
            new ServerBootstrap()
                    .channel(NioServerSocketChannel.class)
                    .group(this.bossGroup, this.workerGroup)
                    .childHandler(new ChannelInitializer<SocketChannel>() {
                        @Override
                        protected void initChannel(SocketChannel ch) throws Exception {
                            ChannelPipeline pipeline = ch.pipeline();
                            pipeline.addLast("decoder", new HttpRequestDecoder());
                            pipeline.addLast("aggregator", new HttpObjectAggregator(1024 * 1024));
                            pipeline.addLast("encoder", new HttpResponseEncoder());
                            pipeline.addLast("handler", handler);
                        }
                    })
                    .bind(address)
                    .addListener((ChannelFutureListener) future -> {
                        if (!future.isSuccess()) {
                            SkyblockMod.LOGGER.error("Unable to start Http Server on" + address, future.cause());
                            this.shutdown();
                            return;
                        }

                        this.channel = future.channel();

                        SkyblockMod.LOGGER.info("Http Server started on " + this.channel.localAddress());
                    })
                    .sync();
        } catch (InterruptedException e) {
            SkyblockMod.LOGGER.error("Failed to start Http Server", e);
            this.shutdown();
            throw new RuntimeException(e);
        }
    }

    public void shutdown() {
        try {
            if (this.channel != null) this.channel.closeFuture().syncUninterruptibly();
        } catch (Exception e) {
          SkyblockMod.LOGGER.error("An error occurred while stopping Http Server", e);
        }

        this.bossGroup.shutdownGracefully();
        this.workerGroup.shutdownGracefully();
    }
}
