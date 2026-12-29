package p000;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* renamed from: pn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12631pn2 {
    /* renamed from: a */
    public static void m33412a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(2131362595);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    /* renamed from: b */
    public static Qt2 m33413b(View view, Qt2 qt2, Rect rect) {
        WindowInsets m6118f = qt2.m6118f();
        if (m6118f != null) {
            return Qt2.m6113g(view, view.computeSystemWindowInsets(m6118f, rect));
        }
        rect.setEmpty();
        return qt2;
    }

    /* renamed from: c */
    public static ColorStateList m33414c(View view) {
        return view.getBackgroundTintList();
    }

    /* renamed from: d */
    public static PorterDuff.Mode m33415d(View view) {
        return view.getBackgroundTintMode();
    }

    /* renamed from: e */
    public static float m33416e(View view) {
        return view.getElevation();
    }

    /* renamed from: f */
    public static String m33417f(View view) {
        return view.getTransitionName();
    }

    /* renamed from: g */
    public static float m33418g(View view) {
        return view.getZ();
    }

    /* renamed from: h */
    public static boolean m33419h(View view) {
        return view.isNestedScrollingEnabled();
    }

    /* renamed from: i */
    public static void m33420i(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* renamed from: j */
    public static void m33421j(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* renamed from: k */
    public static void m33422k(View view, float f) {
        view.setElevation(f);
    }

    /* renamed from: l */
    public static void m33423l(View view, boolean z) {
        view.setNestedScrollingEnabled(z);
    }

    /* renamed from: m */
    public static void m33424m(View view, InterfaceC9255Ld1 interfaceC9255Ld1) {
        ViewOnApplyWindowInsetsListenerC12468on2 viewOnApplyWindowInsetsListenerC12468on2 = interfaceC9255Ld1 != null ? new ViewOnApplyWindowInsetsListenerC12468on2(view, interfaceC9255Ld1) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(2131362586, viewOnApplyWindowInsetsListenerC12468on2);
        }
        if (view.getTag(2131362585) != null) {
            return;
        }
        if (viewOnApplyWindowInsetsListenerC12468on2 != null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC12468on2);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(2131362595));
        }
    }

    /* renamed from: n */
    public static void m33425n(View view, String str) {
        view.setTransitionName(str);
    }

    /* renamed from: o */
    public static void m33426o(View view) {
        view.stopNestedScroll();
    }
}
