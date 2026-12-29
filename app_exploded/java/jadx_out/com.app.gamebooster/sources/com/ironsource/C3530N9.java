package com.ironsource;

import com.ironsource.C5126m4;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p000.AbstractC10379bz0;
import p000.C9188Jy0;

/* renamed from: com.ironsource.N9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3530N9 implements InterfaceC4945d0<C9188Jy0> {

    /* renamed from: a */
    private final InterfaceC5450z1 f29017a;

    /* renamed from: b */
    private final Executor f29018b;

    public C3530N9(InterfaceC5450z1 interfaceC5450z1, Executor executor) {
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(executor, "callbackExecutor");
        this.f29017a = interfaceC5450z1;
        this.f29018b = executor;
    }

    @Override // com.ironsource.InterfaceC4945d0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C9188Jy0 mo19181a(C4955da c4955da, C5209o2 c5209o2) {
        ConcurrentHashMap concurrentHashMap;
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c5209o2, "auctionDataReporter");
        C4926c0 c4926c0 = new C4926c0(new C3694Wc());
        InterfaceC5450z1 interfaceC5450z1 = this.f29017a;
        concurrentHashMap = C3548O9.f29511a;
        return new C9188Jy0(new C3566P9(c4955da, c4926c0, c5209o2, interfaceC5450z1, null, null, null, null, concurrentHashMap, 240, null));
    }
}
