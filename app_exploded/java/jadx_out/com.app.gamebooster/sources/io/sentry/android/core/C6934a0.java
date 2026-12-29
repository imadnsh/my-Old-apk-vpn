package io.sentry.android.core;

import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.hints.InterfaceC7189d;
import io.sentry.hints.InterfaceC7191f;
import io.sentry.hints.InterfaceC7193h;
import io.sentry.hints.InterfaceC7196k;
import io.sentry.util.AbstractC7386b;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.android.core.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6934a0 implements InterfaceC7189d, InterfaceC7193h, InterfaceC7196k, InterfaceC7191f {

    /* renamed from: d */
    public final long f47869d;

    /* renamed from: e */
    public final ILogger f47870e;

    /* renamed from: c */
    public CountDownLatch f47868c = new CountDownLatch(1);

    /* renamed from: a */
    public boolean f47866a = false;

    /* renamed from: b */
    public boolean f47867b = false;

    public C6934a0(long j, ILogger iLogger) {
        this.f47869d = j;
        AbstractC7386b.m31279t(iLogger, "ILogger is required.");
        this.f47870e = iLogger;
    }

    @Override // io.sentry.hints.InterfaceC7193h
    /* renamed from: a */
    public final boolean mo30794a() {
        return this.f47866a;
    }

    @Override // io.sentry.hints.InterfaceC7196k
    /* renamed from: b */
    public final void mo30795b(boolean z) {
        this.f47867b = z;
        this.f47868c.countDown();
    }

    @Override // io.sentry.hints.InterfaceC7193h
    /* renamed from: c */
    public final void mo30796c(boolean z) {
        this.f47866a = z;
    }

    @Override // io.sentry.hints.InterfaceC7191f
    /* renamed from: d */
    public final boolean mo30797d() {
        try {
            return this.f47868c.await(this.f47869d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.f47870e.mo30504f(EnumC7361t2.ERROR, "Exception while awaiting on lock.", e);
            return false;
        }
    }

    @Override // io.sentry.hints.InterfaceC7196k
    /* renamed from: e */
    public final boolean mo30798e() {
        return this.f47867b;
    }
}
