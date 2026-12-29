package com.ironsource;

import com.ironsource.C5126m4;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p000.AbstractC10379bz0;
import p000.KI1;

/* renamed from: com.ironsource.ne */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5202ne implements InterfaceC4945d0<KI1> {

    /* renamed from: a */
    private final InterfaceC5450z1 f36749a;

    /* renamed from: b */
    private final Executor f36750b;

    public C5202ne(InterfaceC5450z1 interfaceC5450z1, Executor executor) {
        AbstractC10379bz0.m10865q(interfaceC5450z1, "analytics");
        AbstractC10379bz0.m10865q(executor, "callbackExecutor");
        this.f36749a = interfaceC5450z1;
        this.f36750b = executor;
    }

    @Override // com.ironsource.InterfaceC4945d0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public KI1 mo19181a(C4955da c4955da, C5209o2 c5209o2) {
        ConcurrentHashMap concurrentHashMap;
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(c5209o2, "auctionDataReporter");
        C4926c0 c4926c0 = new C4926c0(new C3694Wc());
        InterfaceC5450z1 interfaceC5450z1 = this.f36749a;
        concurrentHashMap = C5221oe.f36965a;
        return new KI1(new C5259qe(c4955da, c4926c0, c5209o2, interfaceC5450z1, null, null, null, null, concurrentHashMap, 240, null));
    }
}
