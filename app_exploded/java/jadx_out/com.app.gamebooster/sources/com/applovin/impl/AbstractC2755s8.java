package com.applovin.impl;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.C8766Cc0;
import p000.FA2;
import p000.RunnableC11393iA2;
import p000.RunnableC7710n;

/* renamed from: com.applovin.impl.s8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2755s8 {
    /* renamed from: a */
    public static void m14138a(WebView webView) {
        m14145b(webView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m14142a(WebView webView, boolean z) {
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(webView);
        }
        webView.removeAllViews();
        if (z) {
            AppLovinNetworkBridge.webviewLoadUrl(webView, AndroidWebViewClient.BLANK_PAGE);
        }
        webView.onPause();
        webView.destroyDrawingCache();
        webView.destroy();
    }

    /* renamed from: b */
    public static void m14145b(WebView webView, boolean z) {
        if (webView == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC7710n(webView, z, 13));
    }

    /* renamed from: c */
    public static String m14146c(String str, Map map) {
        String str2;
        str.getClass();
        if (str.equals("com.applovin.external_redirect_success")) {
            str2 = "success";
        } else {
            if (!str.equals("com.applovin.external_redirect_failure")) {
                return null;
            }
            str2 = "failure";
        }
        return m14135a("al_onExternalRedirectEvent", str2, map);
    }

    /* renamed from: d */
    public static String m14148d(String str, Map map) {
        String str2;
        str.getClass();
        if (str.equals("com.applovin.preload_success")) {
            str2 = "success";
        } else {
            if (!str.equals("com.applovin.preload_failure")) {
                return null;
            }
            str2 = "failure";
        }
        return m14135a("al_onPreloadEvent", str2, map);
    }

    /* renamed from: b */
    public static String m14143b(String str, Map map) {
        String str2;
        str.getClass();
        switch (str) {
            case "com.applovin.custom_tabs_failure":
                str2 = "failure";
                break;
            case "com.applovin.custom_tabs_hidden":
                str2 = "hidden";
                break;
            case "com.applovin.custom_tabs_shown":
                str2 = "shown";
                break;
            default:
                return null;
        }
        return m14135a("al_onInAppBrowserEvent", str2, map);
    }

    /* renamed from: a */
    public static String m14136a(String str, Map map) {
        String str2;
        str.getClass();
        if (str.equals("com.applovin.custom_intent_launch_failure")) {
            str2 = "failure";
        } else {
            if (!str.equals("com.applovin.custom_intent_launch_success")) {
                return null;
            }
            str2 = "success";
        }
        return m14135a("al_onCustomIntentLaunchEvent", str2, map);
    }

    /* renamed from: a */
    public static String m14137a(Map map) {
        return m14135a("al_onWindowInsetsInfoCollectedEvent", "success", map);
    }

    /* renamed from: a */
    private static String m14135a(String str, String str2, Map map) {
        JSONObject jSONObject;
        try {
            jSONObject = CollectionUtils.toJson(map);
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        StringBuilder m34593k = AbstractC13186t92.m34593k("javascript:", str, "('", str2, "',");
        m34593k.append(jSONObject);
        m34593k.append(");");
        return m34593k.toString();
    }

    /* renamed from: a */
    public static void m14141a(WebView webView, String str, String str2, C2782l c2782l) {
        if (webView == null) {
            return;
        }
        try {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15050a(str2, "Forwarding \"" + str + "\" to WebView");
            }
            AppLovinSdkUtils.runOnUiThread(new FA2(12, webView, str));
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a(str2, "Unable to forward to WebView", th);
            }
            c2782l.m14617E().m14055a(str2, th, CollectionUtils.hashMap("operation", str));
        }
    }

    /* renamed from: a */
    public static C2852x4 m14134a(WebView webView, String str, C2782l c2782l) {
        C2852x4 c2852x4 = new C2852x4("evaluateJavascript");
        if (webView == null) {
            return c2852x4.m15671a("null_webview");
        }
        AppLovinSdkUtils.runOnUiThread(new RunnableC11393iA2(webView, str, c2852x4, 11));
        Long l = (Long) c2782l.m14652a(C2548c5.f23617Y2);
        if (l.longValue() > 0) {
            C2706o6.m13614a(l.longValue(), c2852x4, "timed_out", "evaluateJavascriptTimeout", c2782l);
            return c2852x4;
        }
        c2852x4.m15676b(null);
        return c2852x4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m14140a(WebView webView, String str, C2852x4 c2852x4) {
        Objects.requireNonNull(c2852x4);
        webView.evaluateJavascript(str, new C8766Cc0(c2852x4, 2));
    }
}
