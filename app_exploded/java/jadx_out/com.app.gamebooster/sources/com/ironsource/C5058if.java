package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C5115lf;
import com.ironsource.InterfaceC3678Ve;
import com.ironsource.InterfaceC5363u7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.if */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5058if implements InterfaceC5077jf {
    /* renamed from: b */
    private final InterfaceC3678Ve m22065b(Context context, InterfaceC4922bf interfaceC4922bf, C3589Qe c3589Qe) {
        InterfaceC3678Ve m22063a = m22063a(context, interfaceC4922bf, c3589Qe);
        if (m22063a instanceof InterfaceC3678Ve.a) {
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
            C5115lf mo21126a = interfaceC4922bf.mo21126a(context, c3589Qe.m19418d());
            if (mo21126a != null && mo21126a.m22344q()) {
                InterfaceC3678Ve.b bVar = new InterfaceC3678Ve.b(new C3606Re(mo21126a));
                IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(c3589Qe.m19418d(), c3589Qe.m19420f());
                IronSourceLoggerManager.getLogger().log(ironSourceTag, buildUsingCachedConfigurationError + ": " + bVar.m19986b(), 1);
                interfaceC4922bf.mo21135b();
                return bVar;
            }
        }
        return m22063a;
    }

    @Override // com.ironsource.InterfaceC5077jf
    /* renamed from: a */
    public void mo22066a(Context context, C3589Qe c3589Qe, InterfaceC4922bf interfaceC4922bf, InterfaceC3553Oe interfaceC3553Oe) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c3589Qe, "request");
        AbstractC10379bz0.m10865q(interfaceC4922bf, "tools");
        AbstractC10379bz0.m10865q(interfaceC3553Oe, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        String m19420f = c3589Qe.m19420f();
        if (m19420f == null) {
            m19420f = "";
        }
        interfaceC4922bf.mo21134a("userId", m19420f);
        interfaceC4922bf.mo21134a("appKey", c3589Qe.m19418d());
        interfaceC4922bf.mo21148i().m23145i(c3589Qe.m19420f());
        interfaceC4922bf.mo21147h();
        InterfaceC3678Ve m22065b = m22065b(context, interfaceC4922bf, c3589Qe);
        if (m22065b instanceof InterfaceC3678Ve.b) {
            interfaceC3553Oe.mo18645a(new C3427He(((InterfaceC3678Ve.b) m22065b).m19986b()));
        } else {
            if (!(m22065b instanceof InterfaceC3678Ve.a)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3553Oe.mo18646a(((InterfaceC3678Ve.a) m22065b).m19982b());
        }
    }

    /* renamed from: a */
    private final InterfaceC3678Ve m22063a(Context context, InterfaceC4922bf interfaceC4922bf, C3589Qe c3589Qe) {
        C3463Je c3463Je;
        try {
            String mo21139c = interfaceC4922bf.mo21139c(context);
            if (TextUtils.isEmpty(mo21139c)) {
                mo21139c = interfaceC4922bf.mo21127a(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str = mo21139c;
            C5366ua mo21138c = interfaceC4922bf.mo21138c();
            String m23159a = C5203nf.m23159a(context, c3589Qe.m19418d(), c3589Qe.m19420f(), str, null, true, mo21138c != null ? mo21138c.m24389f() : null, false);
            String jSONObject = C5440y9.m24804a().toString();
            AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
            InterfaceC5363u7 m23672a = C5290s7.m23672a(m23159a, jSONObject);
            if (m23672a instanceof InterfaceC5363u7.a) {
                IronLog.INTERNAL.warning("HTTP init request failed: " + ((InterfaceC5363u7.a) m23672a).mo24354a());
                return new InterfaceC3678Ve.a(m22062a((InterfaceC5363u7.a) m23672a));
            }
            if (m23672a instanceof InterfaceC5363u7.b) {
                String m24369d = ((InterfaceC5363u7.b) m23672a).m24369d();
                if (interfaceC4922bf.mo21143d()) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("encrypt");
                    JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(m24369d);
                    String optString = jsonObjectInit.optString(C5115lf.f35640n);
                    if (TextUtils.isEmpty(optString)) {
                        ironLog.warning("encryptedResponse is empty - return null");
                        return new InterfaceC3678Ve.a(new C3463Je(C3463Je.f28779g, C3535Ne.f29038h));
                    }
                    boolean optBoolean = jsonObjectInit.optBoolean("compression", false);
                    AbstractC10379bz0.m10862n(optString);
                    m24369d = m22064a(optString, optBoolean);
                    if (TextUtils.isEmpty(m24369d)) {
                        ironLog.warning("encoded response invalid - return null");
                        interfaceC4922bf.mo21146g();
                        return new InterfaceC3678Ve.a(new C3463Je(C3463Je.f28778f, C3535Ne.f29037g));
                    }
                }
                C5115lf c5115lf = new C5115lf(context, c3589Qe.m19418d(), c3589Qe.m19420f(), m24369d);
                c5115lf.m22333a(C5115lf.a.SERVER);
                if (!c5115lf.m22344q()) {
                    IronLog.INTERNAL.warning("response invalid - return null");
                    String m22335e = c5115lf.m22335e();
                    if (m22335e == null) {
                        m22335e = "Unknown";
                    }
                    return new InterfaceC3678Ve.a(new C3463Je(C3463Je.f28777e, m22335e));
                }
                return new InterfaceC3678Ve.b(new C3606Re(c5115lf));
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.warning("exception = " + e);
            if (e instanceof JSONException) {
                c3463Je = new C3463Je(C3463Je.f28777e, "serverResponseIsNotValid");
            } else {
                c3463Je = new C3463Je(510, "internal error");
            }
            return new InterfaceC3678Ve.a(c3463Je);
        }
    }

    /* renamed from: a */
    private final String m22064a(String str, boolean z) {
        if (z) {
            String m21307d = C4936ca.m21307d(C3292A5.m17585b().m17587c(), str);
            AbstractC10379bz0.m10862n(m21307d);
            return m21307d;
        }
        String m21304b = C4936ca.m21304b(C3292A5.m17585b().m17587c(), str);
        AbstractC10379bz0.m10862n(m21304b);
        return m21304b;
    }

    /* renamed from: a */
    private final C3463Je m22062a(InterfaceC5363u7.a aVar) {
        return new C3463Je(aVar.mo24355b() ? C3463Je.f28776d : C3463Je.f28780h, aVar.mo24354a());
    }
}
