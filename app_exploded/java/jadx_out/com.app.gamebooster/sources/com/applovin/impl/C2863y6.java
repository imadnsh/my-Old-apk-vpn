package com.applovin.impl;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.AbstractC2829v;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2783m;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.y6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2863y6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final C2812t2 f26392g;

    /* renamed from: h */
    private final Exception f26393h;

    public C2863y6(C2782l c2782l, C2812t2 c2812t2, Exception exc) {
        super("TaskValidateLicense", c2782l);
        this.f26392g = c2812t2;
        this.f26393h = exc;
    }

    /* renamed from: e */
    private String m15809e() {
        return AbstractC2747s0.m14030a((String) this.f25138a.m14652a(C2548c5.f23818v0), (String) this.f25138a.m14652a(C2548c5.f23827w0), this.f25138a);
    }

    /* renamed from: f */
    private JSONObject m15810f() {
        JSONObject jSONObject = new JSONObject();
        AbstractC2829v.a m14806f = this.f25138a.m14612B().m14806f();
        JsonUtils.putBoolean(jSONObject, "dnt", m14806f.m15390c());
        JsonUtils.putString(jSONObject, "dnt_code", m14806f.m15389b().m15392b());
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23474G3)).booleanValue() && StringUtils.isValidString(m14806f.m15384a())) {
            JsonUtils.putString(jSONObject, "idfa", m14806f.m15384a());
        }
        C2783m.b m14795I = this.f25138a.m14612B().m14795I();
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23482H3)).booleanValue() && m14795I != null) {
            JsonUtils.putString(jSONObject, "idfv", m14795I.f25799a);
            JsonUtils.putInt(jSONObject, "idfv_scope", m14795I.f25800b);
        }
        String m14133e = this.f25138a.m14718y0().m14133e();
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23490I3)).booleanValue() && StringUtils.isValidString(m14133e)) {
            JsonUtils.putString(jSONObject, "cuid", m14133e);
        }
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23514L3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f25138a.m14711v());
        }
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23530N3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f25138a.m14690j0());
        }
        JsonUtils.putAll(jSONObject, (Map<String, ?>) this.f25138a.m14612B().m14805e());
        JSONObject jSONObject2 = new JSONObject();
        C2812t2 c2812t2 = this.f26392g;
        if (c2812t2 != null) {
            JsonUtils.putString(jSONObject2, "lsig", c2812t2.m15099d());
            JsonUtils.putString(jSONObject2, "lsigd", this.f26392g.m15100e());
            JsonUtils.putInt(jSONObject2, "r_code", this.f26392g.m15098c());
            JsonUtils.putInt(jSONObject2, "n", this.f26392g.m15097b());
        }
        Exception exc = this.f26393h;
        if (exc != null) {
            JsonUtils.putStringIfValid(jSONObject2, "lvfr", exc.toString());
        }
        JsonUtils.putObject(jSONObject, "lvd", jSONObject2);
        return jSONObject;
    }

    /* renamed from: g */
    private String m15811g() {
        return AbstractC2747s0.m14030a((String) this.f25138a.m14652a(C2548c5.f23809u0), (String) this.f25138a.m14652a(C2548c5.f23827w0), this.f25138a);
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = new a(C2797a.m14888a(this.f25138a).mo14920b(m15811g()).mo14914a(m15809e()).mo14916a(m15810f()).mo14924c("POST").mo14922b(((Boolean) this.f25138a.m14652a(C2548c5.f23644b6)).booleanValue()).mo14913a((Object) new JSONObject()).mo14911a(((Integer) this.f25138a.m14652a(C2548c5.f23426A3)).intValue()).mo14912a(AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23492I5)).intValue())).mo14918a(), this.f25138a);
        aVar.m14006c(C2548c5.f23809u0);
        aVar.m14005b(C2548c5.f23818v0);
        this.f25138a.m14706s0().m12641a(aVar);
    }

    /* renamed from: com.applovin.impl.y6$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "License Validation successful");
            }
            C2578f5.m12275b(C2568e5.f24015i, Boolean.FALSE, C2782l.m14609p());
            Map map = CollectionUtils.map(BackendInternalErrorDeserializer.CODE, String.valueOf(i));
            CollectionUtils.putStringIfValid("url", str, map);
            this.f25138a.m14716x0().m12568d(C2595h2.f24323n, map);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Failed to validate license: ");
            }
            if (!this.f25138a.m14674c(C2548c5.f23422A).contains(String.valueOf(i))) {
                C2578f5.m12275b(C2568e5.f24015i, Boolean.FALSE, C2782l.m14609p());
            }
            Map map = CollectionUtils.map("error_code", String.valueOf(i));
            CollectionUtils.putStringIfValid("error_message", str2, map);
            CollectionUtils.putStringIfValid("url", str, map);
            this.f25138a.m14716x0().m12568d(C2595h2.f24326o, map);
        }
    }
}
