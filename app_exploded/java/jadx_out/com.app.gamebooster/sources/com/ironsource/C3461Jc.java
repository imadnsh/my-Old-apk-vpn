package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C3385F8;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.IronSourceQaProperties;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.Jc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3461Jc {

    /* renamed from: b */
    private final InterfaceC3528N7 f28772b = C4957dc.m21521o0().mo20255a();

    /* renamed from: a */
    C5012g7 f28771a = new C5012g7();

    /* renamed from: a */
    public void m18711a(Context context) {
        if (context instanceof Activity) {
            this.f28771a.m21802a(C4933c7.f34714n, Boolean.valueOf(this.f28772b.mo19128a((Activity) context)));
        }
    }

    /* renamed from: b */
    public void m18717b() {
        String controllerConfig = SDKUtils.getControllerConfig();
        if (TextUtils.isEmpty(controllerConfig)) {
            return;
        }
        try {
            this.f28771a.m21802a(C4933c7.f34699i, IronSourceNetworkBridge.jsonObjectInit(controllerConfig).opt(C5126m4.a.f35776q));
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: c */
    public void m18718c() {
        this.f28771a.m21802a("uxt", Boolean.valueOf(IronSourceStorageUtils.isUxt()));
    }

    /* renamed from: d */
    public void m18719d() {
        this.f28771a.m21802a(C4933c7.f34664V, "9.8.0");
    }

    /* renamed from: e */
    public void m18720e() {
        HashMap hashMap = new HashMap();
        hashMap.put(C4933c7.f34613E, C4939cd.f34760f);
        hashMap.put(C4933c7.f34610D, C4939cd.f34759e);
        this.f28771a.m21806a(hashMap);
    }

    /* renamed from: a */
    public void m18710a() {
        JSONObject jSONObject = new JSONObject(IronSourceQaProperties.getInstance().getParameters());
        if (jSONObject.length() > 0) {
            this.f28771a.m21805a("debug", jSONObject);
        }
    }

    /* renamed from: a */
    public void m18715a(JSONObject jSONObject) {
        this.f28771a.m21805a(C4933c7.f34708l, jSONObject);
    }

    /* renamed from: a */
    public void m18712a(C3385F8.c cVar) {
        this.f28771a.m21802a(C4933c7.f34639M1, Integer.valueOf(cVar.ordinal()));
    }

    /* renamed from: a */
    public void m18714a(Map<String, JSONObject> map) {
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            this.f28771a.m21802a(entry.getKey(), (Object) entry.getValue());
        }
    }

    /* renamed from: a */
    public void m18713a(List<String> list) {
        this.f28771a.m21802a(C4933c7.f34648P1, list);
    }

    /* renamed from: a */
    public void m18716a(boolean z) {
        this.f28771a.m21802a(C4933c7.f34701i1, Boolean.valueOf(z));
    }
}
