package p000;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.media3.common.PlaybackException;
import java.util.Objects;

/* renamed from: hf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6708hf {
    /* renamed from: a */
    public static OnBackInvokedDispatcher m30090a(Activity activity) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        return onBackInvokedDispatcher;
    }

    /* renamed from: b */
    public static OnBackInvokedCallback m30091b(Object obj, LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of) {
        Objects.requireNonNull(layoutInflaterFactory2C7823of);
        C6643gf c6643gf = new C6643gf(layoutInflaterFactory2C7823of, 0);
        AbstractC1139R2.m6186q(obj).registerOnBackInvokedCallback(PlaybackException.CUSTOM_ERROR_CODE_BASE, c6643gf);
        return c6643gf;
    }

    /* renamed from: c */
    public static void m30092c(Object obj, Object obj2) {
        AbstractC1139R2.m6186q(obj).unregisterOnBackInvokedCallback(AbstractC1139R2.m6181l(obj2));
    }
}
