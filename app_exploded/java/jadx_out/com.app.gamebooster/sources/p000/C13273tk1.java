package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: tk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13273tk1 implements InterfaceC12947rk1 {

    /* renamed from: a */
    public final float f57961a;

    /* renamed from: b */
    public final float f57962b;

    /* renamed from: c */
    public final float f57963c;

    /* renamed from: d */
    public final float f57964d;

    public C13273tk1(float f, float f2, float f3, float f4) {
        this.f57961a = f;
        this.f57962b = f2;
        this.f57963c = f3;
        this.f57964d = f4;
        if (!((f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & (f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & (f3 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) || !(f4 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) {
            AbstractC12819qw0.m33730a("Padding must be non-negative");
        }
    }

    /* renamed from: a */
    public final float m34737a(EnumC10270bJ0 enumC10270bJ0) {
        return enumC10270bJ0 == EnumC10270bJ0.f21742a ? this.f57961a : this.f57963c;
    }

    /* renamed from: b */
    public final float m34738b(EnumC10270bJ0 enumC10270bJ0) {
        return enumC10270bJ0 == EnumC10270bJ0.f21742a ? this.f57963c : this.f57961a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C13273tk1)) {
            return false;
        }
        C13273tk1 c13273tk1 = (C13273tk1) obj;
        return C0432GV.m2636b(this.f57961a, c13273tk1.f57961a) && C0432GV.m2636b(this.f57962b, c13273tk1.f57962b) && C0432GV.m2636b(this.f57963c, c13273tk1.f57963c) && C0432GV.m2636b(this.f57964d, c13273tk1.f57964d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f57964d) + AbstractC8432xM.m35716b(this.f57963c, AbstractC8432xM.m35716b(this.f57962b, Float.hashCode(this.f57961a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) C0432GV.m2637c(this.f57961a)) + ", top=" + ((Object) C0432GV.m2637c(this.f57962b)) + ", end=" + ((Object) C0432GV.m2637c(this.f57963c)) + ", bottom=" + ((Object) C0432GV.m2637c(this.f57964d)) + ')';
    }
}
