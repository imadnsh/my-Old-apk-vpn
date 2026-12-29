package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.O1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3540O1 extends AbstractC3308B3 {
    public C3540O1() {
        this.f28066H = "outcome";
        this.f28065G = 4;
        this.f28067I = IronSourceConstants.APP_EVENT_TYPE;
        m17784e();
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: c */
    public int mo17653c(C3526N5 c3526n5) {
        return 1;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: d */
    public void mo17654d() {
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: e */
    public String mo17656e(int i) {
        return "";
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: f */
    public void mo17657f(C3526N5 c3526n5) {
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: h */
    public boolean mo17788h(C3526N5 c3526n5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: j */
    public boolean mo17658j(C3526N5 c3526n5) {
        return false;
    }

    @Override // com.ironsource.AbstractC3308B3
    /* renamed from: d */
    public boolean mo17655d(C3526N5 c3526n5) {
        AbstractC10379bz0.m10865q(c3526n5, "event");
        int m19108c = c3526n5.m19108c();
        return m19108c == EnumC3544O5.f29291b.m19232c() || m19108c == EnumC3544O5.f29203Q.m19232c() || m19108c == EnumC3544O5.f29211R.m19232c() || m19108c == EnumC3544O5.f29219S.m19232c();
    }
}
