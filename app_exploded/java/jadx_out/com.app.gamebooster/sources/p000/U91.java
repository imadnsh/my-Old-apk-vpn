package p000;

import android.media.AudioAttributes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class U91 {
    /* renamed from: a */
    public static AudioAttributes m7283a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    /* renamed from: b */
    public static AudioAttributes.Builder m7284b() {
        return new AudioAttributes.Builder();
    }

    /* renamed from: c */
    public static AudioAttributes.Builder m7285c(AudioAttributes.Builder builder, int i) {
        return builder.setContentType(i);
    }

    /* renamed from: d */
    public static AudioAttributes.Builder m7286d(AudioAttributes.Builder builder, int i) {
        return builder.setUsage(i);
    }
}
