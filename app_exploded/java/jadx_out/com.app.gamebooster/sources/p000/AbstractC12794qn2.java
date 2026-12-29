package p000;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: qn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC12794qn2 {
    /* renamed from: a */
    public static Qt2 m33688a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        Qt2 m6113g = Qt2.m6113g(null, rootWindowInsets);
        Mt2 mt2 = m6113g.f12764a;
        mt2.mo2453t(m6113g);
        mt2.mo2443d(view.getRootView());
        return m6113g;
    }

    /* renamed from: b */
    public static void m33689b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
