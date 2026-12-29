package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.Ae */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3301Ae extends AbstractC3308B3 {

    /* renamed from: R */
    private static C3301Ae f28019R;

    /* renamed from: P */
    private String f28020P;

    /* renamed from: Q */
    private final InterfaceC4935c9 f28021Q = C4957dc.m21521o0().mo20265s();

    private C3301Ae() {
        this.f28066H = "outcome";
        this.f28065G = 3;
        this.f28067I = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.f28020P = "";
    }

    /* renamed from: i */
    public static synchronized C3301Ae m17652i() {
        C3301Ae c3301Ae;
        synchronized (C3301Ae.class) {
            try {
                if (f28019R == null) {
                    C3301Ae c3301Ae2 = new C3301Ae();
                    f28019R = c3301Ae2;
                    c3301Ae2.m17784e();
                }
                c3301Ae = f28019R;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3301Ae;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: c */
    public int mo17653c(C3526N5 c3526n5) {
        return this.f28021Q.mo21297a(IronSource.EnumC5137a.REWARDED_VIDEO);
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: d */
    public boolean mo17655d(C3526N5 c3526n5) {
        int m19108c = c3526n5.m19108c();
        return m19108c == EnumC3544O5.f29291b.m19232c() || m19108c == EnumC3544O5.f29203Q.m19232c() || m19108c == EnumC3544O5.f29211R.m19232c() || m19108c == EnumC3544O5.f29219S.m19232c() || m19108c == EnumC3544O5.f29283a0.m19232c() || m19108c == EnumC3544O5.f29292b0.m19232c() || m19108c == EnumC3544O5.f29491y0.m19232c() || m19108c == EnumC3544O5.f29310d0.m19232c() || m19108c == EnumC3544O5.f29164L0.m19232c() || m19108c == EnumC3544O5.f29172M0.m19232c();
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: e */
    public String mo17656e(int i) {
        return (i == 15 || (i >= 300 && i < 400)) ? this.f28020P : "";
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: f */
    public void mo17657f(C3526N5 c3526n5) {
        if (c3526n5.m19108c() == 15 || (c3526n5.m19108c() >= 300 && c3526n5.m19108c() < 400)) {
            this.f28020P = c3526n5.m19107b().optString("placement");
        }
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: j */
    public boolean mo17658j(C3526N5 c3526n5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: d */
    public void mo17654d() {
        AbstractC0804Lz.m4605v(EnumC3544O5.f29259X, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29267Y, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29275Z, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29283a0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29467v0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29108E0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29116F0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29124G0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29132H0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29140I0, this.f28068J);
        AbstractC0804Lz.m4605v(EnumC3544O5.f29148J0, this.f28068J);
    }
}
