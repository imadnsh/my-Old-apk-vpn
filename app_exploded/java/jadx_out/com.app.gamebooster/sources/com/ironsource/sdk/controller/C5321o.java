package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C3337Ce;
import com.ironsource.C4939cd;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5321o {

    /* renamed from: c */
    private static final String f37546c = "o";

    /* renamed from: d */
    private static final String f37547d = "activate";

    /* renamed from: e */
    private static final String f37548e = "startSession";

    /* renamed from: f */
    private static final String f37549f = "finishSession";

    /* renamed from: g */
    private static final String f37550g = "impressionOccurred";

    /* renamed from: h */
    private static final String f37551h = "getOmidData";

    /* renamed from: i */
    private static final String f37552i = "omidFunction";

    /* renamed from: j */
    private static final String f37553j = "omidParams";

    /* renamed from: k */
    private static final String f37554k = "success";

    /* renamed from: l */
    private static final String f37555l = "fail";

    /* renamed from: m */
    private static final String f37556m = "%s | unsupported OMID API";

    /* renamed from: a */
    private final Context f37557a;

    /* renamed from: b */
    private final C4939cd f37558b = new C4939cd();

    /* renamed from: com.ironsource.sdk.controller.o$a */
    public static class a {

        /* renamed from: a */
        String f37559a;

        /* renamed from: b */
        JSONObject f37560b;

        /* renamed from: c */
        String f37561c;

        /* renamed from: d */
        String f37562d;

        public /* synthetic */ a(int i) {
            this();
        }

        private a() {
        }
    }

    public C5321o(Context context) {
        this.f37557a = context;
    }

    /* renamed from: a */
    public void m23898a(String str, InterfaceC3405Ga interfaceC3405Ga) throws Exception {
        char c;
        a m23897a = m23897a(str);
        C3337Ce c3337Ce = new C3337Ce();
        JSONObject jSONObject = m23897a.f37560b;
        if (jSONObject != null) {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                c3337Ce.m17943b("adViewId", optString);
            }
        }
        try {
            String str2 = m23897a.f37559a;
            switch (str2.hashCode()) {
                case -1655974669:
                    if (str2.equals("activate")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -984459207:
                    if (str2.equals(f37551h)) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 70701699:
                    if (str2.equals(f37549f)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1208109646:
                    if (str2.equals(f37550g)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1850541012:
                    if (str2.equals(f37548e)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                this.f37558b.m21315a(this.f37557a);
                c3337Ce = this.f37558b.m21314a();
            } else if (c == 1) {
                this.f37558b.m21319d(m23897a.f37560b);
            } else if (c == 2) {
                this.f37558b.m21317b(m23897a.f37560b);
            } else if (c == 3) {
                this.f37558b.m21318c(m23897a.f37560b);
            } else {
                if (c != 4) {
                    throw new IllegalArgumentException(m23897a.f37559a + " | unsupported OMID API");
                }
                c3337Ce = this.f37558b.m21314a();
            }
            interfaceC3405Ga.mo18430a(true, m23897a.f37561c, c3337Ce);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            c3337Ce.m17943b("errMsg", e.getMessage());
            Logger.m24169i(f37546c, "OMIDJSAdapter " + m23897a.f37559a + " Exception: " + e.getMessage());
            interfaceC3405Ga.mo18430a(false, m23897a.f37562d, c3337Ce);
        }
    }

    /* renamed from: a */
    private a m23897a(String str) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
        a aVar = new a(0);
        aVar.f37559a = jsonObjectInit.optString(f37552i);
        aVar.f37560b = jsonObjectInit.optJSONObject(f37553j);
        aVar.f37561c = jsonObjectInit.optString("success");
        aVar.f37562d = jsonObjectInit.optString("fail");
        return aVar;
    }
}
