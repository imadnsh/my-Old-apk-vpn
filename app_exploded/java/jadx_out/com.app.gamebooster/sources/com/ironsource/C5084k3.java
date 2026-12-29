package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5166j;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.Uv2;
import p000.Yt2;

/* renamed from: com.ironsource.k3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5084k3 {

    /* renamed from: a */
    private final a f35362a;

    /* renamed from: b */
    private final Map<String, a> f35363b;

    /* renamed from: com.ironsource.k3$a */
    public static final class a {

        /* renamed from: a */
        private final JSONObject f35364a;

        /* renamed from: b */
        private final int f35365b;

        /* renamed from: c */
        private final boolean f35366c;

        /* renamed from: d */
        private final long f35367d;

        /* renamed from: e */
        private final float f35368e;

        /* renamed from: f */
        private final List<String> f35369f;

        public a(JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(jSONObject, C5126m4.a.f35781v);
            JSONObject jSONObject2 = jSONObject.has(C5125m3.f35726a) ? jSONObject : null;
            JSONObject optJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject(C5125m3.f35726a) : null;
            this.f35364a = optJSONObject;
            int optInt = optJSONObject != null ? optJSONObject.optInt(C5125m3.f35727b, C5125m3.f35732g) : C5125m3.f35732g;
            this.f35365b = optInt;
            this.f35366c = optJSONObject != null ? optJSONObject.optBoolean("enabled", true) : true;
            this.f35367d = (optJSONObject == null || !optJSONObject.has(C5125m3.f35729d) || optJSONObject.isNull(C5125m3.f35729d)) ? optInt : optJSONObject.optLong(C5125m3.f35729d);
            this.f35368e = jSONObject.has(C5125m3.f35730e) ? jSONObject.optInt(C5125m3.f35730e) / 100.0f : 0.15f;
            List<String> m17845b = jSONObject.has(C5125m3.f35731f) ? C3315Ba.m17845b(jSONObject.getJSONArray(C5125m3.f35731f)) : Uv2.m7484S("BANNER", C5166j.f36415d);
            AbstractC10379bz0.m10864p(m17845b, "let(...)");
            this.f35369f = m17845b;
        }

        /* renamed from: a */
        public final List<String> m22153a() {
            return this.f35369f;
        }

        /* renamed from: b */
        public final float m22154b() {
            return this.f35368e;
        }

        /* renamed from: c */
        public final int m22155c() {
            return this.f35365b;
        }

        /* renamed from: d */
        public final long m22156d() {
            return this.f35367d;
        }

        /* renamed from: e */
        public final boolean m22157e() {
            return this.f35366c;
        }
    }

    public C5084k3(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "bannerConfigurations");
        this.f35362a = new a(jSONObject);
        this.f35363b = new C5006g1(jSONObject).m21765a(new Yt2(3));
    }

    /* renamed from: a */
    public final Map<String, a> m22151a() {
        return this.f35363b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final a m22149a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "it");
        return new a(jSONObject);
    }

    /* renamed from: b */
    public final a m22152b() {
        return this.f35362a;
    }
}
