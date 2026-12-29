package p000;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: nn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12302nn2 {
    /* renamed from: a */
    public static WindowInsets m32813a(View view, WindowInsets windowInsets) {
        int i = Fn2.f4524a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: b */
    public static WindowInsets m32814b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: c */
    public static void m32815c(View view) {
        view.requestApplyInsets();
    }
}
