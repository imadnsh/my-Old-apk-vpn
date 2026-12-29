package p000;

import com.vungle.ads.internal.protos.Sdk;

/* renamed from: MN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0830MN extends AbstractC11039g11 implements InterfaceC0499HW {

    /* renamed from: a */
    public final InterfaceC9672Sx0 f9301a;

    /* renamed from: b */
    public boolean f9302b;

    /* renamed from: c */
    public boolean f9303c;

    /* renamed from: d */
    public boolean f9304d;

    public C0830MN(InterfaceC9672Sx0 interfaceC9672Sx0) {
        this.f9301a = interfaceC9672Sx0;
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        c13697wJ0.m35344a();
        C8333vu c8333vu = c13697wJ0.f59631a;
        if (this.f9302b) {
            InterfaceC0562IW.m3585l(c13697wJ0, C8604zz.m36408b(0.3f, C8604zz.f62149b), c8333vu.mo3592b(), Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        } else if (this.f9303c || this.f9304d) {
            InterfaceC0562IW.m3585l(c13697wJ0, C8604zz.m36408b(0.1f, C8604zz.f62149b), c8333vu.mo3592b(), Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C0763LN(this, null), 3);
    }
}
