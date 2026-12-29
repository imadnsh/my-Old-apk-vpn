package p000;

import android.net.Uri;
import com.adjust.sdk.AdjustLinkResolution;
import com.facebook.react.bridge.Callback;

/* renamed from: n6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7717n6 implements AdjustLinkResolution.AdjustLinkResolutionCallback {

    /* renamed from: a */
    public final /* synthetic */ Callback f52942a;

    public C7717n6(Callback callback) {
        this.f52942a = callback;
    }

    @Override // com.adjust.sdk.AdjustLinkResolution.AdjustLinkResolutionCallback
    public final void resolvedLinkCallback(Uri uri) {
        Callback callback = this.f52942a;
        if (callback != null) {
            callback.invoke(uri != null ? uri.toString() : null);
        }
    }
}
