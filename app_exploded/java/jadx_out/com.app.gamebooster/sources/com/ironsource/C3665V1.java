package com.ironsource;

import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;

/* renamed from: com.ironsource.V1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3665V1 {

    /* renamed from: a */
    private final boolean f30025a;

    /* renamed from: b */
    private final HashSet<String> f30026b;

    /* renamed from: c */
    private final String f30027c;

    /* renamed from: d */
    private final String f30028d;

    /* renamed from: e */
    private final boolean f30029e;

    /* renamed from: f */
    private final int f30030f;

    /* renamed from: g */
    private final boolean f30031g;

    public C3665V1(JSONObject jSONObject) {
        HashSet<String> hashSet;
        AbstractC10379bz0.m10865q(jSONObject, "applicationCrashReporterSettings");
        this.f30025a = jSONObject.optBoolean("enabled", false);
        List<String> m17845b = C3315Ba.m17845b(jSONObject.optJSONArray(C3701X1.f30162b));
        if (m17845b != null) {
            List<String> list = m17845b;
            hashSet = new HashSet<>(AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list, 12)));
            AbstractC8207tz.m34822r1(list, hashSet);
        } else {
            hashSet = null;
        }
        this.f30026b = hashSet;
        String optString = jSONObject.optString(C3701X1.f30163c);
        AbstractC10379bz0.m10864p(optString, "optString(...)");
        this.f30027c = optString;
        String optString2 = jSONObject.optString(C3701X1.f30164d);
        AbstractC10379bz0.m10864p(optString2, "optString(...)");
        this.f30028d = optString2;
        this.f30029e = jSONObject.optBoolean(C3701X1.f30165e, false);
        this.f30030f = jSONObject.optInt("timeout", 5000);
        this.f30031g = jSONObject.optBoolean(C3701X1.f30167g, false);
    }

    /* renamed from: a */
    public final int m19903a() {
        return this.f30030f;
    }

    /* renamed from: b */
    public final HashSet<String> m19904b() {
        return this.f30026b;
    }

    /* renamed from: c */
    public final String m19905c() {
        return this.f30028d;
    }

    /* renamed from: d */
    public final String m19906d() {
        return this.f30027c;
    }

    /* renamed from: e */
    public final boolean m19907e() {
        return this.f30029e;
    }

    /* renamed from: f */
    public final boolean m19908f() {
        return this.f30025a;
    }

    /* renamed from: g */
    public final boolean m19909g() {
        return this.f30031g;
    }
}
