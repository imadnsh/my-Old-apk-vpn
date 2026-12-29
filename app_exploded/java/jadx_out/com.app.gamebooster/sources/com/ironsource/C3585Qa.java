package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.C13157t00;
import p000.Ti2;
import p000.WX0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Qa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3585Qa extends AbstractC5121m implements InterfaceC4989f3, InterfaceC3620Sa {

    /* renamed from: b */
    private final C5413x0 f29613b;

    /* renamed from: c */
    private final C3757a3 f29614c;

    /* renamed from: d */
    private final C5235p9 f29615d;

    /* renamed from: e */
    private final WeakReference<InterfaceC3594R2> f29616e;

    /* renamed from: f */
    private C12400oN0 f29617f;

    /* renamed from: g */
    private final InterfaceC3602Ra f29618g;

    public C3585Qa(InterfaceC3594R2 interfaceC3594R2, C5413x0 c5413x0, C3757a3 c3757a3, C5191n3 c5191n3, C5235p9 c5235p9) {
        AbstractC10379bz0.m10865q(interfaceC3594R2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c3757a3, "bannerAdProperties");
        AbstractC10379bz0.m10865q(c5191n3, "bannerViewContainer");
        AbstractC10379bz0.m10865q(c5235p9, "impressionDataListenerHolder");
        this.f29613b = c5413x0;
        this.f29614c = c3757a3;
        this.f29615d = c5235p9;
        this.f29616e = new WeakReference<>(interfaceC3594R2);
        this.f29617f = m19386n();
        this.f29618g = C5111lb.m22262a(C5111lb.f35501a, c5413x0, c5191n3, c5413x0.m24635d(c3757a3.m21759c()), this, m19385m(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final C4929c3 m19382a(C3585Qa c3585Qa, boolean z) {
        return c3585Qa.m19383a(c3585Qa.f29613b, c3585Qa.f29614c, z);
    }

    /* renamed from: m */
    private final InterfaceC4967e3 m19385m() {
        return new WX0(this, 8);
    }

    /* renamed from: n */
    private final C12400oN0 m19386n() {
        String uuid = this.f29614c.m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        String m21759c = this.f29614c.m21759c();
        String enumC5137a = this.f29614c.m21756a().toString();
        AbstractC10379bz0.m10864p(enumC5137a, "toString(...)");
        return new C12400oN0(uuid, m21759c, enumC5137a, null, null, null, C13157t00.f57499a);
    }

    /* renamed from: c */
    public final void m19389c() {
        this.f29618g.mo19490c();
    }

    /* renamed from: d */
    public final void m19390d() {
        this.f29618g.mo19491d();
    }

    @Override // com.ironsource.InterfaceC3620Sa
    /* renamed from: e */
    public void mo19391e(IronSourceError ironSourceError) {
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            C12400oN0 c12400oN0 = this.f29617f;
            String uuid = this.f29614c.m21758b().toString();
            AbstractC10379bz0.m10864p(uuid, "toString(...)");
            interfaceC3594R2.mo19433a(c12400oN0, new C12235nN0(ironSourceError, uuid, this.f29614c.m21759c()));
        }
    }

    /* renamed from: f */
    public final void m19392f() {
        this.f29618g.mo19492f();
    }

    @Override // com.ironsource.InterfaceC4989f3
    /* renamed from: g */
    public /* bridge */ /* synthetic */ Ti2 mo19393g() {
        m19398o();
        return Ti2.f14964a;
    }

    @Override // com.ironsource.InterfaceC4989f3
    /* renamed from: h */
    public /* bridge */ /* synthetic */ Ti2 mo19394h() {
        m19400q();
        return Ti2.f14964a;
    }

    @Override // com.ironsource.InterfaceC3620Sa
    /* renamed from: i */
    public void mo19395i() {
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            interfaceC3594R2.mo19432a(this.f29617f);
        }
    }

    @Override // com.ironsource.InterfaceC4989f3
    /* renamed from: j */
    public /* bridge */ /* synthetic */ Ti2 mo19396j() {
        m19399p();
        return Ti2.f14964a;
    }

    @Override // com.ironsource.InterfaceC3620Sa
    /* renamed from: k */
    public void mo19397k() {
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            interfaceC3594R2.mo19436c(this.f29617f);
        }
    }

    /* renamed from: o */
    public void m19398o() {
        onAdLeftApplication();
    }

    @Override // com.ironsource.InterfaceC3620Sa
    public void onAdClicked() {
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            interfaceC3594R2.mo19437d(this.f29617f);
        }
    }

    @Override // com.ironsource.InterfaceC3620Sa
    public void onAdDisplayed(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29617f = c12400oN0;
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            interfaceC3594R2.mo19435b(this.f29617f);
        }
    }

    @Override // com.ironsource.InterfaceC3620Sa
    public void onAdLeftApplication() {
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            interfaceC3594R2.mo19438e(this.f29617f);
        }
    }

    @Override // com.ironsource.InterfaceC3620Sa
    public void onAdLoaded(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29617f = c12400oN0;
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            interfaceC3594R2.mo19434a(c12400oN0, false);
        }
    }

    /* renamed from: p */
    public void m19399p() {
        mo19397k();
    }

    /* renamed from: q */
    public void m19400q() {
        mo19395i();
    }

    /* renamed from: a */
    private final C4929c3 m19383a(C5413x0 c5413x0, C3757a3 c3757a3, boolean z) {
        IronLog.INTERNAL.verbose();
        return new C4929c3(c5413x0, C4948d3.f34824A.m21360a(c3757a3, m22384l().mo18648a(), z), this, this.f29615d);
    }

    /* renamed from: b */
    public final void m19388b() {
        this.f29618g.mo19489b();
    }

    @Override // com.ironsource.InterfaceC3620Sa
    /* renamed from: a */
    public void mo19387a(IronSourceError ironSourceError) {
        InterfaceC3594R2 interfaceC3594R2 = this.f29616e.get();
        if (interfaceC3594R2 != null) {
            String uuid = this.f29614c.m21758b().toString();
            AbstractC10379bz0.m10864p(uuid, "toString(...)");
            interfaceC3594R2.mo19431a(new C12235nN0(ironSourceError, uuid, this.f29614c.m21759c()));
        }
    }

    @Override // com.ironsource.InterfaceC3592R0
    /* renamed from: e */
    public void mo19316e() {
        onAdClicked();
    }
}
