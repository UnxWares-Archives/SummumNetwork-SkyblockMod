package fr.summumnetwork.skyblockmod.client.ui.video.players;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.video.VideoManager;
import fr.summumnetwork.skyblockmod.client.ui.video.callbacks.SimpleBufferFormatCallback;
import uk.co.caprica.vlcj.binding.RuntimeUtil;
import uk.co.caprica.vlcj.factory.MediaPlayerFactory;
import uk.co.caprica.vlcj.media.InfoApi;
import uk.co.caprica.vlcj.media.MediaRef;
import uk.co.caprica.vlcj.media.TrackType;
import uk.co.caprica.vlcj.player.base.MediaPlayer;
import uk.co.caprica.vlcj.player.base.MediaPlayerEventListener;
import uk.co.caprica.vlcj.player.base.State;
import uk.co.caprica.vlcj.player.component.CallbackMediaPlayerComponent;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormat;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormatCallback;
import uk.co.caprica.vlcj.player.embedded.videosurface.callback.RenderCallback;

import java.nio.ByteBuffer;

public abstract class BasePlayer {

    private final VideoManager videoManager =  SkyblockMod.getClientManager().getGameplayManager().getVideoManager();
    protected static final EventListener LISTENER = new EventListener();

    protected String url;
    private volatile CallbackMediaPlayerComponent player;
    public CallbackMediaPlayerComponent getPlayer() { return player; }

    protected volatile boolean live = false;
    protected volatile boolean started = false;

    public void submit(Runnable r) { if (player != null) player.mediaPlayer().submit(r); }

    protected BasePlayer(MediaPlayerFactory factory, RenderCallback renderCallback, SimpleBufferFormatCallback bufferFormatCallback) {
        this.init(factory, renderCallback, bufferFormatCallback);
    }

    protected BasePlayer() {}

    protected void init(MediaPlayerFactory factory, RenderCallback renderCallback, SimpleBufferFormatCallback bufferFormatCallback) {
        if (this.videoManager.isReady() && player == null) {
            if (factory == null) factory = this.videoManager.getFactory();
            this.player = new CallbackMediaPlayerComponent(factory, null, null, false, null, renderCallback, bufferFormatCallback == null ? null : new BufferFormatCallback() {
                @Override
                public void allocatedBuffers(ByteBuffer[] buffers) {}

                @Override
                public BufferFormat getBufferFormat(int sourceWidth, int sourceHeight) {
                    return bufferFormatCallback.getBufferFormat(sourceWidth, sourceHeight);
                }
            }, null);
            player.mediaPlayer().events().addMediaPlayerEventListener(LISTENER);
        } else {
            SkyblockMod.LOGGER.error("Failed to create raw player because VLC is not loaded");
            this.player = null;
        }
    }


    public void start(String url) { this.start(url, new String[0]); }
    public void start(String url, String[] vlcArgs) {
        VideoManager.thread(3, () -> {
            this.setUrl(url);
            player.mediaPlayer().media().start(this.url, vlcArgs);
            started = true;
        });
    }

    public void startPaused(String url) { this.startPaused(url, new String[0]); }
    public void startPaused(String url, String[] vlcArgs) {
        VideoManager.thread(3, () -> {
            this.setUrl(url);
            player.mediaPlayer().media().startPaused(this.url, vlcArgs);
            started = true;
        });
    }

    public State getRawPlayerState() {
        if (player == null) return State.ERROR;
        return player.mediaPlayer().status().state();
    }

    public void play() {
        if (player == null) return;
        player.mediaPlayer().controls().play();
    }

    public void pause() {
        if (player == null) return;
        if (player.mediaPlayer().status().canPause()) player.mediaPlayer().controls().pause();
    }

    public void togglePlayback() {
        if (player == null) return;
        if (isPaused()) {
            player.mediaPlayer().controls().play();
        } else if (isPlaying()) {
            player.mediaPlayer().controls().pause();
        }
    }

