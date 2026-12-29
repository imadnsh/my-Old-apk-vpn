package com.applovin.impl;

import com.applovin.impl.AbstractC2829v;
import com.applovin.impl.sdk.C2782l;

/* renamed from: com.applovin.impl.t5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2815t5 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final a f25997g;

    /* renamed from: com.applovin.impl.t5$a */
    public interface a {
        /* renamed from: a */
        void mo14809a(AbstractC2829v.a aVar);
    }

    public C2815t5(C2782l c2782l, a aVar) {
        super("TaskCollectAdvertisingId", c2782l, true);
        this.f25997g = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f25997g.mo14809a(this.f25138a.m14612B().m14806f());
    }
}
