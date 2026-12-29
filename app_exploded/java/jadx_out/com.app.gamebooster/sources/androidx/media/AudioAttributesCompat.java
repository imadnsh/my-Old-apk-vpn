package androidx.media;

import android.util.SparseIntArray;
import p000.Fm2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class AudioAttributesCompat implements Fm2 {

    /* renamed from: b */
    public static final /* synthetic */ int f21161b = 0;

    /* renamed from: a */
    public AudioAttributesImpl f21162a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f21162a;
        return audioAttributesImpl == null ? audioAttributesCompat.f21162a == null : audioAttributesImpl.equals(audioAttributesCompat.f21162a);
    }

    public final int hashCode() {
        return this.f21162a.hashCode();
    }

    public final String toString() {
        return this.f21162a.toString();
    }
}
