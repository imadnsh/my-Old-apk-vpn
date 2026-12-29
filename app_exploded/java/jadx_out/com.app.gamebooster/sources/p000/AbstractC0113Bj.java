package p000;

import android.media.AudioFormat;
import android.media.AudioTrack;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Util;

/* renamed from: Bj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0113Bj {
    /* renamed from: a */
    public static AbstractC12315ns0 m758a(AudioAttributes audioAttributes) {
        boolean isDirectPlaybackSupported;
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        AbstractC13434uj2 it = C0310Ej.f3608e.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (Util.SDK_INT >= Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(intValue)) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), audioAttributes.getAudioAttributesV21().audioAttributes);
                if (isDirectPlaybackSupported) {
                    m32841n.m29208a(num);
                }
            }
        }
        m32841n.m29208a(2);
        return m32841n.m31341g();
    }

    /* renamed from: b */
    public static int m759b(int i, int i2, AudioAttributes audioAttributes) {
        boolean isDirectPlaybackSupported;
        for (int i3 = 10; i3 > 0; i3--) {
            int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i3);
            if (audioTrackChannelConfig != 0) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(audioTrackChannelConfig).build(), audioAttributes.getAudioAttributesV21().audioAttributes);
                if (isDirectPlaybackSupported) {
                    return i3;
                }
            }
        }
        return 0;
    }
}
