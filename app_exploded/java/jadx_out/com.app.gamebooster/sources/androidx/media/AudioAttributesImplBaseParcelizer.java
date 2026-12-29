package androidx.media;

import p000.Dm2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(Dm2 dm2) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f21165a = dm2.m1601f(audioAttributesImplBase.f21165a, 1);
        audioAttributesImplBase.f21166b = dm2.m1601f(audioAttributesImplBase.f21166b, 2);
        audioAttributesImplBase.f21167c = dm2.m1601f(audioAttributesImplBase.f21167c, 3);
        audioAttributesImplBase.f21168d = dm2.m1601f(audioAttributesImplBase.f21168d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, Dm2 dm2) {
        dm2.getClass();
        dm2.m1605j(audioAttributesImplBase.f21165a, 1);
        dm2.m1605j(audioAttributesImplBase.f21166b, 2);
        dm2.m1605j(audioAttributesImplBase.f21167c, 3);
        dm2.m1605j(audioAttributesImplBase.f21168d, 4);
    }
}
