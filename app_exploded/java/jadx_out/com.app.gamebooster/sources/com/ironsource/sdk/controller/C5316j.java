package com.ironsource.sdk.controller;

import com.ironsource.C3327C4;
import com.ironsource.C3403G8;
import com.ironsource.C3423Ha;
import com.ironsource.C3441Ia;
import com.ironsource.C3565P8;
import com.ironsource.C5087k6;
import com.ironsource.C5128m6;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.InterfaceC5094kd;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class C5316j {

    /* renamed from: a */
    private final String f37503a;

    /* renamed from: b */
    private final C5128m6 f37504b;

    public C5316j(String str, C5128m6 c5128m6) {
        this.f37503a = str;
        this.f37504b = c5128m6;
    }

    /* renamed from: b */
    private C3565P8 m23891b(JSONObject jSONObject, String str) throws Exception {
        if (!jSONObject.has(C5087k6.c.f35394c) || !jSONObject.has(C5087k6.c.f35393b)) {
            throw new Exception(C5087k6.a.f35378a);
        }
        String string = jSONObject.getString(C5087k6.c.f35394c);
        return new C3565P8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, string), jSONObject.getString(C5087k6.c.f35393b));
    }

    /* renamed from: a */
    public void m23893a(JSONObject jSONObject, InterfaceC3405Ga interfaceC3405Ga) {
        char c;
        C3423Ha c3423Ha = new C3423Ha(jSONObject);
        C3441Ia c3441Ia = new C3441Ia(interfaceC3405Ga);
        try {
            String m18529b = c3423Ha.m18529b();
            JSONObject m18530c = c3423Ha.m18530c();
            C3565P8 m23891b = m23891b(m18530c, this.f37503a);
            IronSourceStorageUtils.ensurePathSafety(m23891b, this.f37503a);
            switch (m18529b.hashCode()) {
                case -2073025383:
                    if (m18529b.equals(C5087k6.b.f35386a)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1137024519:
                    if (m18529b.equals("deleteFolder")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -318115535:
                    if (m18529b.equals(C5087k6.b.f35390e)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 537556755:
                    if (m18529b.equals(C5087k6.b.f35391f)) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1764172231:
                    if (m18529b.equals("deleteFile")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1953259713:
                    if (m18529b.equals(C5087k6.b.f35389d)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                this.f37504b.m22409a(m23891b, m18530c.optString(C5087k6.c.f35392a), m18530c.optInt("connectionTimeout"), m18530c.optInt("readTimeout"), m23886a(c3423Ha, c3441Ia));
                return;
            }
            if (c == 1) {
                this.f37504b.m22408a(m23891b);
                c3441Ia.m18606b(c3423Ha, m23889a(c3423Ha, m23891b.m19317a()));
                return;
            }
            if (c == 2) {
                this.f37504b.m22411b(m23891b);
                c3441Ia.m18606b(c3423Ha, m23889a(c3423Ha, m23891b.m19317a()));
                return;
            }
            if (c == 3) {
                c3441Ia.m18606b(c3423Ha, m23889a(c3423Ha, this.f37504b.m22412c(m23891b)));
                return;
            }
            if (c == 4) {
                c3441Ia.m18606b(c3423Ha, m23887a(c3423Ha, this.f37504b.m22413d(m23891b)));
            } else {
                if (c != 5) {
                    return;
                }
                this.f37504b.m22410a(m23891b, m18530c.optJSONObject(C5087k6.c.f35398g));
                c3441Ia.m18606b(c3423Ha, m23889a(c3423Ha, m23891b.m19317a()));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            c3441Ia.m18605a(c3423Ha, m23888a(c3423Ha, e.getMessage()));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.j$a */
    public class a implements InterfaceC5094kd {

        /* renamed from: a */
        final /* synthetic */ C3441Ia f37505a;

        /* renamed from: b */
        final /* synthetic */ C3423Ha f37506b;

        public a(C3441Ia c3441Ia, C3423Ha c3423Ha) {
            this.f37505a = c3441Ia;
            this.f37506b = c3423Ha;
        }

        @Override // com.ironsource.InterfaceC5094kd
        /* renamed from: a */
        public void mo21258a(C3565P8 c3565p8) {
            try {
                C3441Ia c3441Ia = this.f37505a;
                C3423Ha c3423Ha = this.f37506b;
                c3441Ia.m18606b(c3423Ha, C5316j.this.m23889a(c3423Ha, c3565p8.m19317a()));
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }

        @Override // com.ironsource.InterfaceC5094kd
        /* renamed from: a */
        public void mo21259a(C3565P8 c3565p8, C3403G8 c3403g8) {
            try {
                C3441Ia c3441Ia = this.f37505a;
                C3423Ha c3423Ha = this.f37506b;
                c3441Ia.m18605a(c3423Ha, C5316j.this.m23888a(c3423Ha, c3403g8.m18425b()));
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    /* renamed from: a */
    private InterfaceC5094kd m23886a(C3423Ha c3423Ha, C3441Ia c3441Ia) {
        return new a(c3441Ia, c3423Ha);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m23889a(C3423Ha c3423Ha, JSONObject jSONObject) {
        try {
            return c3423Ha.m18532e().put("result", jSONObject);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    /* renamed from: a */
    private JSONObject m23887a(C3423Ha c3423Ha, long j) {
        try {
            return c3423Ha.m18532e().put("result", j);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m23888a(C3423Ha c3423Ha, String str) {
        try {
            return c3423Ha.m18532e().put("errMsg", str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    /* renamed from: a */
    private C3565P8 m23885a(JSONObject jSONObject, String str) throws Exception {
        if (jSONObject.has(C5087k6.c.f35395d)) {
            return new C3565P8(IronSourceStorageUtils.buildAbsolutePathToDirInCache(str, jSONObject.getString(C5087k6.c.f35395d)));
        }
        throw new Exception(C5087k6.a.f35379b);
    }
}
