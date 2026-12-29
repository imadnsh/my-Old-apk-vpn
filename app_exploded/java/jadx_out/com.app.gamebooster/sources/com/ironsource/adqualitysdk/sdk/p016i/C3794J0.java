package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.J0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3794J0 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C3796K0 f30617;

    /* renamed from: ｋ */
    public final /* synthetic */ Object f30618;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f30619;

    public C3794J0(C3796K0 c3796k0, String str, Object obj) {
        this.f30617 = c3796k0;
        this.f30619 = str;
        this.f30618 = obj;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        WeakReference weakReference;
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(AbstractC4760.f34147, this.f30617.f30623);
            jsonObjectInit.put(AbstractC4760.f34146, StringFog.decrypt("Lwnu\n", "WH+NSRQL0Y4=\n"));
            jsonObjectInit.put(AbstractC4760.f34158, this.f30619);
            if (this.f30617.f30622) {
                jsonObjectInit.put(AbstractC4760.f34157, true);
            }
        } catch (JSONException e) {
            AbstractC4050.m20618(StringFog.decrypt("tF7xg9FyOPOHc/K73HsqwA==\n", "4zuT1bgXT7I=\n"), StringFog.decrypt("5Ik6E3Fbo0rEmjwVbRzgW82SKxcjEbNXz8Fo\n", "oftIfAN7wDg=\n") + e.getLocalizedMessage());
        }
        C3796K0 c3796k0 = this.f30617;
        AbstractViewOnLayoutChangeListenerC3800M0 abstractViewOnLayoutChangeListenerC3800M0 = c3796k0.f30621.f30626;
        WebView webView = c3796k0.f30624;
        C3823Y0 c3823y0 = abstractViewOnLayoutChangeListenerC3800M0.f30632;
        abstractViewOnLayoutChangeListenerC3800M0.mo20510(jsonObjectInit, webView, (c3823y0 == null || (weakReference = c3823y0.f30747.f30648) == null) ? null : (InterfaceC3808Q0) weakReference.get(), this.f30618);
    }
}
