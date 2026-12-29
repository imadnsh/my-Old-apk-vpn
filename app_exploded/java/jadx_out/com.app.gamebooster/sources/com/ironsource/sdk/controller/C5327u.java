package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.C3327C4;
import com.ironsource.C3337Ce;
import com.ironsource.C3375Eg;
import com.ironsource.C3461Jc;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5327u {

    /* renamed from: d */
    private static final String f37595d = "u";

    /* renamed from: e */
    private static final String f37596e = "updateToken";

    /* renamed from: f */
    private static final String f37597f = "getToken";

    /* renamed from: g */
    private static final String f37598g = "functionName";

    /* renamed from: h */
    private static final String f37599h = "functionParams";

    /* renamed from: i */
    private static final String f37600i = "success";

    /* renamed from: j */
    private static final String f37601j = "fail";

    /* renamed from: b */
    private Context f37603b;

    /* renamed from: a */
    private C3461Jc f37602a = new C3461Jc();

    /* renamed from: c */
    private C3375Eg f37604c = new C3375Eg();

    /* renamed from: com.ironsource.sdk.controller.u$a */
    public static class a {

        /* renamed from: a */
        String f37605a;

        /* renamed from: b */
        JSONObject f37606b;

        /* renamed from: c */
        String f37607c;

        /* renamed from: d */
        String f37608d;

        public /* synthetic */ a(int i) {
            this();
        }

        private a() {
        }
    }

    public C5327u(Context context) {
        this.f37603b = context;
    }

    /* renamed from: a */
    private a m23921a(String str) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
        a aVar = new a(0);
        aVar.f37605a = jsonObjectInit.optString("functionName");
        aVar.f37606b = jsonObjectInit.optJSONObject("functionParams");
        aVar.f37607c = jsonObjectInit.optString("success");
        aVar.f37608d = jsonObjectInit.optString("fail");
        return aVar;
    }

    /* renamed from: a */
    public void m23923a(String str, InterfaceC3405Ga interfaceC3405Ga) throws Exception {
        a m23921a = m23921a(str);
        if (f37596e.equals(m23921a.f37605a)) {
            m23924a(m23921a.f37606b, m23921a, interfaceC3405Ga);
            return;
        }
        if (f37597f.equals(m23921a.f37605a)) {
            m23922a(m23921a, interfaceC3405Ga);
            return;
        }
        Logger.m24169i(f37595d, "unhandled API request " + str);
    }

    /* renamed from: a */
    public void m23924a(JSONObject jSONObject, a aVar, InterfaceC3405Ga interfaceC3405Ga) {
        C3337Ce c3337Ce = new C3337Ce();
        try {
            this.f37602a.m18715a(jSONObject);
            interfaceC3405Ga.mo18430a(true, aVar.f37607c, c3337Ce);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            Logger.m24169i(f37595d, "updateToken exception " + e.getMessage());
            interfaceC3405Ga.mo18430a(false, aVar.f37608d, c3337Ce);
        }
    }

    /* renamed from: a */
    private void m23922a(a aVar, InterfaceC3405Ga interfaceC3405Ga) {
        try {
            JSONObject m18245a = this.f37604c.m18245a();
            Iterator<String> keys = m18245a.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = m18245a.get(next);
                if (obj instanceof String) {
                    m18245a.put(next, StringUtils.encodeURI((String) obj));
                }
            }
            interfaceC3405Ga.mo18432a(true, aVar.f37607c, m18245a);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            interfaceC3405Ga.mo18431a(false, aVar.f37608d, e.getMessage());
        }
    }
}
