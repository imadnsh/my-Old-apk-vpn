package com.safedk.android.analytics.brandsafety.creatives.discoveries;

import java.util.HashMap;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.discoveries.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5608i {

    /* renamed from: a */
    private static final String f39799a = "eventname";

    /* renamed from: b */
    private static final String f39800b = "adId";

    /* renamed from: c */
    private HashMap<String, String> f39801c = new HashMap<>();

    C5608i(String str, String str2) {
        this.f39801c.put("eventname", str);
        this.f39801c.put("adId", str2);
    }

    /* renamed from: a */
    void m26127a(String str, String str2) {
        this.f39801c.put(str, str2);
    }

    /* renamed from: a */
    String m26126a(String str) {
        return this.f39801c.get(str);
    }

    /* renamed from: a */
    String m26125a() {
        return this.f39801c.get("eventname");
    }

    /* renamed from: b */
    String m26128b() {
        return this.f39801c.get("adId");
    }
}
