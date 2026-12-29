package androidx.media;

import android.media.AudioAttributes;
import p000.Dm2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(Dm2 dm2) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f21163a = (AudioAttributes) dm2.m1602g(audioAttributesImplApi21.f21163a, 1);
        audioAttributesImplApi21.f21164b = dm2.m1601f(audioAttributesImplApi21.f21164b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, Dm2 dm2) {
        dm2.getClass();
        dm2.m1606k(audioAttributesImplApi21.f21163a, 1);
        dm2.m1605j(audioAttributesImplApi21.f21164b, 2);
    }
}
