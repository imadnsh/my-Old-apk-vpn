package p000;

import android.view.View;

/* renamed from: sn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13120sn2 {
    /* renamed from: a */
    public static CharSequence m34419a(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* renamed from: b */
    public static boolean m34420b(View view) {
        return view.isAccessibilityHeading();
    }

    /* renamed from: c */
    public static boolean m34421c(View view) {
        return view.isScreenReaderFocusable();
    }

    /* renamed from: d */
    public static void m34422d(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    /* renamed from: e */
    public static void m34423e(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* renamed from: f */
    public static void m34424f(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
