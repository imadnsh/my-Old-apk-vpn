package p000;

import androidx.media3.common.Format;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public interface UG1 {
    /* renamed from: a */
    static boolean m7297a(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    /* renamed from: c */
    static int m7298c(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    /* renamed from: e */
    int mo2423e(Format format);

    String getName();

    /* renamed from: i */
    int mo3664i();
}
