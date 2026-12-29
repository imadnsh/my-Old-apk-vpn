package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.Z6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3742Z6 {

    /* renamed from: b */
    public static final String f30331b = "userId";

    /* renamed from: c */
    public static final String f30332c = "appKey";

    /* renamed from: d */
    private static C3742Z6 f30333d;

    /* renamed from: a */
    private final JSONObject f30334a = IronSourceNetworkBridge.jsonObjectInit();

    private C3742Z6() {
    }

    /* renamed from: a */
    public static synchronized C3742Z6 m20342a() {
        C3742Z6 c3742z6;
        synchronized (C3742Z6.class) {
            try {
                if (f30333d == null) {
                    f30333d = new C3742Z6();
                }
                c3742z6 = f30333d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3742z6;
    }

    /* renamed from: b */
    public synchronized JSONObject m20346b() throws JSONException {
        if (C4957dc.m21521o0().mo20259h().mo18059A()) {
            return IronSourceNetworkBridge.jsonObjectInit(this.f30334a.toString());
        }
        return this.f30334a;
    }

    /* renamed from: a */
    public synchronized void m20345a(Map<String, Object> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                m20344a(str, map.get(str));
            }
        }
    }

    /* renamed from: a */
    public synchronized void m20344a(String str, Object obj) {
        try {
            this.f30334a.put(str, obj);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: a */
    public synchronized String m20343a(String str) {
        return this.f30334a.optString(str);
    }
}
