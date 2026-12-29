package io.sentry;

import io.sentry.hints.InterfaceC7189d;
import io.sentry.hints.InterfaceC7191f;
import io.sentry.hints.InterfaceC7193h;
import io.sentry.hints.InterfaceC7196k;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7422y implements InterfaceC7189d, InterfaceC7193h, InterfaceC7196k, InterfaceC7191f {

    /* renamed from: a */
    public boolean f49513a = false;

    /* renamed from: b */
    public boolean f49514b = false;

    /* renamed from: c */
    public final CountDownLatch f49515c = new CountDownLatch(1);

    /* renamed from: d */
    public final long f49516d;

    /* renamed from: e */
    public final ILogger f49517e;

    /* renamed from: f */
    public final String f49518f;

    /* renamed from: g */
    public final Queue f49519g;

    public C7422y(long j, ILogger iLogger, String str, C7246m3 c7246m3) {
        this.f49516d = j;
        this.f49518f = str;
        this.f49519g = c7246m3;
        this.f49517e = iLogger;
    }

    @Override // io.sentry.hints.InterfaceC7193h
    /* renamed from: a */
    public final boolean mo30794a() {
        return this.f49513a;
    }

    @Override // io.sentry.hints.InterfaceC7196k
    /* renamed from: b */
    public final void mo30795b(boolean z) {
        this.f49514b = z;
        this.f49515c.countDown();
    }

    @Override // io.sentry.hints.InterfaceC7193h
    /* renamed from: c */
    public final void mo30796c(boolean z) {
        this.f49513a = z;
    }

    @Override // io.sentry.hints.InterfaceC7191f
    /* renamed from: d */
    public final boolean mo30797d() {
        try {
            return this.f49515c.await(this.f49516d, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.f49517e.mo30504f(EnumC7361t2.ERROR, "Exception while awaiting on lock.", e);
            return false;
        }
    }

    @Override // io.sentry.hints.InterfaceC7196k
    /* renamed from: e */
    public final boolean mo30798e() {
        return this.f49514b;
    }
}
