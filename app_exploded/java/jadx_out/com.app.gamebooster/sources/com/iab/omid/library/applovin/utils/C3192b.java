package com.iab.omid.library.applovin.utils;

import android.os.Build;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.utils.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3192b {
    /* renamed from: a */
    public static String m17038a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m17039b() {
        return C5126m4.f35738d;
    }

    /* renamed from: c */
    public static String m17040c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m17041d() {
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "deviceType", m17038a());
        C3193c.m17050a(jSONObject, "osVersion", m17040c());
        C3193c.m17050a(jSONObject, C4933c7.f34616F, m17039b());
        return jSONObject;
    }
}
