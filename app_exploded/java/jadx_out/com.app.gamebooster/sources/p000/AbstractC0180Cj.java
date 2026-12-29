package p000;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: Cj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0180Cj {
    /* renamed from: a */
    public static C0310Ej m1374a(AudioManager audioManager, AudioAttributes audioAttributes) {
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(audioAttributes.getAudioAttributesV21().audioAttributes);
        HashMap hashMap = new HashMap();
        hashMap.put(2, new HashSet(Uv2.m7512k(12)));
        for (int i = 0; i < directProfilesForAttributes.size(); i++) {
            AudioProfile m30230e = AbstractC6740i8.m30230e(directProfilesForAttributes.get(i));
            encapsulationType = m30230e.getEncapsulationType();
            if (encapsulationType != 1) {
                format = m30230e.getFormat();
                if (Util.isEncodingLinearPcm(format) || C0310Ej.f3608e.containsKey(Integer.valueOf(format))) {
                    if (hashMap.containsKey(Integer.valueOf(format))) {
                        Set set = (Set) Assertions.checkNotNull((Set) hashMap.get(Integer.valueOf(format)));
                        channelMasks2 = m30230e.getChannelMasks();
                        set.addAll(Uv2.m7512k(channelMasks2));
                    } else {
                        Integer valueOf = Integer.valueOf(format);
                        channelMasks = m30230e.getChannelMasks();
                        hashMap.put(valueOf, new HashSet(Uv2.m7512k(channelMasks)));
                    }
                }
            }
        }
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (Map.Entry entry : hashMap.entrySet()) {
            m32841n.m29208a(new C0246Dj(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
        }
        return new C0310Ej(m32841n.m31341g());
    }

    /* renamed from: b */
    public static C0650Jj m1375b(AudioManager audioManager, AudioAttributes audioAttributes) {
        List audioDevicesForAttributes;
        try {
            audioDevicesForAttributes = ((AudioManager) Assertions.checkNotNull(audioManager)).getAudioDevicesForAttributes(audioAttributes.getAudioAttributesV21().audioAttributes);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new C0650Jj((AudioDeviceInfo) audioDevicesForAttributes.get(0));
        } catch (RuntimeException unused) {
            return null;
        }
    }
}
