package com.ironsource;

import com.ironsource.AbstractC3308B3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.Z9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3745Z9 extends AbstractC3308B3 {

    /* renamed from: R */
    private static C3745Z9 f30335R;

    /* renamed from: P */
    private String f30336P;

    /* renamed from: Q */
    private final InterfaceC4935c9 f30337Q = C4957dc.m21521o0().mo20265s();

    private C3745Z9() {
        this.f28066H = "ironbeast";
        this.f28065G = 2;
        this.f28067I = IronSourceConstants.INTERSTITIAL_EVENT_TYPE;
        this.f30336P = "";
    }

    /* renamed from: i */
    public static synchronized C3745Z9 m20353i() {
        C3745Z9 c3745z9;
        synchronized (C3745Z9.class) {
            try {
                if (f30335R == null) {
                    C3745Z9 c3745z92 = new C3745Z9();
                    f30335R = c3745z92;
                    c3745z92.m17784e();
                }
                c3745z9 = f30335R;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3745z9;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: c */
    public int mo17653c(C3526N5 c3526n5) {
        int m17785f = m17785f(c3526n5.m19108c());
        return m17785f == AbstractC3308B3.e.BANNER.m17794b() ? this.f30337Q.mo21297a(IronSource.EnumC5137a.BANNER) : m17785f == AbstractC3308B3.e.NATIVE_AD.m17794b() ? this.f30337Q.mo21297a(IronSource.EnumC5137a.NATIVE_AD) : this.f30337Q.mo21297a(IronSource.EnumC5137a.INTERSTITIAL);
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: d */
    public boolean mo17655d(C3526N5 c3526n5) {
        int m19108c = c3526n5.m19108c();
        return m19108c == EnumC3544O5.f29365j1.m19232c() || m19108c == EnumC3544O5.f29374k1.m19232c() || m19108c == EnumC3544O5.f29109E1.m19232c() || m19108c == EnumC3544O5.f29173M1.m19232c() || m19108c == EnumC3544O5.f29165L1.m19232c() || m19108c == EnumC3544O5.f29375k2.m19232c() || m19108c == EnumC3544O5.f29262X2.m19232c() || m19108c == EnumC3544O5.f29254W2.m19232c() || m19108c == EnumC3544O5.f29358i3.m19232c() || m19108c == EnumC3544O5.f29385l3.m19232c() || m19108c == EnumC3544O5.f29087B3.m19232c() || m19108c == EnumC3544O5.f29079A3.m19232c();
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: e */
    public String mo17656e(int i) {
        return this.f30336P;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: f */
    public void mo17657f(C3526N5 c3526n5) {
        this.f30336P = c3526n5.m19107b().optString("placement");
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: j */
    public boolean mo17658j(C3526N5 c3526n5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: d */
    public void mo17654d() {
        AbstractC0804Lz.m4605v(EnumC3544O5.f29338g1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29347h1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29356i1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29365j1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29085B1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29157K1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29141I1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29149J1, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29330f2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29078A2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29393m2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29150J2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29118F2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29339g2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29402n2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29348h2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29166L2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29411o2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29174M2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29357i2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29420p2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29375k2, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29340g3, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29446s3, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29349h3, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29358i3, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29470v3, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29385l3, this.f28068J);
    }
}
