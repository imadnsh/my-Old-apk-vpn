package androidx.fragment.app;

import p000.InterfaceC1269T4;
import p000.InterfaceC9418Oe0;

/* renamed from: androidx.fragment.app.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1821n implements InterfaceC9418Oe0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f21014a;

    public C1821n(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21014a = abstractComponentCallbacksC1822o;
    }

    @Override // p000.InterfaceC9418Oe0
    public final Object apply(Object obj) {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21014a;
        Object obj2 = abstractComponentCallbacksC1822o.mHost;
        return obj2 instanceof InterfaceC1269T4 ? ((InterfaceC1269T4) obj2).getActivityResultRegistry() : abstractComponentCallbacksC1822o.requireActivity().getActivityResultRegistry();
    }
}
