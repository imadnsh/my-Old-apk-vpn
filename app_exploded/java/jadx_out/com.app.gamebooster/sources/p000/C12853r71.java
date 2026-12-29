package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: r71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12853r71 extends OW1 {

    /* renamed from: e */
    public final Function1 f55968e;

    /* renamed from: f */
    public final OW1 f55969f;

    public C12853r71(long j, TW1 tw1, Function1 function1, OW1 ow1) {
        super(j, tw1);
        this.f55968e = function1;
        this.f55969f = ow1;
        ow1.mo3867k();
    }

    @Override // p000.OW1
    /* renamed from: c */
    public final void mo3866c() {
        OW1 ow1 = this.f55969f;
        if (this.f10927c) {
            return;
        }
        if (this.f10926b != ow1.mo5219g()) {
            m5214a();
        }
        ow1.mo3868l();
        this.f10927c = true;
        synchronized (VW1.f16303c) {
            m5224o();
        }
    }

    @Override // p000.OW1
    /* renamed from: e */
    public final Function1 mo5217e() {
        return this.f55968e;
    }

    @Override // p000.OW1
    /* renamed from: f */
    public final boolean mo5218f() {
        return true;
    }

    @Override // p000.OW1
    /* renamed from: i */
    public final Function1 mo5221i() {
        return null;
    }

    @Override // p000.OW1
    /* renamed from: k */
    public final void mo3867k() {
        AbstractC12602pe0.m33356c0();
        throw null;
    }

    @Override // p000.OW1
    /* renamed from: l */
    public final void mo3868l() {
        AbstractC12602pe0.m33356c0();
        throw null;
    }

    @Override // p000.OW1
    /* renamed from: m */
    public final void mo3869m() {
    }

    @Override // p000.OW1
    /* renamed from: n */
    public final void mo5223n(InterfaceC12507p02 interfaceC12507p02) {
        NL1 nl1 = VW1.f16301a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p000.OW1
    /* renamed from: u */
    public final OW1 mo3870u(Function1 function1) {
        return new C12853r71(this.f10926b, this.f10925a, VW1.m7651k(function1, this.f55968e, true), this.f55969f);
    }
}
