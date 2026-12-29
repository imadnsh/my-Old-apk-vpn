package io.sentry.transport;

import io.sentry.AbstractC7120b2;
import io.sentry.C6826L;
import io.sentry.C6871W1;
import io.sentry.C7160d2;
import io.sentry.C7201i2;
import io.sentry.C7320r3;
import io.sentry.C7422y;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7128c2;
import io.sentry.ThreadFactoryC6834N;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.cache.InterfaceC7133d;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.hints.AbstractC7188c;
import io.sentry.hints.InterfaceC7189d;
import io.sentry.hints.InterfaceC7193h;
import io.sentry.hints.InterfaceC7196k;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.transport.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7364c implements InterfaceC7368g {

    /* renamed from: a */
    public final C7375n f49357a;

    /* renamed from: b */
    public final InterfaceC7133d f49358b;

    /* renamed from: c */
    public final SentryAndroidOptions f49359c;

    /* renamed from: d */
    public final C7377p f49360d;

    /* renamed from: e */
    public final InterfaceC7369h f49361e;

    /* renamed from: f */
    public final C7366e f49362f;

    /* renamed from: g */
    public volatile RunnableC7363b f49363g;

    /* JADX WARN: Type inference failed for: r3v0, types: [io.sentry.transport.a] */
    public C7364c(SentryAndroidOptions sentryAndroidOptions, C7377p c7377p, InterfaceC7369h interfaceC7369h, C7213c c7213c) {
        int maxQueueSize = sentryAndroidOptions.getMaxQueueSize();
        final InterfaceC7133d envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        final ILogger logger = sentryAndroidOptions.getLogger();
        InterfaceC7128c2 dateProvider = sentryAndroidOptions.getDateProvider();
        C7375n c7375n = new C7375n(maxQueueSize, new ThreadFactoryC6834N(4), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (runnable instanceof RunnableC7363b) {
                    RunnableC7363b runnableC7363b = (RunnableC7363b) runnable;
                    C6826L c6826l = runnableC7363b.f49353b;
                    if (!AbstractC7386b.m31270k(c6826l, InterfaceC7189d.class)) {
                        InterfaceC7133d.this.mo30806p(runnableC7363b.f49352a, c6826l);
                    }
                    Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
                    if (InterfaceC7196k.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b != null) {
                        ((InterfaceC7196k) m30524b).mo30795b(false);
                    }
                    Object m30524b2 = c6826l.m30524b("sentry:typeCheckHint");
                    if (InterfaceC7193h.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b2 != null) {
                        ((InterfaceC7193h) m30524b2).mo30796c(true);
                    }
                    logger.mo30505i(EnumC7361t2.WARNING, "Envelope rejected", new Object[0]);
                }
            }
        }, logger, dateProvider);
        C7366e c7366e = new C7366e(sentryAndroidOptions, c7213c, c7377p);
        this.f49363g = null;
        this.f49357a = c7375n;
        InterfaceC7133d envelopeDiskCache2 = sentryAndroidOptions.getEnvelopeDiskCache();
        AbstractC7386b.m31279t(envelopeDiskCache2, "envelopeCache is required");
        this.f49358b = envelopeDiskCache2;
        this.f49359c = sentryAndroidOptions;
        this.f49360d = c7377p;
        AbstractC7386b.m31279t(interfaceC7369h, "transportGate is required");
        this.f49361e = interfaceC7369h;
        this.f49362f = c7366e;
    }

    @Override // io.sentry.transport.InterfaceC7368g
    /* renamed from: Y */
    public final void mo31245Y(C7213c c7213c, C6826L c6826l) {
        InterfaceC7133d interfaceC7133d;
        boolean z;
        C7213c c7213c2;
        List singletonList;
        Iterable<C7201i2> iterable = (Iterable) c7213c.f48806c;
        boolean m31270k = AbstractC7386b.m31270k(c6826l, InterfaceC7189d.class);
        SentryAndroidOptions sentryAndroidOptions = this.f49359c;
        InterfaceC7133d interfaceC7133d2 = this.f49358b;
        if (m31270k) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Captured Envelope is already cached", new Object[0]);
            interfaceC7133d = C7370i.f49370a;
            z = true;
        } else {
            interfaceC7133d = interfaceC7133d2;
            z = false;
        }
        C7377p c7377p = this.f49360d;
        SentryAndroidOptions sentryAndroidOptions2 = c7377p.f49382b;
        ArrayList arrayList = null;
        for (C7201i2 c7201i2 : iterable) {
            String itemType = c7201i2.f48783a.f48833e.getItemType();
            itemType.getClass();
            switch (itemType) {
                case "attachment":
                    singletonList = Collections.singletonList(EnumC7261p.Attachment);
                    break;
                case "replay_video":
                    singletonList = Collections.singletonList(EnumC7261p.Replay);
                    break;
                case "profile_chunk":
                    singletonList = Arrays.asList(EnumC7261p.ProfileChunkUi, EnumC7261p.ProfileChunk);
                    break;
                case "profile":
                    singletonList = Collections.singletonList(EnumC7261p.Profile);
                    break;
                case "feedback":
                    singletonList = Collections.singletonList(EnumC7261p.Feedback);
                    break;
                case "log":
                    singletonList = Arrays.asList(EnumC7261p.LogItem, EnumC7261p.LogByte);
                    break;
                case "span":
                    singletonList = Collections.singletonList(EnumC7261p.Span);
                    break;
                case "event":
                    singletonList = Collections.singletonList(EnumC7261p.Error);
                    break;
                case "trace_metric":
                    singletonList = Arrays.asList(EnumC7261p.TraceMetric, EnumC7261p.TraceMetricByte);
                    break;
                case "check_in":
                    singletonList = Collections.singletonList(EnumC7261p.Monitor);
                    break;
                case "session":
                    singletonList = Collections.singletonList(EnumC7261p.Session);
                    break;
                case "transaction":
                    singletonList = Collections.singletonList(EnumC7261p.Transaction);
                    break;
                default:
                    singletonList = Collections.singletonList(EnumC7261p.Unknown);
                    break;
            }
            Iterator it = singletonList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (c7377p.m31256e((EnumC7261p) it.next())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c7201i2);
                    sentryAndroidOptions2.getClientReportRecorder().mo31012j(EnumC7149d.RATELIMIT_BACKOFF, c7201i2);
                }
            }
        }
        if (arrayList != null) {
            sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.WARNING, "%d envelope items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
            ArrayList arrayList2 = new ArrayList();
            for (C7201i2 c7201i22 : iterable) {
                if (!arrayList.contains(c7201i22)) {
                    arrayList2.add(c7201i22);
                }
            }
            if (arrayList2.isEmpty()) {
                sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
                Object m30524b = c6826l.m30524b("sentry:typeCheckHint");
                if (InterfaceC7196k.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b != null) {
                    ((InterfaceC7196k) m30524b).mo30795b(false);
                }
                Object m30524b2 = c6826l.m30524b("sentry:typeCheckHint");
                if (InterfaceC7193h.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b2 != null) {
                    ((InterfaceC7193h) m30524b2).mo30796c(false);
                }
                Object m30524b3 = c6826l.m30524b("sentry:typeCheckHint");
                if (AbstractC7188c.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) && m30524b3 != null) {
                    ((AbstractC7188c) m30524b3).f48774a.countDown();
                    sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
                }
                c7213c2 = null;
            } else {
                c7213c2 = new C7213c((C7160d2) c7213c.f48805b, arrayList2);
            }
        } else {
            c7213c2 = c7213c;
        }
        if (c7213c2 == null) {
            if (z) {
                interfaceC7133d2.mo30968G(c7213c);
                return;
            }
            return;
        }
        if (C7320r3.class.isInstance(c6826l.m30524b("sentry:typeCheckHint"))) {
            c7213c2 = sentryAndroidOptions.getClientReportRecorder().mo31013m(c7213c2);
        }
        Future submit = this.f49357a.submit(new RunnableC7363b(this, c7213c2, c6826l, interfaceC7133d));
        if (submit != null && submit.isCancelled()) {
            sentryAndroidOptions.getClientReportRecorder().mo31014r(EnumC7149d.QUEUE_OVERFLOW, c7213c2);
            return;
        }
        Object m30524b4 = c6826l.m30524b("sentry:typeCheckHint");
        if (!C7422y.class.isInstance(c6826l.m30524b("sentry:typeCheckHint")) || m30524b4 == null) {
            return;
        }
        C7422y c7422y = (C7422y) m30524b4;
        c7422y.f49519g.add(c7422y.f49518f);
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Envelope enqueued", new Object[0]);
    }

    @Override // io.sentry.transport.InterfaceC7368g
    /* renamed from: a */
    public final void mo31246a(long j) {
        C7375n c7375n = this.f49357a;
        c7375n.getClass();
        try {
            C6871W1 c6871w1 = c7375n.f49380e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c6871w1.getClass();
            ((C7378q) c6871w1.f47566b).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e) {
            c7375n.f49378c.mo30504f(EnumC7361t2.ERROR, "Failed to wait till idle", e);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.transport.InterfaceC7368g
    /* renamed from: b */
    public final void mo31247b(boolean z) {
        this.f49360d.close();
        this.f49357a.shutdown();
        this.f49359c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Shutting down", new Object[0]);
        if (z) {
            return;
        }
        try {
            long flushTimeoutMillis = this.f49359c.getFlushTimeoutMillis();
            if (this.f49357a.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.f49359c.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
            this.f49357a.shutdownNow();
            if (this.f49363g != null) {
                this.f49357a.getRejectedExecutionHandler().rejectedExecution(this.f49363g, this.f49357a);
            }
        } catch (InterruptedException unused) {
            this.f49359c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        mo31247b(false);
    }

    @Override // io.sentry.transport.InterfaceC7368g
    /* renamed from: d */
    public final boolean mo31248d() {
        boolean z;
        C7377p c7377p = this.f49360d;
        c7377p.getClass();
        c7377p.f49381a.getClass();
        Date date = new Date(System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = c7377p.f49383c;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Date date2 = (Date) concurrentHashMap.get((EnumC7261p) it.next());
            if (date2 != null && !date.after(date2)) {
                z = true;
                break;
            }
        }
        C7375n c7375n = this.f49357a;
        AbstractC7120b2 abstractC7120b2 = c7375n.f49377b;
        return (z || (abstractC7120b2 != null && (c7375n.f49379d.now().mo30440b(abstractC7120b2) > 2000000000L ? 1 : (c7375n.f49379d.now().mo30440b(abstractC7120b2) == 2000000000L ? 0 : -1)) < 0)) ? false : true;
    }

    @Override // io.sentry.transport.InterfaceC7368g
    /* renamed from: f */
    public final C7377p mo31249f() {
        return this.f49360d;
    }
}
