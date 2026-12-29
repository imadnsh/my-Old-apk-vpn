package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.network.C2797a;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.o0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2700o0 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final String f25159g;

    /* renamed from: h */
    private final C2797a f25160h;

    public C2700o0(String str, C2797a c2797a, C2782l c2782l) {
        super("CommunicatorRequestTask", c2782l, str);
        this.f25159g = str;
        this.f25160h = c2797a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f25138a.m14706s0().m12641a(new a(this.f25160h, this.f25138a, m13521d()));
    }

    /* renamed from: com.applovin.impl.o0$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l, boolean z) {
            super(c2797a, c2782l, z);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            this.f25138a.m14709u().m14551a(C2700o0.this.f25159g, C2700o0.this.f25160h.m14898f(), i, jSONObject, null, true);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            this.f25138a.m14709u().m14551a(C2700o0.this.f25159g, C2700o0.this.f25160h.m14898f(), i, jSONObject, str2, false);
        }
    }
}
