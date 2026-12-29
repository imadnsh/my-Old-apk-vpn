package com.applovin.impl.mediation;

import com.applovin.impl.C2586g3;
import com.applovin.impl.C2603i0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import p000.AbstractC9327Mm1;
import p000.RunnableC11336hr2;

/* renamed from: com.applovin.impl.mediation.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2675c {

    /* renamed from: a */
    private final C2782l f24939a;

    /* renamed from: b */
    private final C2803p f24940b;

    /* renamed from: c */
    private final a f24941c;

    /* renamed from: d */
    private C2603i0 f24942d;

    /* renamed from: com.applovin.impl.mediation.c$a */
    public interface a {
        /* renamed from: a */
        void mo13264a(C2586g3 c2586g3);
    }

    public C2675c(C2782l c2782l, a aVar) {
        this.f24939a = c2782l;
        this.f24940b = c2782l.m14635Q();
        this.f24941c = aVar;
    }

    /* renamed from: a */
    public void m13269a(C2586g3 c2586g3, long j) {
        if (C2803p.m15039a()) {
            this.f24940b.m15050a("AdHiddenCallbackTimeoutManager", AbstractC9327Mm1.m4806m(j, "Scheduling in ", "ms..."));
        }
        this.f24942d = C2603i0.m12537a(j, this.f24939a, new RunnableC11336hr2(17, this, c2586g3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13266a(C2586g3 c2586g3) {
        if (C2803p.m15039a()) {
            this.f24940b.m15050a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.f24941c.mo13264a(c2586g3);
    }

    /* renamed from: a */
    public void m13268a() {
        if (C2803p.m15039a()) {
            this.f24940b.m15050a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        C2603i0 c2603i0 = this.f24942d;
        if (c2603i0 != null) {
            c2603i0.m12541a();
            this.f24942d = null;
        }
    }
}
