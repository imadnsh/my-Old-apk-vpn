package p000;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

/* renamed from: un2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13446un2 {
    /* renamed from: a */
    public static WindowInsets m34991a(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    /* renamed from: b */
    public static CharSequence m34992b(View view) {
        return view.getStateDescription();
    }

    /* renamed from: c */
    public static Wt2 m34993c(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new Wt2(windowInsetsController);
        }
        return null;
    }

    /* renamed from: d */
    public static void m34994d(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
