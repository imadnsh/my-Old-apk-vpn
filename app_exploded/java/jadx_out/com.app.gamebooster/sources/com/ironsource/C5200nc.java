package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.A91;
import p000.AbstractC10379bz0;
import p000.C12400oN0;
import p000.C13157t00;

@InterfaceC3460Jb
/* renamed from: com.ironsource.nc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5200nc extends AbstractC5121m implements InterfaceC3317Bc, InterfaceC3628T0, InterfaceC3413H0 {

    /* renamed from: b */
    private final InterfaceC5257qc f36742b;

    /* renamed from: c */
    private final C5413x0 f36743c;

    /* renamed from: d */
    private final C5425xc f36744d;

    /* renamed from: e */
    private C5461zc f36745e;

    /* renamed from: f */
    private C12400oN0 f36746f;

    public C5200nc(InterfaceC5257qc interfaceC5257qc, C5413x0 c5413x0, C5425xc c5425xc) {
        AbstractC10379bz0.m10865q(interfaceC5257qc, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5425xc, "nativeAdProperties");
        this.f36742b = interfaceC5257qc;
        this.f36743c = c5413x0;
        this.f36744d = c5425xc;
        this.f36746f = m23147m();
    }

    /* renamed from: m */
    private final C12400oN0 m23147m() {
        String uuid = this.f36744d.m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        String m21759c = this.f36744d.m21759c();
        String enumC5137a = this.f36744d.m21756a().toString();
        AbstractC10379bz0.m10864p(enumC5137a, "toString(...)");
        return new C12400oN0(uuid, m21759c, enumC5137a, null, null, null, C13157t00.f57499a);
    }

    /* renamed from: a */
    public final void m23148a(C5093kc c5093kc) {
        AbstractC10379bz0.m10865q(c5093kc, "nativeAdBinder");
        C5461zc c5461zc = this.f36745e;
        if (c5461zc != null) {
            c5461zc.m24709a(new C5295sc(c5093kc), this);
        } else {
            AbstractC10379bz0.m10851d0("nativeAdUnit");
            throw null;
        }
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: b */
    public void mo19654b(IronSourceError ironSourceError) {
        this.f36742b.onNativeAdLoadFailed(ironSourceError);
    }

    @Override // com.ironsource.InterfaceC3413H0
    /* renamed from: c */
    public void mo18501c(IronSourceError ironSourceError) {
        throw new A91("An operation is not implemented: Not yet implemented");
    }

    @Override // com.ironsource.InterfaceC3592R0
    /* renamed from: e */
    public void mo19316e() {
        this.f36742b.mo23468b(this.f36746f);
    }

    /* renamed from: n */
    public final void m23149n() {
        this.f36746f = m23147m();
        C5461zc c5461zc = this.f36745e;
        if (c5461zc != null) {
            c5461zc.m24711a(true);
        } else {
            AbstractC10379bz0.m10851d0("nativeAdUnit");
            throw null;
        }
    }

    /* renamed from: o */
    public final void m23150o() {
        C5461zc m23146a = m23146a(this.f36743c, this.f36744d);
        this.f36745e = m23146a;
        if (m23146a != null) {
            m23146a.m24710a((InterfaceC3628T0) this);
        } else {
            AbstractC10379bz0.m10851d0("nativeAdUnit");
            throw null;
        }
    }

    /* renamed from: a */
    private final C5461zc m23146a(C5413x0 c5413x0, C5425xc c5425xc) {
        IronLog.INTERNAL.verbose();
        return new C5461zc(c5413x0, C3299Ac.f28007z.m17631a(c5425xc, m22384l().mo18648a()), this);
    }

    @Override // com.ironsource.InterfaceC3628T0
    /* renamed from: a */
    public void mo19652a(C3323C0 c3323c0) {
        AbstractC10379bz0.m10865q(c3323c0, "adUnitCallback");
        C12400oN0 m17872c = c3323c0.m17872c();
        if (m17872c != null) {
            this.f36746f = m17872c;
            this.f36742b.mo23467a(m17872c);
        }
    }

    @Override // com.ironsource.InterfaceC3413H0
    /* renamed from: a */
    public void mo18500a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        throw new A91("An operation is not implemented: Not yet implemented");
    }
}
