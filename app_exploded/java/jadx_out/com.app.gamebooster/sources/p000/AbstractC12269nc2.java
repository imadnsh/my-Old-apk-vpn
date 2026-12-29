package p000;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.media3.common.PlaybackException;
import java.util.Objects;

/* renamed from: nc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12269nc2 {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m32764a(View view) {
        return view.findOnBackInvokedDispatcher();
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m32765b(Runnable runnable) {
        Objects.requireNonNull(runnable);
        return new C6643gf(runnable, 3);
    }

    /* renamed from: c */
    public static void m32766c(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(PlaybackException.CUSTOM_ERROR_CODE_BASE, (OnBackInvokedCallback) obj2);
    }

    /* renamed from: d */
    public static void m32767d(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
