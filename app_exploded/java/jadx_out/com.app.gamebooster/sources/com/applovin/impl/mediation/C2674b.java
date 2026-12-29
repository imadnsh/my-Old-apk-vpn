package com.applovin.impl.mediation;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2586g3;
import com.applovin.impl.mediation.C2657a;
import com.applovin.impl.mediation.C2675c;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinSdkUtils;
import p000.RunnableC11336hr2;

/* renamed from: com.applovin.impl.mediation.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2674b implements C2657a.a, C2675c.a {

    /* renamed from: a */
    private final C2657a f24937a;

    /* renamed from: b */
    private final C2675c f24938b;

    public C2674b(C2782l c2782l) {
        this.f24937a = new C2657a(c2782l);
        this.f24938b = new C2675c(c2782l, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void m13261c(C2586g3 c2586g3) {
        C2683h m11917B;
        if (c2586g3 == null || (m11917B = c2586g3.m11917B()) == null || !c2586g3.m11964x().compareAndSet(false, true)) {
            return;
        }
        c2586g3.m11963w().set(true);
        AbstractC2850x2.m15624e(m11917B.m13440c(), c2586g3);
    }

    @Override // com.applovin.impl.mediation.C2657a.a
    /* renamed from: b */
    public void mo13119b(C2586g3 c2586g3) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC11336hr2(16, this, c2586g3), c2586g3.m12353p0());
    }

    /* renamed from: e */
    public void m13265e(C2586g3 c2586g3) {
        long m12354q0 = c2586g3.m12354q0();
        if (m12354q0 >= 0) {
            this.f24938b.m13269a(c2586g3, m12354q0);
        }
        if (c2586g3.m12344B0() || c2586g3.m12345C0()) {
            this.f24937a.m13118a(c2586g3, this);
        }
    }

    /* renamed from: a */
    public void m13263a() {
        this.f24938b.m13268a();
        this.f24937a.m13117a();
    }

    @Override // com.applovin.impl.mediation.C2675c.a
    /* renamed from: a */
    public void mo13264a(C2586g3 c2586g3) {
        m13261c(c2586g3);
    }
}
