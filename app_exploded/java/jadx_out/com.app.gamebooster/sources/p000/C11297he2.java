package p000;

import java.util.ArrayList;

/* renamed from: he2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11297he2 extends AbstractC11134ge2 {

    /* renamed from: a */
    public final /* synthetic */ C1969bi f46426a;

    /* renamed from: b */
    public final /* synthetic */ ViewTreeObserverOnPreDrawListenerC11460ie2 f46427b;

    public C11297he2(ViewTreeObserverOnPreDrawListenerC11460ie2 viewTreeObserverOnPreDrawListenerC11460ie2, C1969bi c1969bi) {
        this.f46427b = viewTreeObserverOnPreDrawListenerC11460ie2;
        this.f46426a = c1969bi;
    }

    @Override // p000.AbstractC11134ge2, p000.InterfaceC10155ae2
    /* renamed from: e */
    public final void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
        ((ArrayList) this.f46426a.get(this.f46427b.f47225b)).remove(abstractC10481ce2);
        abstractC10481ce2.mo11090B(this);
    }
}
