package com.ironsource;

import com.ironsource.C4933c7;
import java.util.ArrayList;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.w2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5396w2 {

    /* renamed from: a */
    private final C4933c7.a f38118a;

    /* renamed from: b */
    private final ArrayList<String> f38119b = new ArrayList<>(new C5358u2().m24338a());

    /* renamed from: c */
    private final C4971e7 f38120c = new C4971e7();

    public C5396w2(C4933c7.a aVar) {
        this.f38118a = aVar;
    }

    /* renamed from: a */
    public final JSONObject m24544a() {
        JSONObject m21583a;
        C4933c7.a aVar = this.f38118a;
        if (aVar == null || (m21583a = this.f38120c.m21584a(this.f38119b, aVar)) == null) {
            m21583a = this.f38120c.m21583a(this.f38119b);
            AbstractC10379bz0.m10864p(m21583a, "getDataByKeys(...)");
        }
        return m24543a(m21583a);
    }

    /* renamed from: a */
    private final JSONObject m24543a(JSONObject jSONObject) {
        JSONObject m21714b = C4993f7.m21714b(jSONObject.optJSONObject(C4933c7.f34735u));
        if (m21714b != null) {
            jSONObject.put(C4933c7.f34735u, m21714b);
        }
        return jSONObject;
    }
}
