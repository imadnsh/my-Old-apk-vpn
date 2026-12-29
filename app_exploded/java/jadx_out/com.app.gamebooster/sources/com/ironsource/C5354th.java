package com.ironsource;

import android.content.Context;
import com.ironsource.C3385F8;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.th */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5354th {

    /* renamed from: a */
    private final String f37937a;

    /* renamed from: b */
    private Context f37938b;

    /* renamed from: c */
    private C5230p4 f37939c;

    /* renamed from: d */
    private C5067j5 f37940d;

    /* renamed from: e */
    private int f37941e;

    /* renamed from: f */
    private C5361u5 f37942f;

    /* renamed from: g */
    private int f37943g;

    /* renamed from: h */
    private int f37944h;

    /* renamed from: i */
    private final String f37945i = "th";

    /* renamed from: j */
    private a f37946j;

    /* renamed from: com.ironsource.th$a */
    public enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public C5354th(Context context, C5230p4 c5230p4, C5067j5 c5067j5, int i, C5361u5 c5361u5, String str) {
        a m24312h = m24312h();
        this.f37946j = m24312h;
        if (m24312h != a.NOT_ALLOWED) {
            this.f37938b = context;
            this.f37939c = c5230p4;
            this.f37940d = c5067j5;
            this.f37941e = i;
            this.f37942f = c5361u5;
            this.f37943g = 0;
        }
        this.f37937a = str;
    }

    /* renamed from: h */
    private a m24312h() {
        this.f37944h = FeaturesManager.getInstance().getInitRecoverTrials();
        Logger.m24169i(this.f37945i, "getInitialState mMaxAllowedTrials: " + this.f37944h);
        if (this.f37944h > 0) {
            return a.NOT_RECOVERED;
        }
        Logger.m24169i(this.f37945i, "recovery is not allowed by config");
        return a.NOT_ALLOWED;
    }

    /* renamed from: j */
    private void m24313j() {
        if (this.f37943g != this.f37944h) {
            this.f37946j = a.NOT_RECOVERED;
            return;
        }
        Logger.m24169i(this.f37945i, "handleRecoveringEndedFailed | Reached max trials");
        this.f37946j = a.NOT_ALLOWED;
        m24315a();
    }

    /* renamed from: k */
    private void m24314k() {
        m24315a();
        this.f37946j = a.RECOVERED;
    }

    /* renamed from: a */
    public boolean m24317a(C3385F8.c cVar, C3385F8.b bVar) {
        Logger.m24169i(this.f37945i, "shouldRecoverWebController: ");
        a aVar = this.f37946j;
        if (aVar == a.NOT_ALLOWED) {
            Logger.m24169i(this.f37945i, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        }
        if (cVar != C3385F8.c.Native) {
            Logger.m24169i(this.f37945i, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        }
        if (bVar == C3385F8.b.Loading || bVar == C3385F8.b.None) {
            Logger.m24169i(this.f37945i, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        }
        if (aVar == a.RECOVERED) {
            Logger.m24169i(this.f37945i, "shouldRecoverWebController: false | already recovered");
            return false;
        }
        if (aVar == a.IN_RECOVERING) {
            Logger.m24169i(this.f37945i, "shouldRecoverWebController: false | currently in recovering");
            return false;
        }
        if (this.f37938b == null || this.f37939c == null || this.f37940d == null) {
            Logger.m24169i(this.f37945i, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        }
        Logger.m24169i(this.f37945i, "shouldRecoverWebController: true | allow recovering ");
        return true;
    }

    /* renamed from: b */
    public Context m24318b() {
        return this.f37938b;
    }

    /* renamed from: c */
    public String m24319c() {
        return this.f37937a;
    }

    /* renamed from: d */
    public C5230p4 m24320d() {
        return this.f37939c;
    }

    /* renamed from: e */
    public int m24321e() {
        return this.f37941e;
    }

    /* renamed from: f */
    public C5067j5 m24322f() {
        return this.f37940d;
    }

    /* renamed from: g */
    public C5361u5 m24323g() {
        return this.f37942f;
    }

    /* renamed from: i */
    public JSONObject m24324i() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(C5126m4.i.f35919D0, m24326m());
            jsonObjectInit.put(C5126m4.i.f35921E0, this.f37943g);
            jsonObjectInit.put(C5126m4.i.f35923F0, this.f37944h);
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }

    /* renamed from: l */
    public boolean m24325l() {
        return this.f37946j == a.IN_RECOVERING;
    }

    /* renamed from: m */
    public boolean m24326m() {
        return this.f37946j == a.RECOVERED;
    }

    /* renamed from: n */
    public void m24327n() {
        a aVar = this.f37946j;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.f37943g++;
            Logger.m24169i(this.f37945i, "recoveringStarted - trial number " + this.f37943g);
            this.f37946j = aVar2;
        }
    }

    /* renamed from: a */
    public void m24315a() {
        this.f37938b = null;
        this.f37939c = null;
        this.f37940d = null;
        this.f37942f = null;
    }

    /* renamed from: a */
    public void m24316a(boolean z) {
        if (this.f37946j != a.IN_RECOVERING) {
            return;
        }
        if (z) {
            m24314k();
        } else {
            m24313j();
        }
    }
}
