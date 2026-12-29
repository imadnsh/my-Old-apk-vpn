package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.AbstractC2829v;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.utils.SdksMapping;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.b6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2539b6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final C2737r0.e f23363g;

    public C2539b6(C2737r0.e eVar, C2782l c2782l) {
        super("TaskFetchMediationDebuggerInfo", c2782l, true);
        this.f23363g = eVar;
    }

    /* renamed from: e */
    public Map m11849e() {
        HashMap hashMap = new HashMap();
        hashMap.put("sdk_version", AppLovinSdk.VERSION);
        if (!((Boolean) this.f25138a.m14652a(C2548c5.f23814u5)).booleanValue()) {
            hashMap.put("sdk_key", this.f25138a.m14692k0());
        }
        Map m14794H = this.f25138a.m14612B().m14794H();
        hashMap.put(C5126m4.i.f35952Y, String.valueOf(m14794H.get(C5126m4.i.f35952Y)));
        hashMap.put("app_version", String.valueOf(m14794H.get("app_version")));
        Map m14799O = this.f25138a.m14612B().m14799O();
        hashMap.put("platform", String.valueOf(m14799O.get("platform")));
        hashMap.put(C4933c7.f34616F, String.valueOf(m14799O.get(C4933c7.f34616F)));
        return hashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map m11849e = m11849e();
        JSONObject m11848a = m11848a(m13514a());
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23524M5)).booleanValue() || ((Boolean) this.f25138a.m14652a(C2548c5.f23500J5)).booleanValue()) {
            JsonUtils.putAll(m11848a, (Map<String, ?>) m11849e);
            m11849e = null;
        }
        a aVar = new a(C2797a.m14888a(this.f25138a).mo14924c("POST").mo14920b(AbstractC2713p3.m13696i(this.f25138a)).mo14914a(AbstractC2713p3.m13695h(this.f25138a)).mo14921b(m11849e).mo14916a(m11848a).mo14913a((Object) new JSONObject()).mo14923c(((Long) this.f25138a.m14652a(AbstractC2833v3.f26155F7)).intValue()).mo14912a(AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23436B5)).intValue())).mo14918a(), this.f25138a, m13521d());
        aVar.m14006c(AbstractC2833v3.f26147B7);
        aVar.m14005b(AbstractC2833v3.f26149C7);
        this.f25138a.m14706s0().m12641a(aVar);
    }

    /* renamed from: com.applovin.impl.b6$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l, boolean z) {
            super(c2797a, c2782l, z);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            C2539b6.this.f23363g.mo11567a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            C2539b6.this.f23363g.mo11565a(str, i, str2, jSONObject);
        }
    }

    /* renamed from: a */
    private JSONObject m11848a(Context context) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArrayIfValid(jSONObject, SdksMapping.KEY_INSTALLED_MEDIATION_ADAPTERS, AbstractC2501a4.m11543b(this.f25138a));
        JsonUtils.putBoolean(jSONObject, "is_tablet", AppLovinSdkUtils.isTablet(context));
        AbstractC2829v.a m14806f = this.f25138a.m14612B().m14806f();
        JsonUtils.putStringIfValid(jSONObject, "dnt_code", m14806f.m15389b().m15392b());
        JsonUtils.putStringIfValid(jSONObject, "idfa", m14806f.m15384a());
        Map m14696m0 = this.f25138a.m14696m0();
        if (!CollectionUtils.isEmpty(m14696m0)) {
            JsonUtils.putJSONObject(jSONObject, "segments", new JSONObject(m14696m0));
        }
        return jSONObject;
    }
}
