package p000;

import android.security.KeyStoreException;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: R2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC1139R2 {
    /* renamed from: i */
    public static /* synthetic */ BoringLayout m6178i(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, metrics, z, truncateAt, i2, true);
    }

    /* renamed from: k */
    public static /* synthetic */ EditorBoundsInfo.Builder m6180k() {
        return new EditorBoundsInfo.Builder();
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ OnBackInvokedCallback m6181l(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher m6186q(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    /* renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m6195z(Throwable th) {
        return th instanceof KeyStoreException;
    }
}
