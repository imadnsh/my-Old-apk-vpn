package androidx.fragment.app;

import android.os.Bundle;
import p000.AbstractC12937rh0;
import p000.AbstractC9900Xc0;

/* renamed from: androidx.fragment.app.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1818k extends AbstractC9900Xc0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f21011a;

    public C1818k(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21011a = abstractComponentCallbacksC1822o;
    }

    @Override // p000.AbstractC9900Xc0
    /* renamed from: a */
    public final void mo7687a() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21011a;
        abstractComponentCallbacksC1822o.mSavedStateRegistryController.f4170a.m2559c();
        AbstractC12937rh0.m33926t(abstractComponentCallbacksC1822o);
        Bundle bundle = abstractComponentCallbacksC1822o.mSavedFragmentState;
        abstractComponentCallbacksC1822o.mSavedStateRegistryController.m2255a(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
