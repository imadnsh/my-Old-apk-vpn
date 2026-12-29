package com.ironsource;

import android.content.Context;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

/* renamed from: com.ironsource.Eg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3375Eg {

    /* renamed from: a */
    private final String[] f28350a = C3357Dg.f28319a.m18166a();

    /* renamed from: b */
    private final C4971e7 f28351b = new C4971e7();

    @InterfaceC7607lR
    /* renamed from: a */
    public final JSONObject m18245a() {
        JSONObject m21585a = this.f28351b.m21585a(this.f28350a);
        AbstractC10379bz0.m10864p(m21585a, "getDataByKeys(...)");
        return m18244a(m21585a);
    }

    /* renamed from: a */
    public final JSONObject m18246a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        JSONObject m21582a = this.f28351b.m21582a(context, this.f28350a);
        AbstractC10379bz0.m10864p(m21582a, "getDataByKeys(...)");
        return m18244a(m21582a);
    }

    /* renamed from: a */
    private final JSONObject m18244a(JSONObject jSONObject) {
        JSONObject m21714b = C4993f7.m21714b(jSONObject.optJSONObject(C4933c7.f34735u));
        if (m21714b != null) {
            jSONObject.put(C4933c7.f34735u, m21714b);
        }
        return jSONObject;
    }
}
