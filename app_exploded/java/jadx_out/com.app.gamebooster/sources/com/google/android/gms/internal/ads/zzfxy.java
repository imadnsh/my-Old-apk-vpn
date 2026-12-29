package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import com.safedk.android.internal.partials.AdMobNetworkBridge;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfxy {
    private static final zzfxy zza = new zzfxy();

    private zzfxy() {
    }

    public static final zzfxy zza() {
        return zza;
    }

    public static final boolean zzl(WebView webView, String str) {
        if (webView != null && !TextUtils.isEmpty(str)) {
            try {
                try {
                    webView.evaluateJavascript(str, null);
                    return true;
                } catch (IllegalStateException unused) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                    sb.append("javascript: ");
                    sb.append(str);
                    AdMobNetworkBridge.webviewLoadUrl(webView, sb.toString());
                    return true;
                }
            } catch (Exception e) {
                e.getMessage();
                zzfwc.zza.getClass();
            }
        }
        return false;
    }

    public final void zzb(WebView webView, String str, JSONObject jSONObject) {
        zzk(webView, "init", jSONObject, str);
    }

    public final void zzc(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        zzk(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    public final void zzd(WebView webView, String str) {
        zzk(webView, "finishSession", str);
    }

    public final void zze(WebView webView, String str, String str2) {
        zzk(webView, "setNativeViewHierarchy", str2, str);
    }

    public final void zzf(WebView webView, String str, String str2) {
        zzk(webView, "setState", str2, str);
    }

    public final void zzg(WebView webView, String str, String str2) {
        zzk(webView, "setDeviceLockState", str2);
    }

    public final void zzh(WebView webView, String str, float f) {
        zzk(webView, "setDeviceVolume", Float.valueOf(f), str);
    }

    public final void zzi(WebView webView, JSONObject jSONObject) {
        zzk(webView, "setLastActivity", jSONObject);
    }

    public final void zzj(WebView webView, JSONObject jSONObject) {
        zzk(webView, "setSupportedAttestations", jSONObject);
    }

    public final void zzk(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            zzfwc.zza.getClass();
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        for (Object obj : objArr) {
            if (obj == null) {
                sb.append("null");
            } else if (obj instanceof String) {
                String obj2 = obj.toString();
                if (obj2.startsWith("{")) {
                    sb.append(obj2);
                } else {
                    sb.append('\"');
                    sb.append(obj2);
                    sb.append('\"');
                }
            } else {
                sb.append(obj);
            }
            sb.append(",");
        }
        sb.setLength(sb.length() - 1);
        sb.append(")}");
        String sb2 = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        if (Looper.myLooper() == handler.getLooper()) {
            zzl(webView, sb2);
        } else {
            handler.post(new zzfxx(this, webView, sb2));
        }
    }
}
