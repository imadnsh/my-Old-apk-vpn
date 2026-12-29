package com.applovin.impl;

import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.w6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2845w6 extends AbstractRunnableC2695n5 {
    public AbstractC2845w6(String str, C2782l c2782l) {
        super(str, c2782l);
    }

    /* renamed from: a */
    public abstract void mo11571a(JSONObject jSONObject);

    /* renamed from: a */
    public void m15506a(JSONObject jSONObject, C2737r0.e eVar) {
        Map m14042c = AbstractC2747s0.m14042c(this.f25138a);
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23556Q5)).booleanValue() || ((Boolean) this.f25138a.m14652a(C2548c5.f23500J5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) m14042c);
            m14042c = null;
        }
        a aVar = new a(C2797a.m14888a(this.f25138a).mo14920b(AbstractC2747s0.m14040b(mo11572f(), this.f25138a)).mo14914a(AbstractC2747s0.m14029a(mo11572f(), this.f25138a)).mo14921b(m14042c).mo14916a(jSONObject).mo14924c("POST").mo14922b(((Boolean) this.f25138a.m14652a(C2548c5.f23636a6)).booleanValue()).mo14913a((Object) new JSONObject()).mo14911a(mo11855g()).mo14912a(AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23484H5)).intValue())).mo14918a(), this.f25138a, eVar);
        aVar.m14006c(C2548c5.f23746n0);
        aVar.m14005b(C2548c5.f23755o0);
        this.f25138a.m14706s0().m12641a(aVar);
    }

    /* renamed from: e */
    public JSONObject m15507e() {
        JSONObject jSONObject = new JSONObject();
        String m14133e = this.f25138a.m14718y0().m14133e();
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23498J3)).booleanValue() && StringUtils.isValidString(m14133e)) {
            JsonUtils.putString(jSONObject, "cuid", m14133e);
        }
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23514L3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.f25138a.m14711v());
        }
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23530N3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.f25138a.m14690j0());
        }
        mo11571a(jSONObject);
        return jSONObject;
    }

    /* renamed from: f */
    public abstract String mo11572f();

    /* renamed from: g */
    public abstract int mo11855g();

    /* renamed from: com.applovin.impl.w6$a */
    public class a extends AbstractC2743r6 {

        /* renamed from: n */
        final /* synthetic */ C2737r0.e f26269n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2797a c2797a, C2782l c2782l, C2737r0.e eVar) {
            super(c2797a, c2782l);
            this.f26269n = eVar;
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            this.f26269n.mo11567a(str, jSONObject, i);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            this.f26269n.mo11565a(str, i, str2, jSONObject);
        }
    }

    /* renamed from: a */
    public void mo11569a(int i) {
        AbstractC2747s0.m14031a(i, this.f25138a);
    }
}
