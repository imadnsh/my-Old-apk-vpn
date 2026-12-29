package androidx.media;

import android.media.AudioAttributes;
import p000.Dm2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(Dm2 dm2) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f21163a = (AudioAttributes) dm2.m1602g(audioAttributesImplApi26.f21163a, 1);
        audioAttributesImplApi26.f21164b = dm2.m1601f(audioAttributesImplApi26.f21164b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, Dm2 dm2) {
        dm2.getClass();
        dm2.m1606k(audioAttributesImplApi26.f21163a, 1);
        dm2.m1605j(audioAttributesImplApi26.f21164b, 2);
    }
}
