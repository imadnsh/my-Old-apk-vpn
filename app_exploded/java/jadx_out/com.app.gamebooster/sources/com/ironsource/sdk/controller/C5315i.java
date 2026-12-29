package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.C3337Ce;
import com.ironsource.C4957dc;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3405Ga;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5315i {

    /* renamed from: c */
    private static final String f37491c = "i";

    /* renamed from: d */
    private static final String f37492d = "getDeviceData";

    /* renamed from: e */
    private static final String f37493e = "deviceDataFunction";

    /* renamed from: f */
    private static final String f37494f = "deviceDataParams";

    /* renamed from: g */
    private static final String f37495g = "success";

    /* renamed from: h */
    private static final String f37496h = "fail";

    /* renamed from: a */
    private Context f37497a;

    /* renamed from: b */
    private final InterfaceC3528N7 f37498b = C4957dc.m21521o0().mo20255a();

    /* renamed from: com.ironsource.sdk.controller.i$a */
    public static class a {

        /* renamed from: a */
        String f37499a;

        /* renamed from: b */
        JSONObject f37500b;

        /* renamed from: c */
        String f37501c;

        /* renamed from: d */
        String f37502d;

        public /* synthetic */ a(int i) {
            this();
        }

        private a() {
        }
    }

    public C5315i(Context context) {
        this.f37497a = context;
    }

    /* renamed from: a */
    public void m23884a(String str, InterfaceC3405Ga interfaceC3405Ga) throws Exception {
        a m23883a = m23883a(str);
        if (f37492d.equals(m23883a.f37499a)) {
            interfaceC3405Ga.mo18430a(true, m23883a.f37501c, m23882a());
            return;
        }
        Logger.m24169i(f37491c, "unhandled API request " + str);
    }

    /* renamed from: a */
    private C3337Ce m23882a() {
        C3337Ce c3337Ce = new C3337Ce();
        c3337Ce.m17943b(SDKUtils.encodeString(C5126m4.j.f36048i0), SDKUtils.encodeString(String.valueOf(this.f37498b.mo19148j())));
        c3337Ce.m17943b(SDKUtils.encodeString(C5126m4.j.f36050j0), SDKUtils.encodeString(String.valueOf(this.f37498b.mo19164r(this.f37497a))));
        c3337Ce.m17943b(SDKUtils.encodeString(C5126m4.j.f36052k0), SDKUtils.encodeString(String.valueOf(this.f37498b.mo19114D(this.f37497a))));
        c3337Ce.m17943b(SDKUtils.encodeString(C5126m4.j.f36054l0), SDKUtils.encodeString(String.valueOf(this.f37498b.mo19115E(this.f37497a))));
        c3337Ce.m17943b(SDKUtils.encodeString(C5126m4.j.f36056m0), SDKUtils.encodeString(String.valueOf(this.f37498b.mo19140f(this.f37497a))));
        c3337Ce.m17943b(SDKUtils.encodeString(C5126m4.j.f36058n0), SDKUtils.encodeString(String.valueOf(this.f37498b.mo19146i(this.f37497a))));
        return c3337Ce;
    }

    /* renamed from: a */
    private a m23883a(String str) throws JSONException {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
        a aVar = new a(0);
        aVar.f37499a = jsonObjectInit.optString(f37493e);
        aVar.f37500b = jsonObjectInit.optJSONObject(f37494f);
        aVar.f37501c = jsonObjectInit.optString("success");
        aVar.f37502d = jsonObjectInit.optString("fail");
        return aVar;
    }
}
