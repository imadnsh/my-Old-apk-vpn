package androidx.fragment.app;

import android.view.View;
import p000.EN0;
import p000.PN0;
import p000.XN0;

/* renamed from: androidx.fragment.app.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1820m implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f21013a;

    public C1820m(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21013a = abstractComponentCallbacksC1822o;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        View view;
        if (en0 != EN0.ON_STOP || (view = this.f21013a.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
