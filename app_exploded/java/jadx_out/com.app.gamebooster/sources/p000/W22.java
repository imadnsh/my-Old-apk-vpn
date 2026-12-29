package p000;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W22 {

    /* renamed from: c */
    public static final W22 f16678c = new W22(C1848C.TIME_UNSET, false);

    /* renamed from: a */
    public boolean f16679a;

    /* renamed from: b */
    public long f16680b;

    public W22(long j, boolean z) {
        this.f16680b = j;
        this.f16679a = z;
    }

    /* renamed from: a */
    public long m7821a() {
        if (this.f16679a) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.f16680b - System.nanoTime());
    }
}
