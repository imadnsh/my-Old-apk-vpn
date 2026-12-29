package p000;

import android.view.ViewGroup;

/* renamed from: kv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7566kv extends AbstractC11134ge2 {

    /* renamed from: a */
    public boolean f51235a = false;

    /* renamed from: b */
    public final ViewGroup f51236b;

    public C7566kv(ViewGroup viewGroup) {
        this.f51236b = viewGroup;
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: a */
    public final void mo2961a() {
        Uv2.m7517m0(this.f51236b, false);
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: c */
    public final void mo2963c() {
        Uv2.m7517m0(this.f51236b, true);
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
        Uv2.m7517m0(this.f51236b, false);
        this.f51235a = true;
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: e */
    public final void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
        if (!this.f51235a) {
            Uv2.m7517m0(this.f51236b, false);
        }
        abstractC10481ce2.mo11090B(this);
    }
}
