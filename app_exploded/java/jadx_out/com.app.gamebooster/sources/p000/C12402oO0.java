package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: oO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12402oO0 {

    /* renamed from: b */
    public static final float f53963b;

    /* renamed from: c */
    public static final float f53964c;

    /* renamed from: d */
    public static final float f53965d;

    /* renamed from: a */
    public final float f53966a;

    static {
        m32982a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        m32982a(0.5f);
        f53963b = 0.5f;
        m32982a(-1.0f);
        f53964c = -1.0f;
        m32982a(1.0f);
        f53965d = 1.0f;
    }

    /* renamed from: a */
    public static void m32982a(float f) {
        if ((UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > f || f > 1.0f) && f != -1.0f) {
            AbstractC13308tw0.m34769c("topRatio should be in [0..1] range or -1");
        }
    }

    /* renamed from: b */
    public static String m32983b(float f) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f == f53963b) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f == f53964c) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f == f53965d) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12402oO0) {
            return Float.compare(this.f53966a, ((C12402oO0) obj).f53966a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f53966a);
    }

    public final String toString() {
        return m32983b(this.f53966a);
    }
}