    public void setPauseMode(boolean pauseMode) {
        if (player == null) return;
        if (player.mediaPlayer().status().canPause()) player.mediaPlayer().controls().setPause(pauseMode);
    }

    public void stop() {
        if (player == null) return;
        player.mediaPlayer().controls().stop();
    }

    public boolean isSafeUse() { return started; }

    public boolean isBuffering() {
        if (player == null) return false;
        return player.mediaPlayer().status().state().equals(State.BUFFERING);
    }
    public boolean isReady() {
        if (player == null) return false;
        return player.mediaPlayer().status().isPlayable();
    }
    public boolean isPaused() {
        if (player == null) return false;
        return player.mediaPlayer().status().state().equals(State.PAUSED);
    }
    public boolean isStopped() {
        if (player == null) return false;
        return player.mediaPlayer().status().state().equals(State.STOPPED);
    }
    public boolean isEnded() {
        if (player == null) return false;
        return player.mediaPlayer().status().state().equals(State.ENDED);
    }
    public boolean isMuted() {
        if (player == null) return false;
        return player.mediaPlayer().audio().isMute();
    }
    public boolean isBroken() {
        if (player == null) return true;
        return player.mediaPlayer().status().state().equals(State.ERROR);
    }

    public boolean isValid() {
        if (player == null) return false;
        return player.mediaPlayer().media().isValid();
    }
    public boolean isPlaying() {
        if (player == null) return false;
        return player.mediaPlayer().status().isPlaying();
    }

    public boolean isSeekAble() {
        if (player == null) return false;
        return player.mediaPlayer().status().isSeekable();
    }

    public void seekTo(long time) {
        if (player == null) return;
        player.mediaPlayer().controls().setTime(time);
    }

    public void seekFastTo(long ticks) {
        if (player == null) return;
        player.mediaPlayer().controls().setTime(ticks);
    }

    public void foward() {
        if (player == null) return;
        player.mediaPlayer().controls().skipTime(5000L);
    }

    public void rewind() {
        if (player == null) return;
        player.mediaPlayer().controls().skipTime(-5000L);
    }

    public void setSpeed(float rate) {
        if (player == null) return;
        player.mediaPlayer().controls().setRate(rate);
    }

    public int getVolume() {
        if (player == null) return 0;
        return player.mediaPlayer().audio().volume();
    }

    public void setVolume(int volume) {
        if (player == null) return;
        player.mediaPlayer().audio().setVolume(volume);

        if (volume == 0 && !player.mediaPlayer().audio().isMute()) player.mediaPlayer().audio().setMute(true);
        else if (volume > 0 && player.mediaPlayer().audio().isMute()) player.mediaPlayer().audio().setMute(false);
    }

    public void mute() {
        if (player == null) return;
        player.mediaPlayer().audio().setMute(true);
    }

    public void unmute() {
        if (player == null) return;
        player.mediaPlayer().audio().setMute(false);
    }

    public void setMuteMode(boolean mode) {
        if (player == null) return;
        player.mediaPlayer().audio().setMute(mode);
    }

    public long getDuration() {
        if (player == null) return 0L;
        if (!isValid() || (RuntimeUtil.isNix() && getRawPlayerState().equals(State.STOPPED))) return 0L;
        return player.mediaPlayer().status().length();
    }

    public long getMediaInfoDuration() {
        if (player == null) return 0L;
        InfoApi info = player.mediaPlayer().media().info();
        if (info != null) return info.duration();
        return 0L;
    }

    public long getTime() {
        if (player == null) return 0L;
        return player.mediaPlayer().status().time();
    }

    public boolean getRepeatMode() {
        if (player == null) return false;
        return player.mediaPlayer().controls().getRepeat();
    }

