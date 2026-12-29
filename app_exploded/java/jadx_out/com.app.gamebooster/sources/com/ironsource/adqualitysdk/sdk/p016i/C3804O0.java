package com.ironsource.adqualitysdk.sdk.p016i;

import android.graphics.Rect;
import android.view.View;
import android.webkit.WebView;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.O0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3804O0 extends AbstractViewOnLayoutChangeListenerC3800M0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractViewOnLayoutChangeListenerC3800M0
    /* renamed from: ﾇ */
    public final Object mo20478(WebView webView) {
        Rect rect = AbstractC3869o0.f30870;
        WebView webView2 = webView;
        while (webView2.getParent() instanceof View) {
            webView2 = (View) webView2.getParent();
        }
        return webView2;
    }
}
