package p000;

import java.util.ArrayList;

/* renamed from: Eg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8882Eg0 extends AbstractC0677K8 {

    /* renamed from: w */
    public final /* synthetic */ ArrayList f3560w;

    /* renamed from: x */
    public final /* synthetic */ AbstractC8936Fg0 f3561x;

    public C8882Eg0(ArrayList arrayList, AbstractC8936Fg0 abstractC8936Fg0) {
        this.f3560w = arrayList;
        this.f3561x = abstractC8936Fg0;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: n */
    public final void mo1938n(InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "fakeOverride");
        C8673Aj1.m287r(interfaceC7703mt, null);
        this.f3560w.add(interfaceC7703mt);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: x */
    public final void mo1939x(InterfaceC7703mt interfaceC7703mt, InterfaceC7703mt interfaceC7703mt2) {
        AbstractC10379bz0.m10865q(interfaceC7703mt2, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f3561x.f4452b + ": " + interfaceC7703mt + " vs " + interfaceC7703mt2).toString());
    }
}
