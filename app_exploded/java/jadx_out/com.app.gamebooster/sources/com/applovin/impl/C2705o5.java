package com.applovin.impl;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2783m;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.o5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
class C2705o5 extends AbstractRunnableC2695n5 {
    public C2705o5(C2782l c2782l) {
        super("TaskApiSubmitData", c2782l);
    }

    /* renamed from: b */
    private void m13611b(JSONObject jSONObject) {
        C2783m m14612B = this.f25138a.m14612B();
        Map m14808p = m14612B.m14808p();
        AbstractC2817t7.m15180a("platform", "type", m14808p);
        AbstractC2817t7.m15180a("api_level", "sdk_version", m14808p);
        JsonUtils.putObject(jSONObject, "device_info", new JSONObject(m14808p));
        Map m14794H = m14612B.m14794H();
        AbstractC2817t7.m15180a("sdk_version", "applovin_sdk_version", m14794H);
        AbstractC2817t7.m15180a("ia", "installed_at", m14794H);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(m14794H));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C2803p.m15039a()) {
            this.f25140c.m15054d(this.f25139b, "Submitting user data...");
        }
        Map m14042c = AbstractC2747s0.m14042c(this.f25138a);
        JSONObject jSONObject = new JSONObject();
        m13611b(jSONObject);
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23548P5)).booleanValue() || ((Boolean) this.f25138a.m14652a(C2548c5.f23500J5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) m14042c);
            m14042c = null;
        }
        m13609a(m14042c, jSONObject);
    }

    /* renamed from: com.applovin.impl.o5$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            C2705o5.this.m13610a(jSONObject);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            AbstractC2747s0.m14031a(i, this.f25138a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13610a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(AbstractC13186t92.m34595m("results", jSONObject), 0, new JSONObject());
        this.f25138a.m14702q0().m12107a(C2548c5.f23673f, JsonUtils.getString(jSONObject2, AnalyticsEventTypeAdapter.DEVICE_ID, ""));
        this.f25138a.m14702q0().m12107a(C2548c5.f23709j, JsonUtils.getString(jSONObject2, "device_token", ""));
        AbstractC2747s0.m14032a(jSONObject2, this.f25138a);
    }

    /* renamed from: a */
    private void m13609a(Map map, JSONObject jSONObject) {
        a aVar = new a(C2797a.m14888a(this.f25138a).mo14920b(AbstractC2747s0.m14040b("2.0/device", this.f25138a)).mo14914a(AbstractC2747s0.m14029a("2.0/device", this.f25138a)).mo14921b(map).mo14916a(jSONObject).mo14924c("POST").mo14922b(((Boolean) this.f25138a.m14652a(C2548c5.f23612X5)).booleanValue()).mo14913a((Object) new JSONObject()).mo14911a(((Integer) this.f25138a.m14652a(C2548c5.f23695h3)).intValue()).mo14912a(AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23476G5)).intValue())).mo14918a(), this.f25138a);
        aVar.m14006c(C2548c5.f23746n0);
        aVar.m14005b(C2548c5.f23755o0);
        this.f25138a.m14706s0().m12641a(aVar);
    }
}
