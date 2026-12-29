package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: Cj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8781Cj1 {

    /* renamed from: a */
    public final long f2173a;

    /* renamed from: b */
    public final C13273tk1 f2174b;

    public C8781Cj1() {
        long m36029f = AbstractC14007yB2.m36029f(4284900966L);
        C13273tk1 m2928b = H02.m2928b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3);
        this.f2173a = m36029f;
        this.f2174b = m2928b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C8781Cj1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        C8781Cj1 c8781Cj1 = (C8781Cj1) obj;
        return C8604zz.m36409c(this.f2173a, c8781Cj1.f2173a) && AbstractC10379bz0.m10859k(this.f2174b, c8781Cj1.f2174b);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return this.f2174b.hashCode() + (Long.hashCode(this.f2173a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        GD0.m2536r(this.f2173a, ", drawPadding=", sb);
        sb.append(this.f2174b);
        sb.append(')');
        return sb.toString();
    }
}
