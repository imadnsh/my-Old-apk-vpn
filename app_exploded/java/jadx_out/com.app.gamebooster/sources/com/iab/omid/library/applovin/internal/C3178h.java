package com.iab.omid.library.applovin.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.utils.C3194d;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.internal.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3178h {

    /* renamed from: a */
    private static C3178h f27674a = new C3178h();

    /* renamed from: com.iab.omid.library.applovin.internal.h$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ WebView f27675a;

        /* renamed from: b */
        final /* synthetic */ String f27676b;

        public a(WebView webView, String str) {
            this.f27675a = webView;
            this.f27676b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3178h.this.m16966c(this.f27675a, this.f27676b);
        }
    }

    private C3178h() {
    }

    /* renamed from: a */
    public static final C3178h m16949a() {
        return f27674a;
    }

    /* renamed from: b */
    public void m16961b(WebView webView, String str) {
        m16957a(webView, "publishImpressionEvent", str);
    }

    /* renamed from: c */
    public void m16965c(WebView webView, String str, String str2) {
        m16957a(webView, "setState", str2, str);
    }

    /* renamed from: d */
    public void m16967d(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m16966c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m16950a(WebView webView, String str) {
        m16957a(webView, "finishSession", str);
    }

    /* renamed from: b */
    public void m16962b(WebView webView, String str, String str2) {
        m16957a(webView, "setNativeViewHierarchy", str2, str);
    }

    /* renamed from: c */
    public boolean m16966c(WebView webView, String str) {
        if (webView != null && !TextUtils.isEmpty(str)) {
            try {
                try {
                    webView.evaluateJavascript(str, null);
                    return true;
                } catch (IllegalStateException unused) {
                    webView.loadUrl("javascript: " + str);
                    return true;
                }
            } catch (Exception e) {
                C3194d.m17069d("Unable to inject javascript: " + e.getMessage());
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m16951a(WebView webView, String str, float f) {
        m16957a(webView, "setDeviceVolume", Float.valueOf(f), str);
    }

    /* renamed from: b */
    public void m16963b(WebView webView, String str, JSONObject jSONObject) {
        m16957a(webView, "publishLoadedEvent", jSONObject, str);
    }

    /* renamed from: a */
    public void m16952a(WebView webView, String str, ErrorType errorType, String str2) {
        m16957a(webView, "error", errorType.toString(), str2, str);
    }

    /* renamed from: b */
    public void m16964b(WebView webView, JSONObject jSONObject) {
        m16957a(webView, "setSupportedAttestations", jSONObject);
    }

    /* renamed from: a */
    public void m16953a(WebView webView, String str, String str2) {
        m16957a(webView, "setDeviceLockState", str2);
    }

    /* renamed from: a */
    public void m16954a(WebView webView, String str, String str2, JSONObject jSONObject) {
        m16957a(webView, "publishMediaEvent", str2, jSONObject, str);
    }

    /* renamed from: a */
    public void m16955a(WebView webView, String str, JSONObject jSONObject) {
        m16957a(webView, "init", jSONObject, str);
    }

    /* renamed from: a */
    public void m16956a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m16957a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    public void m16957a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C3194d.m17068c("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m16960a(sb, objArr);
        sb.append(")}");
        m16958a(webView, sb);
    }

    /* renamed from: a */
    public void m16958a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        if (Looper.myLooper() == handler.getLooper()) {
            m16966c(webView, sb2);
        } else {
            handler.post(new a(webView, sb2));
        }
    }

    /* renamed from: a */
    public void m16959a(WebView webView, JSONObject jSONObject) {
        m16957a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: a */
    public void m16960a(StringBuilder sb, Object[] objArr) {
        String obj;
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        for (Object obj2 : objArr) {
            if (obj2 == null) {
                obj = "null";
            } else {
                if (obj2 instanceof String) {
                    obj = obj2.toString();
                    if (!obj.startsWith("{")) {
                        sb.append('\"');
                        sb.append(obj);
                        sb.append('\"');
                    }
                } else {
                    sb.append(obj2);
                }
                sb.append(",");
            }
            sb.append(obj);
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
    }
}
