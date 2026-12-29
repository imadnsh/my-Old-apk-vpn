package com.applovin.impl;

import android.content.Intent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import java.util.Map;
import p000.AbstractC8432xM;

/* renamed from: com.applovin.impl.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2809t extends WebChromeClient {

    /* renamed from: a */
    private final C2782l f25961a;

    /* renamed from: b */
    private final C2803p f25962b;

    /* renamed from: c */
    private final C2508a f25963c;

    public C2809t(C2508a c2508a, C2782l c2782l) {
        this.f25961a = c2782l;
        this.f25962b = c2782l.m14635Q();
        this.f25963c = c2508a;
    }

    /* renamed from: a */
    private void m15090a(String str, ConsoleMessage consoleMessage) {
        AbstractC2770b m11698g = this.f25963c.m11698g();
        if (m11698g != null) {
            String str2 = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber();
            String concat = str == null ? "AdWebView" : "AdWebView:".concat(str);
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) m11698g);
            m12719a.putAll(AbstractC2615j2.m12720a(m11698g));
            m12719a.put("source", concat);
            m12719a.put("top_main_method", str2);
            m12719a.put("error_message", consoleMessage.message());
            this.f25961a.m14617E().m12568d(C2595h2.f24319l1, m12719a);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String str = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber() + ": " + consoleMessage.message();
        if (C2803p.m15039a()) {
            this.f25962b.m15050a("AdWebView", str);
        }
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.ERROR) {
            return true;
        }
        String message = consoleMessage.message();
        if (message.contains("al_onPoststitialShow")) {
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.al_onPoststitialShow_evaluation_error"), null);
            m15090a("onPoststitialShowEvaluationError", consoleMessage);
        } else if (message.contains("SyntaxError")) {
            m15090a(null, consoleMessage);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C2803p.m15039a()) {
            return true;
        }
        this.f25962b.m15057k("AdWebView", "Alert attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C2803p.m15039a()) {
            return true;
        }
        this.f25962b.m15057k("AdWebView", "JS onBeforeUnload attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C2803p.m15039a()) {
            return true;
        }
        this.f25962b.m15057k("AdWebView", "JS confirm attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        C2508a c2508a;
        if (i != 100 || (c2508a = this.f25963c) == null) {
            return;
        }
        c2508a.m11693c(webView);
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i, String str2) {
        if (C2803p.m15039a()) {
            this.f25962b.m15057k("AdWebView", AbstractC8432xM.m35717c(i, "console.log[", "] :", str));
        }
    }
}
