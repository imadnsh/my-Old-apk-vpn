package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Xm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9921Xm1 implements InterfaceC0216DG {

    /* renamed from: a */
    public final float f17988a;

    public C9921Xm1(float f) {
        this.f17988a = f;
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f > 100.0f) {
            AbstractC13634vw0.m35244a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p000.InterfaceC0216DG
    /* renamed from: a */
    public final float mo1483a(long j, InterfaceC2015cR interfaceC2015cR) {
        return (this.f17988a / 100.0f) * C12417oV1.m33004c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9921Xm1) && Float.compare(this.f17988a, ((C9921Xm1) obj).f17988a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f17988a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f17988a + "%)";
    }
}
