package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C3751Zf;
import com.ironsource.C5082k1;
import com.ironsource.InterfaceC4916b9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5181u implements InterfaceC4916b9.b {

    /* renamed from: a */
    protected AbstractAdapter f36616a;

    /* renamed from: b */
    protected C5082k1 f36617b;

    /* renamed from: c */
    private boolean f36618c;

    /* renamed from: d */
    protected JSONObject f36619d;

    /* renamed from: e */
    protected String f36620e;

    /* renamed from: f */
    protected int f36621f;

    /* renamed from: g */
    protected Long f36622g = null;

    public AbstractC5181u(C5082k1 c5082k1, AbstractAdapter abstractAdapter) {
        this.f36617b = c5082k1;
        this.f36616a = abstractAdapter;
        this.f36619d = c5082k1.m22140c();
    }

    /* renamed from: a */
    public abstract IronSource.EnumC5137a m23000a();

    /* renamed from: a */
    public void m23002a(boolean z) {
        this.f36618c = z;
    }

    @Override // com.ironsource.InterfaceC4916b9.b
    /* renamed from: b */
    public int mo21202b() {
        return this.f36617b.m22142e();
    }

    @Override // com.ironsource.InterfaceC4916b9.b
    /* renamed from: c */
    public String mo21203c() {
        return this.f36617b.m22143f();
    }

    /* renamed from: d */
    public Long m23005d() {
        return this.f36622g;
    }

    /* renamed from: e */
    public String m23006e() {
        return m23009h() + " " + hashCode();
    }

    /* renamed from: f */
    public int m23007f() {
        return this.f36617b.m22141d();
    }

    /* renamed from: g */
    public boolean m23008g() {
        return this.f36618c;
    }

    /* renamed from: h */
    public String m23009h() {
        return this.f36617b.m22145h().isMultipleInstances() ? this.f36617b.m22145h().getProviderTypeForReflection() : this.f36617b.m22145h().getProviderName();
    }

    /* renamed from: i */
    public String m23010i() {
        return this.f36617b.m22144g();
    }

    /* renamed from: j */
    public abstract String m23011j();

    /* renamed from: k */
    public int m23012k() {
        return 1;
    }

    /* renamed from: l */
    public Map<String, Object> m23013l() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f36616a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f36616a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put("spId", this.f36617b.m22146i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f36617b.m22138a());
            hashMap.put("instanceType", Integer.valueOf(m23016o() ? 2 : 1));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m23012k()));
            if (!TextUtils.isEmpty(this.f36620e)) {
                hashMap.put("dynamicDemandSource", this.f36620e);
            }
            return hashMap;
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + mo21203c() + ")", th);
            return hashMap;
        }
    }

    /* renamed from: m */
    public int m23014m() {
        return this.f36621f;
    }

    /* renamed from: n */
    public boolean m23015n() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !this.f36616a.isUsingActivityBeforeImpression(C3751Zf.m20366a(m23000a()))) {
                return false;
            }
            ironLog.verbose(mo21203c() + " - is using activity before impression and activity is null");
            return true;
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            m23003b("Exception while calling adapter.isUsingActivityBeforeImpression() - " + th.getLocalizedMessage());
            return true;
        }
    }

    /* renamed from: o */
    public boolean m23016o() {
        return this.f36617b.m22147j();
    }

    /* renamed from: p */
    public void m23017p() {
        this.f36616a = null;
    }

    /* renamed from: q */
    public boolean m23018q() {
        if (m23015n()) {
            return false;
        }
        return m23016o() || m23019r();
    }

    /* renamed from: r */
    public boolean m23019r() {
        return this.f36617b.m22148k();
    }

    /* renamed from: a */
    public void m23001a(String str) {
        m22999a(str, 0);
    }

    /* renamed from: b */
    public void m23003b(String str) {
        m22999a(str, 3);
    }

    /* renamed from: c */
    public void m23004c(String str) {
        this.f36620e = C5142d.m22568b().m22577c(str);
    }

    /* renamed from: a */
    private void m22999a(String str, int i) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, m23011j() + " " + mo21203c() + " : " + str, i);
    }
}
