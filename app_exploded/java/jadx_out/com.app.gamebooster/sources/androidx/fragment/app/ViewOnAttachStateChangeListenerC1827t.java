package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ViewOnAttachStateChangeListenerC1827t implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ C1802A f21023a;

    /* renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C1828u f21024b;

    public ViewOnAttachStateChangeListenerC1827t(LayoutInflaterFactory2C1828u layoutInflaterFactory2C1828u, C1802A c1802a) {
        this.f21024b = layoutInflaterFactory2C1828u;
        this.f21023a = c1802a;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        C1802A c1802a = this.f21023a;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1802a.f20933c;
        c1802a.m9777k();
        C1815h.m9818j((ViewGroup) abstractComponentCallbacksC1822o.mView.getParent(), this.f21024b.f21025a).m9827i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
