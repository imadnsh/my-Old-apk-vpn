package io.sentry.android.core;

import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.Iterator;
import p000.XN0;

/* renamed from: io.sentry.android.core.H */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6904H implements DefaultLifecycleObserver {

    /* renamed from: a */
    public final C6902G f47709a = new C6902G(this, 0);

    /* renamed from: b */
    public final /* synthetic */ C6906I f47710b;

    public C6904H(C6906I c6906i) {
        this.f47710b = c6906i;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(XN0 xn0) {
        this.f47710b.f47718d = Boolean.FALSE;
        Iterator it = this.f47709a.iterator();
        while (it.hasNext()) {
            ((InterfaceC6900F) it.next()).mo30707e();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(XN0 xn0) {
        this.f47710b.f47718d = Boolean.TRUE;
        Iterator it = this.f47709a.iterator();
        while (it.hasNext()) {
            ((InterfaceC6900F) it.next()).mo30708g();
        }
    }
}
