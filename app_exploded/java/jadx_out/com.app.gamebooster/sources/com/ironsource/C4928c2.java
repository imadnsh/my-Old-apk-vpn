package com.ironsource;

import com.ironsource.C5126m4;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.c2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4928c2 {

    /* renamed from: a */
    private final JSONObject f34576a;

    /* renamed from: b */
    private final boolean f34577b;

    /* renamed from: c */
    private final String f34578c;

    /* renamed from: d */
    private final boolean f34579d;

    /* renamed from: e */
    private final boolean f34580e;

    /* renamed from: f */
    private final int f34581f;

    /* renamed from: g */
    private final boolean f34582g;

    /* renamed from: h */
    private final boolean f34583h;

    /* renamed from: i */
    private final int f34584i;

    /* renamed from: j */
    private final boolean f34585j;

    /* renamed from: k */
    private final boolean f34586k;

    /* renamed from: l */
    private final JSONObject f34587l;

    /* renamed from: m */
    private final JSONArray f34588m;

    public C4928c2(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        this.f34576a = jSONObject;
        this.f34577b = jSONObject.optBoolean("isExternalArmEventsEnabled", true);
        String optString = jSONObject.optString("externalArmEventsUrl", C4992f6.f35047j);
        AbstractC10379bz0.m10864p(optString, "optString(...)");
        this.f34578c = optString;
        this.f34579d = jSONObject.optBoolean(C4933c7.f34731s1, true);
        this.f34580e = jSONObject.optBoolean("radvid", false);
        this.f34581f = jSONObject.optInt("uaeh", 0);
        this.f34582g = jSONObject.optBoolean("sharedThreadPool", false);
        this.f34583h = jSONObject.optBoolean("sharedThreadPoolADP", true);
        this.f34584i = jSONObject.optInt(C4933c7.f34704j1, -1);
        this.f34585j = jSONObject.optBoolean("axal", false);
        this.f34586k = jSONObject.optBoolean("psrt", false);
        this.f34587l = jSONObject.optJSONObject(C5126m4.a.f35762c);
        this.f34588m = jSONObject.optJSONArray("ilrSubscribers");
    }

    /* renamed from: a */
    private final JSONObject m21268a() {
        return this.f34576a;
    }

    /* renamed from: b */
    public final int m21270b() {
        return this.f34584i;
    }

    /* renamed from: c */
    public final JSONObject m21271c() {
        return this.f34587l;
    }

    /* renamed from: d */
    public final String m21272d() {
        return this.f34578c;
    }

    /* renamed from: e */
    public final JSONArray m21273e() {
        return this.f34588m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4928c2) && AbstractC10379bz0.m10859k(this.f34576a, ((C4928c2) obj).f34576a);
    }

    /* renamed from: f */
    public final boolean m21274f() {
        return this.f34586k;
    }

    /* renamed from: g */
    public final boolean m21275g() {
        return this.f34580e;
    }

    /* renamed from: h */
    public final boolean m21276h() {
        return this.f34579d;
    }

    public int hashCode() {
        return this.f34576a.hashCode();
    }

    /* renamed from: i */
    public final boolean m21277i() {
        return this.f34582g;
    }

    /* renamed from: j */
    public final boolean m21278j() {
        return this.f34583h;
    }

    /* renamed from: k */
    public final int m21279k() {
        return this.f34581f;
    }

    /* renamed from: l */
    public final boolean m21280l() {
        return this.f34585j;
    }

    /* renamed from: m */
    public final boolean m21281m() {
        return this.f34577b;
    }

    public String toString() {
        return "ApplicationGeneralSettings(config=" + this.f34576a + ")";
    }

    /* renamed from: a */
    public final C4928c2 m21269a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        return new C4928c2(jSONObject);
    }

    /* renamed from: a */
    public static /* synthetic */ C4928c2 m21267a(C4928c2 c4928c2, JSONObject jSONObject, int i, Object obj) {
        if ((i & 1) != 0) {
            jSONObject = c4928c2.f34576a;
        }
        return c4928c2.m21269a(jSONObject);
    }
}
