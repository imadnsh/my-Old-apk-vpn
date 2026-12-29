package androidx.fragment.app;

/* renamed from: androidx.fragment.app.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC1817j implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f21010a;

    public /* synthetic */ RunnableC1817j(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21010a = abstractComponentCallbacksC1822o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21010a;
        C1804C c1804c = abstractComponentCallbacksC1822o.mViewLifecycleOwner;
        c1804c.f20945f.m2255a(abstractComponentCallbacksC1822o.mSavedViewRegistryState);
        abstractComponentCallbacksC1822o.mSavedViewRegistryState = null;
    }
}
