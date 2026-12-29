package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.InterfaceC12816qv0;

/* renamed from: com.ironsource.Y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3717Y implements InterfaceC3699X {

    /* renamed from: a */
    private final InterfaceC3479Kc f30201a;

    /* renamed from: com.ironsource.Y$a */
    public static final class a implements InterfaceC5056id {

        /* renamed from: a */
        final /* synthetic */ C5273r9 f30202a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC12816qv0 f30203b;

        public a(C5273r9 c5273r9, InterfaceC12816qv0 interfaceC12816qv0) {
            this.f30202a = c5273r9;
            this.f30203b = interfaceC12816qv0;
        }

        @Override // com.ironsource.InterfaceC5056id
        public void onFail(C3403G8 c3403g8) {
            AbstractC10379bz0.m10865q(c3403g8, "error");
            IronLog.ADAPTER_API.verbose("initSDKWithNetworkConfigurations error: " + c3403g8);
            this.f30203b.onInitFailed(C3472K5.f28828a.m18803a(new IronSourceError(c3403g8.m18424a(), c3403g8.m18425b())));
        }

        @Override // com.ironsource.InterfaceC5056id
        public void onSuccess() {
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations success");
            InterfaceC3681W m23563e = this.f30202a.m23563e();
            ironLog.verbose("controllerURL = " + (m23563e != null ? m23563e.mo19998a() : null));
            InterfaceC3681W m23563e2 = this.f30202a.m23563e();
            ironLog.verbose("controllerConfig = " + (m23563e2 != null ? m23563e2.mo19999b() : null));
            InterfaceC3681W m23563e3 = this.f30202a.m23563e();
            ironLog.verbose("debugMode = " + (m23563e3 != null ? Integer.valueOf(m23563e3.mo20000c()) : null));
            ironLog.verbose("applicationKey = " + this.f30202a.m23562d());
            ironLog.verbose("userId = " + this.f30202a.m23566h());
            this.f30203b.onInitSuccess();
        }
    }

    public C3717Y(InterfaceC3479Kc interfaceC3479Kc) {
        AbstractC10379bz0.m10865q(interfaceC3479Kc, "networkInitApi");
        this.f30201a = interfaceC3479Kc;
    }

    @Override // com.ironsource.InterfaceC3699X
    /* renamed from: a */
    public void mo20150a(Context context, C5273r9 c5273r9, InterfaceC12816qv0 interfaceC12816qv0) {
        JSONObject mo19999b;
        String mo19998a;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c5273r9, "initConfig");
        AbstractC10379bz0.m10865q(interfaceC12816qv0, "initListener");
        InterfaceC3479Kc interfaceC3479Kc = this.f30201a;
        InterfaceC3681W m23563e = c5273r9.m23563e();
        interfaceC3479Kc.mo18887a(m23563e != null ? m23563e.mo20000c() : 0);
        InterfaceC3681W m23563e2 = c5273r9.m23563e();
        if (m23563e2 != null && (mo19998a = m23563e2.mo19998a()) != null) {
            this.f30201a.mo18891b(mo19998a);
        }
        InterfaceC3681W m23563e3 = c5273r9.m23563e();
        if (m23563e3 != null && (mo19999b = m23563e3.mo19999b()) != null) {
            InterfaceC3479Kc interfaceC3479Kc2 = this.f30201a;
            String jSONObject = mo19999b.toString();
            AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
            interfaceC3479Kc2.mo18890a(jSONObject);
        }
        Map<String, String> m18647a = new C3443Ic().m18647a();
        this.f30201a.mo18889a(new a(c5273r9, interfaceC12816qv0));
        this.f30201a.mo18888a(context, c5273r9.m23562d(), c5273r9.m23566h(), m18647a);
    }
}
