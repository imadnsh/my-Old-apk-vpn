package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Qb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3586Qb {

    /* renamed from: c */
    public static final a f29619c = new a(null);

    /* renamed from: d */
    public static final String f29620d = "revenue";

    /* renamed from: e */
    public static final String f29621e = "precision";

    /* renamed from: a */
    private final double f29622a;

    /* renamed from: b */
    private final String f29623b;

    /* renamed from: com.ironsource.Qb$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C3586Qb m19408a(JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(jSONObject, "json");
            try {
                double d = jSONObject.getDouble("revenue");
                String string = jSONObject.getString("precision");
                AbstractC10379bz0.m10862n(string);
                return new C3586Qb(d, string);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                C3751Zf.m20368a(e);
                return null;
            }
        }

        private a() {
        }
    }

    public C3586Qb(double d, String str) {
        AbstractC10379bz0.m10865q(str, "precision");
        this.f29622a = d;
        this.f29623b = str;
    }

    /* renamed from: a */
    public final double m19403a() {
        return this.f29622a;
    }

    /* renamed from: b */
    public final String m19405b() {
        return this.f29623b;
    }

    /* renamed from: c */
    public final String m19406c() {
        return this.f29623b;
    }

    /* renamed from: d */
    public final double m19407d() {
        return this.f29622a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3586Qb)) {
            return false;
        }
        C3586Qb c3586Qb = (C3586Qb) obj;
        return Double.compare(this.f29622a, c3586Qb.f29622a) == 0 && AbstractC10379bz0.m10859k(this.f29623b, c3586Qb.f29623b);
    }

    public int hashCode() {
        return this.f29623b.hashCode() + (Double.hashCode(this.f29622a) * 31);
    }

    public String toString() {
        return "LoadArmData(revenue=" + this.f29622a + ", precision=" + this.f29623b + ")";
    }

    /* renamed from: a */
    public final C3586Qb m19404a(double d, String str) {
        AbstractC10379bz0.m10865q(str, "precision");
        return new C3586Qb(d, str);
    }

    /* renamed from: a */
    public static /* synthetic */ C3586Qb m19401a(C3586Qb c3586Qb, double d, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            d = c3586Qb.f29622a;
        }
        if ((i & 2) != 0) {
            str = c3586Qb.f29623b;
        }
        return c3586Qb.m19404a(d, str);
    }

    /* renamed from: a */
    public static final C3586Qb m19402a(JSONObject jSONObject) {
        return f29619c.m19408a(jSONObject);
    }
}