    public void setRepeatMode(boolean repeatMode) {
        if (player == null) return;
        player.mediaPlayer().controls().setRepeat(repeatMode);
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void release() {
        if (player == null) return;
        VideoManager.thread(3, () -> {
            while (!started); // WAIT FOR PLAYER START WAS FINISHED

            synchronized (this) {
                CallbackMediaPlayerComponent rawRef = player;
                player = null;

                if (rawRef == null) return;
                rawRef.mediaPlayer().release();
            }
        });
    }

    protected static final class EventListener implements MediaPlayerEventListener {
        @Override
        public void mediaChanged(MediaPlayer mediaPlayer, MediaRef media) {

        }

        @Override
        public void opening(MediaPlayer mediaPlayer) {

        }

        @Override
        public void buffering(MediaPlayer mediaPlayer, float newCache) {
            if (newCache >= 100) mediaPlayer.submit(() -> {
                mediaPlayer.audio().setVolume(100);

                int volume = 100;
                if (mediaPlayer.audio().isMute()) mediaPlayer.audio().setMute(false);
            });
        }

        @Override
        public void playing(MediaPlayer mediaPlayer) {
            mediaPlayer.submit(() -> {
                mediaPlayer.audio().setVolume(100);

                int volume = 100;
                if (mediaPlayer.audio().isMute()) mediaPlayer.audio().setMute(false);
            });
        }

        @Override
        public void paused(MediaPlayer mediaPlayer) {
            mediaPlayer.submit(() -> {
                mediaPlayer.audio().setVolume(100);

                int volume = 100;
                if (mediaPlayer.audio().isMute()) mediaPlayer.audio().setMute(false);
            });
        }

        @Override
        public void stopped(MediaPlayer mediaPlayer) {

        }

        @Override
        public void forward(MediaPlayer mediaPlayer) {

        }

        @Override
        public void backward(MediaPlayer mediaPlayer) {

        }

        @Override
        public void finished(MediaPlayer mediaPlayer) {

        }

        @Override
        public void timeChanged(MediaPlayer mediaPlayer, long newTime) {

        }

        @Override
        public void positionChanged(MediaPlayer mediaPlayer, float newPosition) {

        }

        @Override
        public void seekableChanged(MediaPlayer mediaPlayer, int newSeekable) {

        }

        @Override
        public void pausableChanged(MediaPlayer mediaPlayer, int newPausable) {

        }

        @Override
        public void titleChanged(MediaPlayer mediaPlayer, int newTitle) {

        }

        @Override
        public void snapshotTaken(MediaPlayer mediaPlayer, String filename) {

        }

        @Override
        public void lengthChanged(MediaPlayer mediaPlayer, long newLength) {

        }

        @Override
        public void videoOutput(MediaPlayer mediaPlayer, int newCount) {

        }

        @Override
        public void scrambledChanged(MediaPlayer mediaPlayer, int newScrambled) {

        }

        @Override
        public void elementaryStreamAdded(MediaPlayer mediaPlayer, TrackType type, int id) {

        }

        @Override
        public void elementaryStreamDeleted(MediaPlayer mediaPlayer, TrackType type, int id) {

        }

        @Override
        public void elementaryStreamSelected(MediaPlayer mediaPlayer, TrackType type, int id) {

        }

        @Override
        public void corked(MediaPlayer mediaPlayer, boolean corked) {

        }

        @Override
        public void muted(MediaPlayer mediaPlayer, boolean muted) {

        }

        @Override
        public void volumeChanged(MediaPlayer mediaPlayer, float volume) {

        }

        @Override
        public void audioDeviceChanged(MediaPlayer mediaPlayer, String audioDevice) {

        }

        @Override
        public void chapterChanged(MediaPlayer mediaPlayer, int newChapter) {

        }

        @Override
        public void error(MediaPlayer mediaPlayer) {

        }

        @Override
        public void mediaPlayerReady(MediaPlayer mediaPlayer) {
            mediaPlayer.submit(() -> {
                mediaPlayer.audio().setVolume(100);

                int volume = 100;
                if (mediaPlayer.audio().isMute()) mediaPlayer.audio().setMute(false);
            });
        }
    }
}
