package p000;

import androidx.media3.common.Format;

/* renamed from: Vj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC1440Vj {
    void onAudioCodecError(Exception exc);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioDisabled(C0552IM c0552im);

    void onAudioEnabled(C0552IM c0552im);

    void onAudioInputFormatChanged(Format format, C0762LM c0762lm);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioTrackInitialized(C1507Wj c1507Wj);

    void onAudioTrackReleased(C1507Wj c1507Wj);

    void onAudioUnderrun(int i, long j, long j2);

    void onSkipSilenceEnabledChanged(boolean z);
}
