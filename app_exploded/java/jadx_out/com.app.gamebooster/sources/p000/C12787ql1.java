package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: ql1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12787ql1 implements InterfaceC8113sd {

    /* renamed from: a */
    public final int f55748a;

    /* renamed from: b */
    public final int f55749b;

    /* renamed from: c */
    public final long f55750c;

    /* renamed from: d */
    public final F82 f55751d;

    /* renamed from: e */
    public final C8737Bo1 f55752e;

    /* renamed from: f */
    public final C12892rO0 f55753f;

    /* renamed from: g */
    public final int f55754g;

    /* renamed from: h */
    public final int f55755h;

    /* renamed from: i */
    public final C12205n92 f55756i;

    public C12787ql1(int i, int i2, long j, F82 f82, C8737Bo1 c8737Bo1, C12892rO0 c12892rO0, int i3, int i4, C12205n92 c12205n92) {
        this.f55748a = i;
        this.f55749b = i2;
        this.f55750c = j;
        this.f55751d = f82;
        this.f55752e = c8737Bo1;
        this.f55753f = c12892rO0;
        this.f55754g = i3;
        this.f55755h = i4;
        this.f55756i = c12205n92;
        if (M92.m4647a(j, M92.f9203c) || M92.m4649c(j) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        AbstractC13308tw0.m34769c("lineHeight can't be negative (" + M92.m4649c(j) + ')');
    }

    /* renamed from: a */
    public final C12787ql1 m33681a(C12787ql1 c12787ql1) {
        return c12787ql1 == null ? this : AbstractC12950rl1.m33956a(this, c12787ql1.f55748a, c12787ql1.f55749b, c12787ql1.f55750c, c12787ql1.f55751d, c12787ql1.f55752e, c12787ql1.f55753f, c12787ql1.f55754g, c12787ql1.f55755h, c12787ql1.f55756i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12787ql1)) {
            return false;
        }
        C12787ql1 c12787ql1 = (C12787ql1) obj;
        return this.f55748a == c12787ql1.f55748a && this.f55749b == c12787ql1.f55749b && M92.m4647a(this.f55750c, c12787ql1.f55750c) && AbstractC10379bz0.m10859k(this.f55751d, c12787ql1.f55751d) && AbstractC10379bz0.m10859k(this.f55752e, c12787ql1.f55752e) && AbstractC10379bz0.m10859k(this.f55753f, c12787ql1.f55753f) && this.f55754g == c12787ql1.f55754g && this.f55755h == c12787ql1.f55755h && AbstractC10379bz0.m10859k(this.f55756i, c12787ql1.f55756i);
    }

    public final int hashCode() {
        int m2519a = GD0.m2519a(this.f55749b, Integer.hashCode(this.f55748a) * 31, 31);
        N92[] n92Arr = M92.f9202b;
        int m4799f = AbstractC9327Mm1.m4799f(m2519a, 31, this.f55750c);
        F82 f82 = this.f55751d;
        int hashCode = (m4799f + (f82 != null ? f82.hashCode() : 0)) * 31;
        C8737Bo1 c8737Bo1 = this.f55752e;
        int hashCode2 = (hashCode + (c8737Bo1 != null ? c8737Bo1.hashCode() : 0)) * 31;
        C12892rO0 c12892rO0 = this.f55753f;
        int m2519a2 = GD0.m2519a(this.f55755h, GD0.m2519a(this.f55754g, (hashCode2 + (c12892rO0 != null ? c12892rO0.hashCode() : 0)) * 31, 31), 31);
        C12205n92 c12205n92 = this.f55756i;
        return m2519a2 + (c12205n92 != null ? c12205n92.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) J62.m3742a(this.f55748a)) + ", textDirection=" + ((Object) C14157z72.m36284a(this.f55749b)) + ", lineHeight=" + ((Object) M92.m4651e(this.f55750c)) + ", textIndent=" + this.f55751d + ", platformStyle=" + this.f55752e + ", lineHeightStyle=" + this.f55753f + ", lineBreak=" + ((Object) C12074mO0.m32475a(this.f55754g)) + ", hyphens=" + ((Object) C9108Il0.m3662a(this.f55755h)) + ", textMotion=" + this.f55756i + ')';
    }
}
