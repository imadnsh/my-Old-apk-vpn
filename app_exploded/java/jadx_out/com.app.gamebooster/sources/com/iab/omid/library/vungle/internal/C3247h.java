package com.iab.omid.library.vungle.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.utils.C3264d;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.internal.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3247h {

    /* renamed from: a */
    private static C3247h f27842a = new C3247h();

    /* renamed from: com.iab.omid.library.vungle.internal.h$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WebView f27843a;

        /* renamed from: b */
        public final /* synthetic */ String f27844b;

        public a(WebView webView, String str) {
            this.f27843a = webView;
            this.f27844b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3247h.this.m17280c(this.f27843a, this.f27844b);
        }
    }

    private C3247h() {
    }

    /* renamed from: a */
    public static final C3247h m17263a() {
        return f27842a;
    }

    /* renamed from: b */
    public void m17275b(WebView webView, String str) {
        m17271a(webView, "publishImpressionEvent", str);
    }

    /* renamed from: c */
    public void m17279c(WebView webView, String str, String str2) {
        m17271a(webView, "setState", str2, str);
    }

    /* renamed from: d */
    public void m17281d(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m17280c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* renamed from: a */
    public void m17264a(WebView webView, String str) {
        m17271a(webView, "finishSession", str);
    }

    /* renamed from: b */
    public void m17276b(WebView webView, String str, String str2) {
        m17271a(webView, "setNativeViewHierarchy", str2, str);
    }

    /* renamed from: c */
    public boolean m17280c(WebView webView, String str) {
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
                StringBuilder m17298a = AbstractC3251l.m17298a("Unable to inject javascript: ");
                m17298a.append(e.getMessage());
                C3264d.m17394d(m17298a.toString());
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m17265a(WebView webView, String str, float f) {
        m17271a(webView, "setDeviceVolume", Float.valueOf(f), str);
    }

    /* renamed from: b */
    public void m17277b(WebView webView, String str, JSONObject jSONObject) {
        m17271a(webView, "publishLoadedEvent", jSONObject, str);
    }

    /* renamed from: a */
    public void m17266a(WebView webView, String str, ErrorType errorType, String str2) {
        m17271a(webView, "error", errorType.toString(), str2, str);
    }

    /* renamed from: b */
    public void m17278b(WebView webView, JSONObject jSONObject) {
        m17271a(webView, "setSupportedAttestations", jSONObject);
    }

    /* renamed from: a */
    public void m17267a(WebView webView, String str, String str2) {
        m17271a(webView, "setDeviceLockState", str2);
    }

    /* renamed from: a */
    public void m17268a(WebView webView, String str, String str2, JSONObject jSONObject) {
        m17271a(webView, "publishMediaEvent", str2, jSONObject, str);
    }

    /* renamed from: a */
    public void m17269a(WebView webView, String str, JSONObject jSONObject) {
        m17271a(webView, "init", jSONObject, str);
    }

    /* renamed from: a */
    public void m17270a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m17271a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    /* renamed from: a */
    public void m17271a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C3264d.m17393c("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m17274a(sb, objArr);
        sb.append(")}");
        m17272a(webView, sb);
    }

    /* renamed from: a */
    public void m17272a(WebView webView, StringBuilder sb) {
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        if (Looper.myLooper() == handler.getLooper()) {
            m17280c(webView, sb2);
        } else {
            handler.post(new a(webView, sb2));
        }
    }

    /* renamed from: a */
    public void m17273a(WebView webView, JSONObject jSONObject) {
        m17271a(webView, "setLastActivity", jSONObject);
    }

    /* renamed from: a */
    public void m17274a(StringBuilder sb, Object[] objArr) {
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
