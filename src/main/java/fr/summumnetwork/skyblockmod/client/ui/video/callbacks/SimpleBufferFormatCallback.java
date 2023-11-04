package fr.summumnetwork.skyblockmod.client.ui.video.callbacks;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import uk.co.caprica.vlcj.player.embedded.videosurface.callback.BufferFormat;

public interface SimpleBufferFormatCallback {

    BufferFormat getBufferFormat(int sourceWidth, int sourceHeight);
}
