package fr.summumnetwork.skyblockmod.client.ui.video.players;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.video.VideoRenderer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import uk.co.caprica.vlcj.factory.MediaPlayerFactory;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormat;

import java.awt.*;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public class VideoPlayer extends BasePlayer {

    private volatile int texture;
    private volatile int width = 1;
    private volatile int height = 1;
    private volatile IntBuffer buffer;
    private volatile Throwable exception;

    protected final Executor executor;
    protected final ReentrantLock renderLock = new ReentrantLock();
    protected final AtomicBoolean updateFrame = new AtomicBoolean(false);
    protected final AtomicBoolean updateFirstFrame = new AtomicBoolean(false);
    protected final AtomicBoolean forceFirstFrame = new AtomicBoolean(false);

    public VideoPlayer(Executor executor) { this(null, executor, Memory::create); }

    public VideoPlayer(MediaPlayerFactory factory, Executor executor) { this(factory, executor, Memory::create); }

    public VideoPlayer(Executor executor, BufferHelper bufferHelper) { this(null, executor, bufferHelper); }

    public VideoPlayer(MediaPlayerFactory factory, Executor executor, BufferHelper bufferHelper) {
        super();
        this.executor = executor;
        this.texture = GL11.glGenTextures();
        this.init(factory, (mediaPlayer, nativeBuffers, bufferFormat) -> {
            renderLock.lock();
            try {
                buffer.put(nativeBuffers[0].asIntBuffer());
                buffer.rewind();
                updateFrame.set(true);
            } catch (Throwable t) {
                if (exception == null) {
                    exception = t;
                    SkyblockMod.LOGGER.error("[VideoPlayer] Failed due process native buffers", t);
                }
            } finally {
                renderLock.unlock();
            }
        }, (sourceWidth, sourceHeight) -> {
            renderLock.lock();
            try {
                width = sourceWidth;
                height = sourceHeight;
                buffer = bufferHelper.create(sourceWidth * sourceHeight * 4).asIntBuffer();
                updateFrame.set(true);
                updateFirstFrame.set(true);
            } catch (Throwable t) {
                if (exception == null) {
                    exception = t;
                    SkyblockMod.LOGGER.error("[VideoPlayer] Failed due create ByteBuffer", t);
                }
            } finally {
                renderLock.unlock();
            }
            return new BufferFormat("RGBA", sourceWidth, sourceHeight, new int[]{sourceWidth * 4}, new int[]{sourceHeight});
        });
        if (this.getPlayer() == null) {
            GL11.glDeleteTextures(texture);
            texture = -1;
        }
    }

    public void texSubMode(boolean mode) { this.forceFirstFrame.set(mode); }

    public void preRender() {
        if (this.getPlayer() == null) return;
        renderLock.lock();
        try {
            if (updateFrame.compareAndSet(true, false))
                VideoRenderer.applyBuffer(buffer, texture, width, height, updateFirstFrame.compareAndSet(true, forceFirstFrame.get()));
        } finally {
            renderLock.unlock();
        }
    }


    public int getWidth() { return width; }

    public int getHeight() {
        return height;
    }

    public int getGlTexture() {
        this.preRender();
        return texture;
    }

    public Dimension getDimensions() {
        if (this.getPlayer() == null) return null;
        return new Dimension(width, height);
    }

    public Dimension getMediaDimensions() {
        if (this.getPlayer() == null) return null;
        return this.getPlayer().mediaPlayer().video().videoDimension();
    }

    @Override
    public void release() {
        executor.execute(() -> {
            GL11.glDeleteTextures(texture);
            texture = -1;
        });
        super.release();
    }

    public static class Memory {
        private static final MemoryUtil.MemoryAllocator ALLOCATOR = MemoryUtil.getAllocator(false);

        public static ByteBuffer create(int pSize) {
            long i = ALLOCATOR.malloc(pSize);
            if (i == 0L) {
                throw new OutOfMemoryError("[VideoPlayer] Failed to allocate " + pSize + " bytes");
            } else {
                return MemoryUtil.memByteBuffer(i, pSize);
            }
        }
    }

    public interface BufferHelper { @Deprecated ByteBuffer create(int size); }
}
