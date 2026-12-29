package p000;

import androidx.lifecycle.DefaultLifecycleObserver;

/* renamed from: lB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7591lB implements DefaultLifecycleObserver {

    /* renamed from: a */
    public final /* synthetic */ C13052sM1 f51399a;

    public C7591lB(C13052sM1 c13052sM1) {
        this.f51399a = c13052sM1;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(XN0 xn0) {
        AbstractC10379bz0.m10865q(xn0, "owner");
        super.onDestroy(xn0);
        C13052sM1 c13052sM1 = this.f51399a;
        C0372Fg c0372Fg = new C0372Fg(c13052sM1, 1);
        synchronized (c13052sM1) {
            c0372Fg.invoke();
        }
    }
}
