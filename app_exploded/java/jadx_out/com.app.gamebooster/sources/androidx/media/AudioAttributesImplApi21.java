package androidx.media;

import android.media.AudioAttributes;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f21163a;

    /* renamed from: b */
    public int f21164b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f21163a.equals(((AudioAttributesImplApi21) obj).f21163a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f21163a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f21163a;
    }
}
