package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.pf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5241pf {

    /* renamed from: a */
    private C5232p6 f37024a;

    /* renamed from: com.ironsource.pf$a */
    public final class a extends RunnableC5222of {
        public a() {
        }

        @Override // com.ironsource.RunnableC5222of, java.lang.Runnable
        public void run() {
            JSONObject m23043b = IronSourceUtils.m23043b(false);
            try {
                m23043b.put("duration", m23349a());
            } catch (JSONException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error(e.toString());
            }
            C5462zd.f38386P.mo17760a(new C3526N5(EnumC3544O5.f29336g, m23043b));
        }
    }

    /* renamed from: a */
    public final void m23418a(InterfaceC3294A7 interfaceC3294A7) {
        AbstractC10379bz0.m10865q(interfaceC3294A7, "applicationLifecycleService");
        this.f37024a = new C5232p6(interfaceC3294A7, new a());
    }
}
