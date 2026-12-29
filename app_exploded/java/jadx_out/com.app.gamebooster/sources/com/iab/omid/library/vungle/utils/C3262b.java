package com.iab.omid.library.vungle.utils;

import android.os.Build;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.utils.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3262b {
    /* renamed from: a */
    public static String m17356a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* renamed from: b */
    public static String m17357b() {
        return C5126m4.f35738d;
    }

    /* renamed from: c */
    public static String m17358c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* renamed from: d */
    public static JSONObject m17359d() {
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "deviceType", m17356a());
        C3263c.m17371a(jSONObject, "osVersion", m17358c());
        C3263c.m17371a(jSONObject, C4933c7.f34616F, m17357b());
        return jSONObject;
    }
}
