package com.ironsource;

import android.util.Log;
import com.ironsource.C3319Be;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.M8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3511M8 {

    /* renamed from: b */
    private static C3511M8 f28974b;

    /* renamed from: a */
    private C3741Z5 f28975a;

    private C3511M8() {
    }

    /* renamed from: a */
    private static C3511M8 m19031a() {
        if (f28974b == null) {
            f28974b = new C3511M8();
        }
        return f28974b;
    }

    /* renamed from: a */
    public static void m19034a(C3633T5 c3633t5, C3475K8 c3475k8) {
        if (c3633t5 != null) {
            try {
                m19031a().f28975a = new C3741Z5(c3633t5, c3475k8);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    /* renamed from: a */
    public static void m19032a(C3319Be.a aVar) {
        m19033a(aVar, new HashMap());
    }

    /* renamed from: a */
    public static void m19033a(C3319Be.a aVar, Map<String, Object> map) {
        C3741Z5 c3741z5 = m19031a().f28975a;
        if (c3741z5 == null) {
            Log.d(C3597R5.f29679a, C3597R5.f29678V);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f28184b));
        }
        c3741z5.m20341a(aVar.f28183a, map);
    }
}
