package p000;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: h02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11200h02 extends AbstractC1990c2 {

    /* renamed from: a */
    public final AtomicReference f45987a = new AtomicReference(null);

    @Override // p000.AbstractC1990c2
    /* renamed from: a */
    public final boolean mo10938a(AbstractC1926b2 abstractC1926b2) {
        AtomicReference atomicReference = this.f45987a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC8978Ga2.f5099f);
        return true;
    }

    @Override // p000.AbstractC1990c2
    /* renamed from: b */
    public final InterfaceC8489yF[] mo10939b(AbstractC1926b2 abstractC1926b2) {
        this.f45987a.set(null);
        return AbstractC1676ZI.f19136a;
    }
}
