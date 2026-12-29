package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: KV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0707KV {

    /* renamed from: a */
    public final float f7983a;

    /* renamed from: b */
    public final float f7984b;

    /* renamed from: c */
    public final float f7985c;

    /* renamed from: d */
    public final float f7986d;

    public C0707KV(float f, float f2, float f3, float f4) {
        this.f7983a = f;
        this.f7984b = f2;
        this.f7985c = f3;
        this.f7986d = f4;
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC13145sw0.m34490a("Left must be non-negative");
        }
        if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC13145sw0.m34490a("Top must be non-negative");
        }
        if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            AbstractC13145sw0.m34490a("Right must be non-negative");
        }
        if (f4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        AbstractC13145sw0.m34490a("Bottom must be non-negative");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0707KV)) {
            return false;
        }
        C0707KV c0707kv = (C0707KV) obj;
        return C0432GV.m2636b(this.f7983a, c0707kv.f7983a) && C0432GV.m2636b(this.f7984b, c0707kv.f7984b) && C0432GV.m2636b(this.f7985c, c0707kv.f7985c) && C0432GV.m2636b(this.f7986d, c0707kv.f7986d);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC8432xM.m35716b(this.f7986d, AbstractC8432xM.m35716b(this.f7985c, AbstractC8432xM.m35716b(this.f7984b, Float.hashCode(this.f7983a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) C0432GV.m2637c(this.f7983a)) + ", top=" + ((Object) C0432GV.m2637c(this.f7984b)) + ", end=" + ((Object) C0432GV.m2637c(this.f7985c)) + ", bottom=" + ((Object) C0432GV.m2637c(this.f7986d)) + ", isLayoutDirectionAware=true)";
    }
}
