package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.C3327C4;
import com.ironsource.C3337Ce;
import com.ironsource.C3647U1;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5323q {

    /* renamed from: b */
    private static final String f37573b = "q";

    /* renamed from: c */
    private static final String f37574c = "getPermissions";

    /* renamed from: d */
    private static final String f37575d = "isPermissionGranted";

    /* renamed from: e */
    private static final String f37576e = "permissions";

    /* renamed from: f */
    private static final String f37577f = "permission";

    /* renamed from: g */
    private static final String f37578g = "status";

    /* renamed from: h */
    private static final String f37579h = "functionName";

    /* renamed from: i */
    private static final String f37580i = "functionParams";

    /* renamed from: j */
    private static final String f37581j = "success";

    /* renamed from: k */
    private static final String f37582k = "fail";

    /* renamed from: l */
    private static final String f37583l = "unhandledPermission";

    /* renamed from: a */
    private Context f37584a;

    /* renamed from: com.ironsource.sdk.controller.q$a */
    public static class a {

        /* renamed from: a */
        String f37585a;

        /* renamed from: b */
        JSONObject f37586b;

        /* renamed from: c */
        String f37587c;

        /* renamed from: d */
        String f37588d;

        public /* synthetic */ a(int i) {
            this();
        }

        private a() {
        }
    }

    public C5323q(Context context) {
        this.f37584a = context;
    }

    /* renamed from: a */
    private a m23905a(String str) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
        a aVar = new a(0);
        aVar.f37585a = jsonObjectInit.optString("functionName");
        aVar.f37586b = jsonObjectInit.optJSONObject("functionParams");
        aVar.f37587c = jsonObjectInit.optString("success");
        aVar.f37588d = jsonObjectInit.optString("fail");
        return aVar;
    }

    /* renamed from: b */
    public void m23908b(JSONObject jSONObject, a aVar, InterfaceC3405Ga interfaceC3405Ga) {
        C3337Ce c3337Ce = new C3337Ce();
        try {
            String string = jSONObject.getString("permission");
            c3337Ce.m17943b("permission", string);
            if (C3647U1.m19836d(this.f37584a, string)) {
                c3337Ce.m17943b("status", String.valueOf(C3647U1.m19834c(this.f37584a, string)));
                interfaceC3405Ga.mo18430a(true, aVar.f37587c, c3337Ce);
            } else {
                c3337Ce.m17943b("status", f37583l);
                interfaceC3405Ga.mo18430a(false, aVar.f37588d, c3337Ce);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            c3337Ce.m17943b("errMsg", e.getMessage());
            interfaceC3405Ga.mo18430a(false, aVar.f37588d, c3337Ce);
        }
    }

    /* renamed from: a */
    public void m23906a(String str, InterfaceC3405Ga interfaceC3405Ga) throws Exception {
        a m23905a = m23905a(str);
        if (f37574c.equals(m23905a.f37585a)) {
            m23907a(m23905a.f37586b, m23905a, interfaceC3405Ga);
            return;
        }
        if (f37575d.equals(m23905a.f37585a)) {
            m23908b(m23905a.f37586b, m23905a, interfaceC3405Ga);
            return;
        }
        Logger.m24169i(f37573b, "PermissionsJSAdapter unhandled API request " + str);
    }

    /* renamed from: a */
    public void m23907a(JSONObject jSONObject, a aVar, InterfaceC3405Ga interfaceC3405Ga) {
        C3337Ce c3337Ce = new C3337Ce();
        try {
            c3337Ce.m17940a(f37576e, C3647U1.m19829a(this.f37584a, jSONObject.getJSONArray(f37576e)));
            interfaceC3405Ga.mo18430a(true, aVar.f37587c, c3337Ce);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            Logger.m24169i(f37573b, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e.getMessage());
            c3337Ce.m17943b("errMsg", e.getMessage());
            interfaceC3405Ga.mo18430a(false, aVar.f37588d, c3337Ce);
        }
    }
}
