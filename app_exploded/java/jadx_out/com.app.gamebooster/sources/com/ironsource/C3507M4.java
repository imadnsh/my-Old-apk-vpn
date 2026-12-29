package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.M4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3507M4 {

    /* renamed from: c */
    private static final String f28956c = "M4";

    /* renamed from: d */
    private static final String f28957d = "setSharedSignal";

    /* renamed from: e */
    private static final String f28958e = "getSharedSignal";

    /* renamed from: f */
    private static final String f28959f = "functionName";

    /* renamed from: g */
    private static final String f28960g = "functionParams";

    /* renamed from: h */
    private static final String f28961h = "success";

    /* renamed from: i */
    private static final String f28962i = "fail";

    /* renamed from: a */
    private final Context f28963a;

    /* renamed from: b */
    C3489L4 f28964b;

    /* renamed from: com.ironsource.M4$a */
    public static class a {

        /* renamed from: a */
        String f28965a;

        /* renamed from: b */
        JSONObject f28966b;

        /* renamed from: c */
        String f28967c;

        /* renamed from: d */
        String f28968d;

        private a() {
        }

        /* renamed from: a */
        public static a m19021a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.f28965a = jSONObject.optString("functionName");
            aVar.f28966b = jSONObject.optJSONObject("functionParams");
            aVar.f28967c = jSONObject.optString("success");
            aVar.f28968d = jSONObject.optString("fail");
            return aVar;
        }
    }

    public C3507M4(Context context, C3489L4 c3489l4) {
        this.f28963a = context;
        this.f28964b = c3489l4;
    }

    /* renamed from: a */
    private a m19016a(String str) throws JSONException {
        return a.m19021a(IronSourceNetworkBridge.jsonObjectInit(str));
    }

    /* renamed from: b */
    private void m19019b(Context context, a aVar, InterfaceC3405Ga interfaceC3405Ga) {
        C3337Ce c3337Ce = new C3337Ce();
        JSONObject jSONObject = aVar.f28966b;
        this.f28964b.mo18937a(context, EnumC3471K4.m18791a(jSONObject.optString("source")), jSONObject.optString("key"), jSONObject.optString("data"));
        interfaceC3405Ga.mo18430a(true, aVar.f28967c, c3337Ce);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[Catch: Exception -> 0x0022, TRY_LEAVE, TryCatch #0 {Exception -> 0x0022, blocks: (B:3:0x0006, B:11:0x0033, B:14:0x0039, B:15:0x004a, B:16:0x004b, B:18:0x0018, B:21:0x0024), top: B:2:0x0006 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m19020a(java.lang.String r7, com.ironsource.InterfaceC3405Ga r8) throws java.lang.Exception {
        /*
            r6 = this;
            java.lang.String r0 = "unsupported API: "
            com.ironsource.M4$a r1 = r6.m19016a(r7)
            java.lang.String r2 = r1.f28965a     // Catch: java.lang.Exception -> L22
            int r3 = r2.hashCode()     // Catch: java.lang.Exception -> L22
            r4 = 576059875(0x2255f9e3, float:2.8999172E-18)
            r5 = 1
            if (r3 == r4) goto L24
            r4 = 1486812399(0x589ef4ef, float:1.39819855E15)
            if (r3 == r4) goto L18
            goto L2e
        L18:
            java.lang.String r3 = "setSharedSignal"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> L22
            if (r2 == 0) goto L2e
            r2 = 0
            goto L2f
        L22:
            r7 = move-exception
            goto L51
        L24:
            java.lang.String r3 = "getSharedSignal"
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> L22
            if (r2 == 0) goto L2e
            r2 = r5
            goto L2f
        L2e:
            r2 = -1
        L2f:
            if (r2 == 0) goto L4b
            if (r2 != r5) goto L39
            android.content.Context r7 = r6.f28963a     // Catch: java.lang.Exception -> L22
            r6.m19017a(r7, r1, r8)     // Catch: java.lang.Exception -> L22
            return
        L39:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException     // Catch: java.lang.Exception -> L22
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L22
            r3.<init>(r0)     // Catch: java.lang.Exception -> L22
            r3.append(r7)     // Catch: java.lang.Exception -> L22
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Exception -> L22
            r2.<init>(r7)     // Catch: java.lang.Exception -> L22
            throw r2     // Catch: java.lang.Exception -> L22
        L4b:
            android.content.Context r7 = r6.f28963a     // Catch: java.lang.Exception -> L22
            r6.m19019b(r7, r1, r8)     // Catch: java.lang.Exception -> L22
            return
        L51:
            r6.m19018a(r1, r8, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3507M4.m19020a(java.lang.String, com.ironsource.Ga):void");
    }

    /* renamed from: a */
    private void m19017a(Context context, a aVar, InterfaceC3405Ga interfaceC3405Ga) {
        C3337Ce c3337Ce = new C3337Ce();
        JSONObject jSONObject = aVar.f28966b;
        c3337Ce.m17943b("data", this.f28964b.mo18936a(context, EnumC3471K4.m18791a(jSONObject.optString("source")), jSONObject.optString("key")));
        interfaceC3405Ga.mo18430a(true, aVar.f28967c, c3337Ce);
    }

    /* renamed from: a */
    private void m19018a(a aVar, InterfaceC3405Ga interfaceC3405Ga, Exception exc) {
        C3327C4.m17884d().m17887a(exc);
        String message = exc.getMessage();
        Logger.m24169i(f28956c, aVar.f28965a + " exception " + message);
        C3337Ce c3337Ce = new C3337Ce();
        if (TextUtils.isEmpty(message)) {
            message = "Unknown error";
        }
        c3337Ce.m17943b("error", message);
        interfaceC3405Ga.mo18430a(false, aVar.f28968d, c3337Ce);
    }
}
