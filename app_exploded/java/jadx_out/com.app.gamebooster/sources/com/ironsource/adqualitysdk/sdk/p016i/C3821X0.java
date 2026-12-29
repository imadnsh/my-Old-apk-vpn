package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.X0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3821X0 extends WebChromeClient {

    /* renamed from: ﾇ */
    public final /* synthetic */ C3823Y0 f30678;

    /* renamed from: ﾒ */
    public boolean f30679 = false;

    public C3821X0(C3823Y0 c3823y0) {
        this.f30678 = c3823y0;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        this.f30678.mo20471(webView, str2);
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        if (i != 100 || this.f30679) {
            return;
        }
        this.f30679 = true;
        this.f30678.mo20470(webView);
    }
}
