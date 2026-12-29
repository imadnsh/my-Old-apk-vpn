package p000;

import androidx.media3.common.Format;
import androidx.media3.common.VideoSize;

/* renamed from: en2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface InterfaceC10835en2 {
    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(C0552IM c0552im);

    void onVideoEnabled(C0552IM c0552im);

    void onVideoFrameProcessingOffset(long j, int i);

    void onVideoInputFormatChanged(Format format, C0762LM c0762lm);

    void onVideoSizeChanged(VideoSize videoSize);
}
