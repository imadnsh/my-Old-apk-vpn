package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Is1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9123Is1 {

    /* renamed from: d */
    public static final C9123Is1 f6665d = new C9123Is1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, new C1986bz(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));

    /* renamed from: a */
    public final float f6666a;

    /* renamed from: b */
    public final C1986bz f6667b;

    /* renamed from: c */
    public final int f6668c;

    public C9123Is1(float f, int i, C1986bz c1986bz) {
        this.f6666a = f;
        this.f6667b = c1986bz;
        this.f6668c = i;
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9123Is1)) {
            return false;
        }
        C9123Is1 c9123Is1 = (C9123Is1) obj;
        return this.f6666a == c9123Is1.f6666a && AbstractC10379bz0.m10859k(this.f6667b, c9123Is1.f6667b) && this.f6668c == c9123Is1.f6668c;
    }

    public final int hashCode() {
        return ((this.f6667b.hashCode() + (Float.hashCode(this.f6666a) * 31)) * 31) + this.f6668c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.f6666a);
        sb.append(", range=");
        sb.append(this.f6667b);
        sb.append(", steps=");
        return AbstractC8323vk.m35204o(sb, this.f6668c, ')');
    }
}
