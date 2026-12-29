package com.applovin.impl;

import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.u6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2826u6 extends AbstractC2845w6 {
    public AbstractC2826u6(String str, C2782l c2782l) {
        super(str, c2782l);
    }

    /* renamed from: a */
    private JSONObject m15297a(C2814t4 c2814t4) {
        JSONObject m15507e = m15507e();
        JsonUtils.putString(m15507e, "result", c2814t4.m15134b());
        Map m15133a = c2814t4.m15133a();
        if (m15133a != null) {
            JsonUtils.putJSONObject(m15507e, "params", new JSONObject(m15133a));
        }
        return m15507e;
    }

    /* renamed from: b */
    public abstract void mo14120b(JSONObject jSONObject);

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: g */
    public int mo11855g() {
        return ((Integer) this.f25138a.m14652a(C2548c5.f23720k1)).intValue();
    }

    /* renamed from: h */
    public abstract C2814t4 mo14121h();

    /* renamed from: i */
    public abstract void mo14122i();

    @Override // java.lang.Runnable
    public void run() {
        C2814t4 mo14121h = mo14121h();
        if (mo14121h == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Pending reward not found");
            }
            mo14122i();
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Reporting pending reward: " + mo14121h + "...");
        }
        m15506a(m15297a(mo14121h), new a());
    }

    /* renamed from: com.applovin.impl.u6$a */
    public class a implements C2737r0.e {
        public a() {
        }

        @Override // com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            AbstractC2826u6.this.mo14120b(jSONObject);
        }

        @Override // com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            AbstractC2826u6.this.mo11569a(i);
        }
    }
}
