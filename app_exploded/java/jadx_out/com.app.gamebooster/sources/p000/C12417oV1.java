package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: oV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12417oV1 {

    /* renamed from: a */
    public final long f54032a;

    public /* synthetic */ C12417oV1(long j) {
        this.f54032a = j;
    }

    /* renamed from: a */
    public static final boolean m33002a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: b */
    public static final float m33003b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: c */
    public static final float m33004c(long j) {
        return Math.min(Float.intBitsToFloat((int) ((j >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j & 2147483647L)));
    }

    /* renamed from: d */
    public static final float m33005d(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: e */
    public static final boolean m33006e(long j) {
        return (j == 9205357640488583168L) | (Float.intBitsToFloat((int) (j >> 32)) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) | (Float.intBitsToFloat((int) (j & 4294967295L)) <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: f */
    public static String m33007f(long j) {
        if (j == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + Uv2.m7529s0(Float.intBitsToFloat((int) (j >> 32))) + ", " + Uv2.m7529s0(Float.intBitsToFloat((int) (j & 4294967295L))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12417oV1) {
            return this.f54032a == ((C12417oV1) obj).f54032a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f54032a);
    }

    public final String toString() {
        return m33007f(this.f54032a);
    }
}
