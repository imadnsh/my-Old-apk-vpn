package p000;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Tc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9684Tc0 extends AbstractC0810M4 {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f14844a;

    public C9684Tc0(AtomicReference atomicReference) {
        this.f14844a = atomicReference;
    }

    @Override // p000.AbstractC0810M4
    /* renamed from: a */
    public final void mo4619a(Object obj) {
        AbstractC0810M4 abstractC0810M4 = (AbstractC0810M4) this.f14844a.get();
        if (abstractC0810M4 == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC0810M4.mo4619a(obj);
    }
}
