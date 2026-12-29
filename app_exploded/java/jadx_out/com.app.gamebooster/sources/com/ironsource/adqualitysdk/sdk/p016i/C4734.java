package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.צּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4734 extends ThreadPoolExecutor implements InterfaceC4213, AutoCloseable {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4709 f34045;

    /* renamed from: ﾒ */
    public final C4293 f34046;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C4734(com.ironsource.adqualitysdk.sdk.p016i.C4709 r8, java.util.concurrent.ThreadPoolExecutor r9, com.ironsource.adqualitysdk.sdk.p016i.C4293 r10) {
        /*
            r7 = this;
            r7.f34045 = r8
            int r1 = r9.getCorePoolSize()
            int r2 = r9.getMaximumPoolSize()
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r3 = r9.getKeepAliveTime(r5)
            java.util.concurrent.BlockingQueue r6 = r9.getQueue()
            r0 = r7
            r0.<init>(r1, r2, r3, r5, r6)
            r0.f34046 = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4734.<init>(com.ironsource.adqualitysdk.sdk.i.宀, java.util.concurrent.ThreadPoolExecutor, com.ironsource.adqualitysdk.sdk.i.า):void");
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        if (this == ForkJoinPool.commonPool() || (isTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f34045.m20649(this, this.f34046, StringFog.decrypt("wJ0TkzSBilD7rQWOI5SWR/HxM5M0gYpQ8Q==\n", "lN9W61Hi/yQ=\n"), runnable);
        super.execute(runnable);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4213
    /* renamed from: ﾒ */
    public final Object mo20488() {
        return this;
    }
}
