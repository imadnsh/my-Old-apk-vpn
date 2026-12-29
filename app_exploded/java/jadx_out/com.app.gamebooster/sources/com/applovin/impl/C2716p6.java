package com.applovin.impl;

import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.p6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2716p6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final JSONObject f25232g;

    /* renamed from: h */
    private final JSONObject f25233h;

    /* renamed from: i */
    private final long f25234i;

    /* renamed from: j */
    private final AppLovinAdLoadListener f25235j;

    public C2716p6(JSONObject jSONObject, JSONObject jSONObject2, long j, AppLovinAdLoadListener appLovinAdLoadListener, C2782l c2782l) {
        super("TaskRenderAppLovinAd", c2782l);
        this.f25232g = jSONObject;
        this.f25233h = jSONObject2;
        this.f25234i = j;
        this.f25235j = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Rendering ad...");
        }
        C2769a c2769a = new C2769a(this.f25232g, this.f25233h, this.f25138a);
        Boolean bool = JsonUtils.getBoolean(this.f25232g, "gs_load_immediately", Boolean.FALSE);
        Boolean bool2 = JsonUtils.getBoolean(this.f25232g, "vs_load_immediately", Boolean.TRUE);
        C2742r5 c2742r5 = new C2742r5(c2769a, this.f25234i, this.f25138a, this.f25235j);
        c2742r5.m13994c(bool2.booleanValue());
        c2742r5.m13993b(bool.booleanValue());
        this.f25138a.m14706s0().m12642a((AbstractRunnableC2695n5) c2742r5, C2609i6.b.CACHING);
    }
}
