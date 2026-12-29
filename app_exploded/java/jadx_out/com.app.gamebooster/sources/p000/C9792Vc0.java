package p000;

import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Vc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9792Vc0 extends AbstractC9900Xc0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC9418Oe0 f16366a;

    /* renamed from: b */
    public final /* synthetic */ AtomicReference f16367b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0397G4 f16368c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC0268E4 f16369d;

    /* renamed from: e */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f16370e;

    public C9792Vc0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, InterfaceC9418Oe0 interfaceC9418Oe0, AtomicReference atomicReference, AbstractC0397G4 abstractC0397G4, InterfaceC0268E4 interfaceC0268E4) {
        this.f16370e = abstractComponentCallbacksC1822o;
        this.f16366a = interfaceC9418Oe0;
        this.f16367b = atomicReference;
        this.f16368c = abstractC0397G4;
        this.f16369d = interfaceC0268E4;
    }

    @Override // p000.AbstractC9900Xc0
    /* renamed from: a */
    public final void mo7687a() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f16370e;
        this.f16367b.set(((AbstractC1206S4) this.f16366a.apply(null)).m6636d(abstractComponentCallbacksC1822o.generateActivityResultKey(), abstractComponentCallbacksC1822o, this.f16368c, this.f16369d));
    }
}
