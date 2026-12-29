package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: tD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13197tD1 extends OW1 {

    /* renamed from: e */
    public final Function1 f57625e;

    /* renamed from: f */
    public int f57626f;

    public C13197tD1(long j, TW1 tw1, Function1 function1) {
        super(j, tw1);
        this.f57625e = function1;
        this.f57626f = 1;
    }

    @Override // p000.OW1
    /* renamed from: c */
    public final void mo3866c() {
        if (this.f10927c) {
            return;
        }
        mo3868l();
        this.f10927c = true;
        synchronized (VW1.f16303c) {
            m5224o();
        }
    }

    @Override // p000.OW1
    /* renamed from: e */
    public final Function1 mo5217e() {
        return this.f57625e;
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
        this.f57626f++;
    }

    @Override // p000.OW1
    /* renamed from: l */
    public final void mo3868l() {
        int i = this.f57626f - 1;
        this.f57626f = i;
        if (i == 0) {
            m5214a();
        }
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
        VW1.m7643c(this);
        return new C12853r71(this.f10926b, this.f10925a, VW1.m7651k(function1, this.f57625e, true), this);
    }
}
