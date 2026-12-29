package io.sentry.logger;

import io.sentry.C6871W1;
import io.sentry.C7245m2;
import io.sentry.C7409v2;
import io.sentry.C7417w2;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.RunnableC6850R0;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.clientreport.InterfaceC7151f;
import io.sentry.transport.C7378q;
import io.sentry.util.AbstractC7388d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C11569jG0;

/* renamed from: io.sentry.logger.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C7240d implements InterfaceC7238b {

    /* renamed from: a */
    public final SentryAndroidOptions f48865a;

    /* renamed from: b */
    public final C11569jG0 f48866b;

    /* renamed from: c */
    public final ConcurrentLinkedQueue f48867c;

    /* renamed from: d */
    public final C7245m2 f48868d;

    /* renamed from: e */
    public final AtomicBoolean f48869e;

    /* renamed from: f */
    public volatile boolean f48870f;

    /* renamed from: g */
    public final C6871W1 f48871g;

    public C7240d(SentryAndroidOptions sentryAndroidOptions, C11569jG0 c11569jG0) {
        C7245m2 c7245m2 = new C7245m2(sentryAndroidOptions);
        this.f48869e = new AtomicBoolean(false);
        this.f48870f = false;
        this.f48871g = new C6871W1(10);
        this.f48865a = sentryAndroidOptions;
        this.f48866b = c11569jG0;
        this.f48867c = new ConcurrentLinkedQueue();
        this.f48868d = c7245m2;
    }

    @Override // io.sentry.logger.InterfaceC7238b
    /* renamed from: a */
    public final void mo31184a(long j) {
        m31187f(true);
        try {
            C6871W1 c6871w1 = this.f48871g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c6871w1.getClass();
            ((C7378q) c6871w1.f47566b).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e) {
            this.f48865a.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to flush log events", e);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.logger.InterfaceC7238b
    /* renamed from: b */
    public void mo30849b(boolean z) {
        this.f48870f = true;
        if (z) {
            m31187f(true);
            this.f48868d.submit(new RunnableC7022t(this, 14));
        } else {
            this.f48868d.mo31124b(this.f48865a.getShutdownTimeoutMillis());
            while (!this.f48867c.isEmpty()) {
                m31186c();
            }
        }
    }

    /* renamed from: c */
    public final void m31186c() {
        ArrayList arrayList = new ArrayList(100);
        do {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.f48867c;
            C7409v2 c7409v2 = (C7409v2) concurrentLinkedQueue.poll();
            if (c7409v2 != null) {
                arrayList.add(c7409v2);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 100);
        if (arrayList.isEmpty()) {
            return;
        }
        C7417w2 c7417w2 = new C7417w2(arrayList, 0);
        C11569jG0 c11569jG0 = this.f48866b;
        c11569jG0.getClass();
        try {
            c11569jG0.m31460C(c11569jG0.m31468p(c7417w2), null);
        } catch (IOException e) {
            ((SentryAndroidOptions) c11569jG0.f49897b).getLogger().mo30503d(EnumC7361t2.WARNING, e, "Capturing logs failed.", new Object[0]);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            C7378q c7378q = (C7378q) this.f48871g.f47566b;
            int i2 = C7378q.f49387a;
            c7378q.releaseShared(1);
        }
    }

    @Override // io.sentry.logger.InterfaceC7238b
    /* renamed from: d */
    public final void mo31185d(C7409v2 c7409v2) {
        if (this.f48870f) {
            return;
        }
        if (C7378q.m31257a((C7378q) this.f48871g.f47566b) < 1000) {
            C7378q.m31258b((C7378q) this.f48871g.f47566b);
            this.f48867c.offer(c7409v2);
            m31187f(false);
        } else {
            InterfaceC7151f clientReportRecorder = this.f48865a.getClientReportRecorder();
            EnumC7149d enumC7149d = EnumC7149d.QUEUE_OVERFLOW;
            clientReportRecorder.mo31010a(enumC7149d, EnumC7261p.LogItem);
            this.f48865a.getClientReportRecorder().mo31011g(enumC7149d, EnumC7261p.LogByte, AbstractC7388d.m31288b(this.f48865a.getSerializer(), this.f48865a.getLogger(), c7409v2));
        }
    }

    /* renamed from: f */
    public final void m31187f(boolean z) {
        AtomicBoolean atomicBoolean = this.f48869e;
        if (z) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            this.f48868d.mo31123a(z ? 0 : 5000, new RunnableC6850R0(this, 8));
        } catch (RejectedExecutionException e) {
            atomicBoolean.set(false);
            this.f48865a.getLogger().mo30504f(EnumC7361t2.WARNING, "Logs batch processor flush task rejected", e);
        }
    }
}
