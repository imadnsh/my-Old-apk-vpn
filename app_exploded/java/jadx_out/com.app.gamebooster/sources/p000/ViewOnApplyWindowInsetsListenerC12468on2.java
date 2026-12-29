package p000;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* renamed from: on2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnApplyWindowInsetsListenerC12468on2 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a */
    public Qt2 f54274a = null;

    /* renamed from: b */
    public final /* synthetic */ View f54275b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC9255Ld1 f54276c;

    public ViewOnApplyWindowInsetsListenerC12468on2(View view, InterfaceC9255Ld1 interfaceC9255Ld1) {
        this.f54275b = view;
        this.f54276c = interfaceC9255Ld1;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Qt2 m6113g = Qt2.m6113g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        InterfaceC9255Ld1 interfaceC9255Ld1 = this.f54276c;
        if (i < 30) {
            AbstractC12631pn2.m33412a(windowInsets, this.f54275b);
            if (m6113g.equals(this.f54274a)) {
                return interfaceC9255Ld1.mo1405j(view, m6113g).m6118f();
            }
        }
        this.f54274a = m6113g;
        Qt2 mo1405j = interfaceC9255Ld1.mo1405j(view, m6113g);
        if (i >= 30) {
            return mo1405j.m6118f();
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12302nn2.m32815c(view);
        return mo1405j.m6118f();
    }
}
