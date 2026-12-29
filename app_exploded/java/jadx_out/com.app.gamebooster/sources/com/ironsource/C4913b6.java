package com.ironsource;

import com.ironsource.InterfaceC3733Yf;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;
import p000.C10502cl2;

/* renamed from: com.ironsource.b6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4913b6 implements InterfaceC3733Yf {

    /* renamed from: a */
    private final ScheduledExecutorService f34541a;

    public C4913b6(ScheduledExecutorService scheduledExecutorService) {
        AbstractC10379bz0.m10865q(scheduledExecutorService, "executor");
        this.f34541a = scheduledExecutorService;
    }

    @Override // com.ironsource.InterfaceC3733Yf
    /* renamed from: a */
    public InterfaceC3733Yf.a mo20291a(long j, Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        return new C10502cl2(this.f34541a.schedule(runnable, j, TimeUnit.MILLISECONDS), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m21194a(ScheduledFuture scheduledFuture) {
        scheduledFuture.cancel(false);
    }
}
