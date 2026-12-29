package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C5082k1;
import com.ironsource.C5293sa;
import com.ironsource.adapters.ironsource.IronSourceLoadParameters;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.demandOnly.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5156m {

    /* renamed from: a */
    protected AbstractAdapter f36339a;

    /* renamed from: b */
    protected C5082k1 f36340b;

    /* renamed from: c */
    protected JSONObject f36341c;

    /* renamed from: d */
    private a f36342d;

    /* renamed from: e */
    private Timer f36343e;

    /* renamed from: f */
    long f36344f;

    /* renamed from: g */
    protected String f36345g;

    /* renamed from: h */
    protected JSONObject f36346h;

    /* renamed from: i */
    protected List<String> f36347i;

    /* renamed from: j */
    protected String f36348j;

    /* renamed from: k */
    private final Object f36349k = new Object();

    /* renamed from: l */
    private final Object f36350l = new Object();

    /* renamed from: m */
    protected final IronSource.EnumC5137a f36351m;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.m$a */
    public enum a {
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS
    }

    public C5156m(C5082k1 c5082k1, AbstractAdapter abstractAdapter) {
        this.f36340b = c5082k1;
        this.f36351m = c5082k1.m22139b();
        this.f36339a = abstractAdapter;
        JSONObject m22140c = c5082k1.m22140c();
        this.f36341c = m22140c;
        try {
            m22140c.put(IronSourceLoadParameters.Constants.DEMAND_ONLY, true);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
        }
        this.f36342d = a.NOT_LOADED;
        this.f36343e = null;
        this.f36345g = "";
        this.f36346h = null;
        this.f36347i = new ArrayList();
    }

    /* renamed from: a */
    public boolean m22686a(a aVar, a aVar2) {
        synchronized (this.f36349k) {
            try {
                if (this.f36342d != aVar) {
                    return false;
                }
                m22687b(aVar2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m22687b(a aVar) {
        IronLog.INTERNAL.verbose("DemandOnlySmash " + this.f36340b.m22143f() + ": current state=" + this.f36342d + ", new state=" + aVar);
        synchronized (this.f36349k) {
            this.f36342d = aVar;
        }
    }

    /* renamed from: f */
    public C5082k1 m22689f() {
        return this.f36340b;
    }

    /* renamed from: g */
    public String m22690g() {
        return this.f36345g;
    }

    /* renamed from: h */
    public String m22691h() {
        return this.f36340b.m22143f();
    }

    /* renamed from: i */
    public int m22692i() {
        return this.f36340b.m22141d();
    }

    /* renamed from: j */
    public Map<String, Object> mo22620j() {
        HashMap hashMap = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f36339a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f36339a;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            hashMap.put("spId", this.f36340b.m22146i());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f36340b.m22138a());
            hashMap.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            hashMap.put("instanceType", Integer.valueOf(this.f36340b.m22141d()));
            if (!TextUtils.isEmpty(this.f36345g)) {
                hashMap.put("auctionId", this.f36345g);
            }
            JSONObject jSONObject = this.f36346h;
            if (jSONObject != null && jSONObject.length() > 0) {
                hashMap.put("genericParams", this.f36346h);
            }
            if (!TextUtils.isEmpty(this.f36348j)) {
                hashMap.put("dynamicDemandSource", this.f36348j);
            }
            if (m22697o()) {
                hashMap.put("isOneFlow", 1);
            }
            return hashMap;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + m22691h() + ")", e);
            return hashMap;
        }
    }

    /* renamed from: k */
    public String m22693k() {
        a aVar = this.f36342d;
        return aVar == null ? "null" : aVar.toString();
    }

    /* renamed from: l */
    public String m22694l() {
        return this.f36340b.m22146i();
    }

    /* renamed from: m */
    public List<String> m22695m() {
        return this.f36347i;
    }

    /* renamed from: n */
    public boolean m22696n() {
        return this.f36340b.m22147j();
    }

    /* renamed from: o */
    public boolean m22697o() {
        return this.f36341c.optBoolean("isOneFlow", false);
    }

    /* renamed from: p */
    public void m22698p() {
        synchronized (this.f36350l) {
            try {
                Timer timer = this.f36343e;
                if (timer != null) {
                    timer.cancel();
                    this.f36343e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public a m22679a(a[] aVarArr, a aVar) {
        a aVar2;
        synchronized (this.f36349k) {
            try {
                aVar2 = this.f36342d;
                if (Arrays.asList(aVarArr).contains(this.f36342d)) {
                    m22687b(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar2;
    }

    /* renamed from: b */
    public void m22688b(String str) {
        this.f36348j = C5142d.m22568b().m22577c(str);
    }

    /* renamed from: a */
    public boolean m22685a(a aVar) {
        boolean z;
        synchronized (this.f36349k) {
            z = this.f36342d == aVar;
        }
        return z;
    }

    /* renamed from: a */
    public void m22684a(boolean z) {
        try {
            this.f36341c.put("isOneFlow", z);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.verbose("Can't set isOneFlow = " + z + ". Error: " + e.getMessage());
        }
    }

    /* renamed from: a */
    public void m22682a(TimerTask timerTask) {
        synchronized (this.f36350l) {
            m22698p();
            Timer timer = new Timer();
            this.f36343e = timer;
            timer.schedule(timerTask, this.f36344f);
        }
    }

    /* renamed from: a */
    public void m22680a(String str) {
        this.f36345g = str;
    }

    /* renamed from: a */
    public void m22683a(JSONObject jSONObject) {
        this.f36346h = jSONObject;
    }

    /* renamed from: a */
    public void m22681a(List<String> list, String str, int i, String str2, String str3) {
        Iterator it = ((List) C5293sa.m23703a((ArrayList) list, new ArrayList())).iterator();
        while (it.hasNext()) {
            String str4 = str;
            int i2 = i;
            C5142d.m22568b().m22574a(str3, str4, C5142d.m22568b().m22572a((String) it.next(), str4, i2, str2, "", "", "", ""));
            str = str4;
            i = i2;
        }
    }
}
