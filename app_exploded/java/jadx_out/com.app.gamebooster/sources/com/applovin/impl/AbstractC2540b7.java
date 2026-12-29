package com.applovin.impl;

import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;

/* renamed from: com.applovin.impl.b7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2540b7 extends AbstractC2845w6 {
    public AbstractC2540b7(String str, C2782l c2782l) {
        super(str, c2782l);
    }

    /* renamed from: b */
    private C2814t4 m11853b(JSONObject jSONObject) {
        Map<String, String> map;
        String str;
        JSONObject jSONObject2 = JsonUtils.getJSONObject(AbstractC13186t92.m34595m("results", jSONObject), 0, new JSONObject());
        AbstractC2747s0.m14043c(jSONObject2, this.f25138a);
        AbstractC2747s0.m14041b(jSONObject, this.f25138a);
        AbstractC2747s0.m14032a(jSONObject, this.f25138a);
        try {
            map = JsonUtils.toStringMap((JSONObject) jSONObject2.get("params"));
        } catch (Throwable unused) {
            map = Collections.EMPTY_MAP;
        }
        try {
            str = jSONObject2.getString("result");
        } catch (Throwable unused2) {
            str = "network_timeout";
        }
        return C2814t4.m15132a(str, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11854c(JSONObject jSONObject) {
        C2814t4 m11853b = m11853b(jSONObject);
        mo11570a(m11853b);
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Pending reward handled: " + m11853b);
        }
    }

    /* renamed from: a */
    public abstract void mo11570a(C2814t4 c2814t4);

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: g */
    public int mo11855g() {
        return ((Integer) this.f25138a.m14652a(C2548c5.f23711j1)).intValue();
    }

    /* renamed from: h */
    public abstract boolean mo11573h();

    @Override // java.lang.Runnable
    public void run() {
        m15506a(m15507e(), new a());
    }

    /* renamed from: com.applovin.impl.b7$a */
    public class a implements C2737r0.e {
        public a() {
        }

        @Override // com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            if (AbstractC2540b7.this.mo11573h()) {
                C2803p c2803p = AbstractC2540b7.this.f25140c;
                if (C2803p.m15039a()) {
                    AbstractC2540b7 abstractC2540b7 = AbstractC2540b7.this;
                    abstractC2540b7.f25140c.m15053b(abstractC2540b7.f25139b, "Reward validation succeeded with code " + i + " but task was cancelled already");
                }
                C2803p c2803p2 = AbstractC2540b7.this.f25140c;
                if (C2803p.m15039a()) {
                    AbstractC2540b7 abstractC2540b72 = AbstractC2540b7.this;
                    abstractC2540b72.f25140c.m15053b(abstractC2540b72.f25139b, "Response: " + jSONObject);
                    return;
                }
                return;
            }
            C2803p c2803p3 = AbstractC2540b7.this.f25140c;
            if (C2803p.m15039a()) {
                AbstractC2540b7 abstractC2540b73 = AbstractC2540b7.this;
                abstractC2540b73.f25140c.m15050a(abstractC2540b73.f25139b, "Reward validation succeeded with code " + i + " and response: " + jSONObject);
            }
            AbstractC2540b7.this.m11854c(jSONObject);
        }

        @Override // com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            if (AbstractC2540b7.this.mo11573h()) {
                C2803p c2803p = AbstractC2540b7.this.f25140c;
                if (C2803p.m15039a()) {
                    AbstractC2540b7 abstractC2540b7 = AbstractC2540b7.this;
                    abstractC2540b7.f25140c.m15053b(abstractC2540b7.f25139b, "Reward validation failed with error code " + i + " but task was cancelled already");
                    return;
                }
                return;
            }
            C2803p c2803p2 = AbstractC2540b7.this.f25140c;
            if (C2803p.m15039a()) {
                AbstractC2540b7 abstractC2540b72 = AbstractC2540b7.this;
                abstractC2540b72.f25140c.m15053b(abstractC2540b72.f25139b, AbstractC8432xM.m35717c(i, "Reward validation failed with code ", " and error: ", str2));
            }
            AbstractC2540b7.this.mo11569a(i);
        }
    }
}
