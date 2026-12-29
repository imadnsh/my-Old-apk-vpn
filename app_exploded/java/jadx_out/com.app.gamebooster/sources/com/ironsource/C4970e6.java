package com.ironsource;

import android.content.Context;
import com.ironsource.C5126m4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.e6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4970e6 implements InterfaceC5037hd {

    /* renamed from: a */
    private boolean f34926a = true;

    /* renamed from: b */
    private String f34927b = C4992f6.f35047j;

    /* renamed from: com.ironsource.e6$a */
    public static final class a implements InterfaceC5344t7 {
        @Override // com.ironsource.InterfaceC5344t7
        /* renamed from: a */
        public void mo21577a(boolean z) {
            if (z) {
                return;
            }
            IronLog.API.error("failed to send impression data");
        }
    }

    /* renamed from: b */
    private final JSONObject m21572b() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(C5199nb.f36730o, "android");
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        if (applicationContext != null) {
            jsonObjectInit.put("deviceType", IronSourceUtils.m23038b(applicationContext));
            C5072ja m23055d = IronSourceUtils.m23055d(applicationContext);
            if (m23055d != null) {
                jsonObjectInit.put("advId", m23055d.m22107c());
                jsonObjectInit.put("advIdType", m23055d.m22108d());
            }
        }
        String m22928h = C5176p.m22887g().m22928h();
        if (m22928h != null) {
            jsonObjectInit.put(C5126m4.j.f36043g, m22928h);
        }
        return jsonObjectInit;
    }

    @Override // com.ironsource.InterfaceC5037hd
    /* renamed from: a */
    public void mo21573a() {
    }

    @Override // com.ironsource.InterfaceC5037hd
    /* renamed from: g */
    public void mo21576g(String str) {
    }

    /* renamed from: a */
    public final void m21574a(String str, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(str, "dataSource");
        AbstractC10379bz0.m10865q(jSONObject, "impressionData");
        if (!this.f34926a) {
            IronLog.INTERNAL.verbose("disabled from server");
            return;
        }
        try {
            JSONObject m21572b = m21572b();
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            jsonObjectInit.putOpt("externalMediationSource", str);
            jsonObjectInit.putOpt("externalMediationData", jSONObject);
            jsonObjectInit.putOpt("clientParams", m21572b);
            IronLog.API.info("impressionData: " + jsonObjectInit);
            C5290s7.m23680a(this.f34927b, jsonObjectInit.toString(), new a());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.API.error("exception " + e.getMessage() + " sending impression data");
        }
    }

    @Override // com.ironsource.InterfaceC5037hd
    /* renamed from: a */
    public void mo21575a(List<IronSource.EnumC5137a> list, boolean z, C4949d4 c4949d4) {
        if (c4949d4 != null) {
            C3611S1 m21362b = c4949d4.m21362b();
            C4928c2 m19528f = m21362b != null ? m21362b.m19528f() : null;
            AbstractC10379bz0.m10862n(m19528f);
            this.f34926a = m19528f.m21281m();
            this.f34927b = c4949d4.m21362b().m19528f().m21272d();
        }
    }
}
