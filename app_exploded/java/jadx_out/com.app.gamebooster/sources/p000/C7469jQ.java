package p000;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Util;

/* renamed from: jQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7469jQ {

    /* renamed from: a */
    public final Spatializer f49988a;

    /* renamed from: b */
    public final boolean f49989b;

    /* renamed from: c */
    public Handler f49990c;

    /* renamed from: d */
    public C6758iQ f49991d;

    public C7469jQ(Spatializer spatializer) {
        int immersiveAudioLevel;
        this.f49988a = spatializer;
        immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
        this.f49989b = immersiveAudioLevel != 0;
    }

    /* renamed from: a */
    public final boolean m31487a(AudioAttributes audioAttributes, Format format) {
        boolean canBeSpatialized;
        int audioTrackChannelConfig = Util.getAudioTrackChannelConfig((MimeTypes.AUDIO_E_AC3_JOC.equals(format.sampleMimeType) && format.channelCount == 16) ? 12 : format.channelCount);
        if (audioTrackChannelConfig == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(audioTrackChannelConfig);
        int i = format.sampleRate;
        if (i != -1) {
            channelMask.setSampleRate(i);
        }
        canBeSpatialized = this.f49988a.canBeSpatialized(audioAttributes.getAudioAttributesV21().audioAttributes, channelMask.build());
        return canBeSpatialized;
    }
}
