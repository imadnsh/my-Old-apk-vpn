package com.ironsource;

import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.X8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3708X8 {

    /* renamed from: com.ironsource.X8$a */
    public interface a {
        /* renamed from: a */
        void mo17827a(String str);

        /* renamed from: b */
        void mo17828b(String str);
    }

    /* renamed from: a */
    void mo17818a(String str, String str2);

    /* renamed from: a */
    void mo17819a(String str, String str2, String str3);

    /* renamed from: a */
    void mo17820a(JSONObject jSONObject, String str, String str2);

    /* renamed from: b */
    void mo17823b(JSONObject jSONObject, String str, String str2);

    /* renamed from: c */
    void mo17825c(JSONObject jSONObject, String str, String str2) throws JSONException;

    WebView getPresentingView();
}
