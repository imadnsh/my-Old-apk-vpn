package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: XC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1538XC {

    /* renamed from: a */
    public final C0018AG f17524a;

    /* renamed from: b */
    public final C0018AG f17525b;

    /* renamed from: c */
    public final C0018AG f17526c;

    /* renamed from: d */
    public final C0018AG f17527d;

    public C1538XC(C0018AG c0018ag, C0018AG c0018ag2, C0018AG c0018ag3, C0018AG c0018ag4) {
        this.f17524a = c0018ag;
        this.f17525b = c0018ag2;
        this.f17526c = c0018ag3;
        this.f17527d = c0018ag4;
    }

    /* renamed from: a */
    public final boolean m8162a() {
        C0018AG c0018ag = this.f17524a;
        if (c0018ag.f128a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c0018ag.f129b > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return true;
        }
        C0018AG c0018ag2 = this.f17525b;
        if (c0018ag2.f128a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c0018ag2.f129b > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return true;
        }
        C0018AG c0018ag3 = this.f17526c;
        return c0018ag3.f128a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c0018ag3.f129b > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.f17527d.f128a > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: b */
    public final boolean m8163b() {
        C0018AG c0018ag = this.f17525b;
        C0018AG c0018ag2 = this.f17524a;
        return AbstractC10379bz0.m10859k(c0018ag2, c0018ag) && AbstractC10379bz0.m10859k(c0018ag2, this.f17526c) && AbstractC10379bz0.m10859k(c0018ag2, this.f17527d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1538XC)) {
            return false;
        }
        C1538XC c1538xc = (C1538XC) obj;
        return AbstractC10379bz0.m10859k(this.f17524a, c1538xc.f17524a) && AbstractC10379bz0.m10859k(this.f17525b, c1538xc.f17525b) && AbstractC10379bz0.m10859k(this.f17526c, c1538xc.f17526c) && AbstractC10379bz0.m10859k(this.f17527d, c1538xc.f17527d);
    }

    public final int hashCode() {
        return this.f17527d.hashCode() + ((this.f17526c.hashCode() + ((this.f17525b.hashCode() + (this.f17524a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ComputedBorderRadius(topLeft=" + this.f17524a + ", topRight=" + this.f17525b + ", bottomLeft=" + this.f17526c + ", bottomRight=" + this.f17527d + ")";
    }
}
