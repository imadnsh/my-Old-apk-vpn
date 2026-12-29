package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: se2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13093se2 extends OW1 {

    /* renamed from: e */
    public final OW1 f57118e;

    /* renamed from: f */
    public final boolean f57119f;

    /* renamed from: g */
    public final boolean f57120g;

    /* renamed from: h */
    public Function1 f57121h;

    /* renamed from: i */
    public final long f57122i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13093se2(OW1 ow1, Function1 function1, boolean z, boolean z2) {
        super(0L, TW1.f14744e);
        Function1 mo5217e;
        NL1 nl1 = VW1.f16301a;
        this.f57118e = ow1;
        this.f57119f = z;
        this.f57120g = z2;
        this.f57121h = VW1.m7651k(function1, (ow1 == null || (mo5217e = ow1.mo5217e()) == null) ? VW1.f16310j.f14362e : mo5217e, z);
        this.f57122i = AbstractC1609YI.m8525g();
    }

    @Override // p000.OW1
    /* renamed from: c */
    public final void mo3866c() {
        OW1 ow1;
        this.f10927c = true;
        if (!this.f57120g || (ow1 = this.f57118e) == null) {
            return;
        }
        ow1.mo3866c();
    }

    @Override // p000.OW1
    /* renamed from: d */
    public final TW1 mo5216d() {
        return m34286v().mo5216d();
    }

    @Override // p000.OW1
    /* renamed from: e */
    public final Function1 mo5217e() {
        return this.f57121h;
    }

    @Override // p000.OW1
    /* renamed from: f */
    public final boolean mo5218f() {
        return m34286v().mo5218f();
    }

    @Override // p000.OW1
    /* renamed from: g */
    public final long mo5219g() {
        return m34286v().mo5219g();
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
        m34286v().mo3869m();
    }

    @Override // p000.OW1
    /* renamed from: n */
    public final void mo5223n(InterfaceC12507p02 interfaceC12507p02) {
        m34286v().mo5223n(interfaceC12507p02);
    }

    @Override // p000.OW1
    /* renamed from: u */
    public final OW1 mo3870u(Function1 function1) {
        Function1 m7651k = VW1.m7651k(function1, this.f57121h, true);
        return !this.f57119f ? VW1.m7647g(m34286v().mo3870u(null), m7651k, true) : m34286v().mo3870u(m7651k);
    }

    /* renamed from: v */
    public final OW1 m34286v() {
        OW1 ow1 = this.f57118e;
        return ow1 == null ? VW1.f16310j : ow1;
    }
}
