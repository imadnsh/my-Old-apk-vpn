package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.T0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3813T0 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C3815U0 f30657;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f30658;

    public C3813T0(C3815U0 c3815u0, String str) {
        this.f30657 = c3815u0;
        this.f30658 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        WebView webView = this.f30657.f30661;
        String str = this.f30658;
        String str2 = AbstractC3852i1.f30818;
        if (webView != null) {
            if (webView.getHandler() == null && webView.getRootView() == null) {
                return;
            }
            StringBuilder m20707 = AbstractC4229.m20707("R4UbKMN7vc9dkFcsxnmjjkyQAiuYOg==\n", "LeRtSbAYz6Y=\n", new StringBuilder(), str);
            m20707.append(StringFog.decrypt("lvKi6A==\n", "tNuL00al5HU=\n"));
            IronSourceNetworkBridge.webviewLoadUrl(webView, m20707.toString());
        }
    }
}
