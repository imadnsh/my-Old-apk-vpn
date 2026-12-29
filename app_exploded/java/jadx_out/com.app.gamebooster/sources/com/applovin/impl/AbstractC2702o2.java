package com.applovin.impl;

import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import java.util.concurrent.TimeUnit;
import p000.RunnableC11882lA2;

/* renamed from: com.applovin.impl.o2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2702o2 {

    /* renamed from: a */
    private static boolean f25162a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m13547a(C2782l c2782l) {
        if (f25162a) {
            return;
        }
        c2782l.m14617E().m12563a(C2595h2.f24298e1, "no_ads_loaded");
    }

    /* renamed from: b */
    public static void m13548b(C2782l c2782l) {
        Long l = (Long) c2782l.m14652a(AbstractC2833v3.f26146A8);
        if (l.longValue() <= 0) {
            return;
        }
        c2782l.m14706s0().m12643a(new C2854x6(c2782l, true, "submitIntegrationErrorReport", new RunnableC11882lA2(4, c2782l)), C2609i6.b.OTHER, TimeUnit.SECONDS.toMillis(l.longValue()));
    }

    /* renamed from: a */
    public static void m13546a() {
        f25162a = true;
    }
}
