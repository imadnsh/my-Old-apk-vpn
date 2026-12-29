package androidx.media;

import p000.Dm2;
import p000.Fm2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(Dm2 dm2) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        Fm2 fm2 = audioAttributesCompat.f21162a;
        if (dm2.mo1600e(1)) {
            fm2 = dm2.m1603h();
        }
        audioAttributesCompat.f21162a = (AudioAttributesImpl) fm2;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, Dm2 dm2) {
        dm2.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f21162a;
        dm2.mo1604i(1);
        dm2.m1607l(audioAttributesImpl);
    }
}
