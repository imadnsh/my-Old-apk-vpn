package io.sentry.hints;

import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.protocol.C7307w;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.hints.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC7188c implements InterfaceC7191f {

    /* renamed from: a */
    public final CountDownLatch f48774a = new CountDownLatch(1);

    /* renamed from: b */
    public final long f48775b;

    /* renamed from: c */
    public final ILogger f48776c;

    public AbstractC7188c(long j, ILogger iLogger) {
        this.f48775b = j;
        this.f48776c = iLogger;
    }

    @Override // io.sentry.hints.InterfaceC7191f
    /* renamed from: d */
    public final boolean mo30797d() {
        try {
            return this.f48774a.await(this.f48775b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.f48776c.mo30504f(EnumC7361t2.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e);
            return false;
        }
    }

    /* renamed from: f */
    public abstract boolean mo30702f(C7307w c7307w);

    /* renamed from: g */
    public abstract void mo30703g(C7307w c7307w);
}
