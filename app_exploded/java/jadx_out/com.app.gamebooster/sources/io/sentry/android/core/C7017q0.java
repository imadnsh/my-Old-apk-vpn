package io.sentry.android.core;

import android.os.Bundle;
import android.os.ProfilingResult;
import android.os.SystemClock;
import io.sentry.AbstractC6855S1;
import io.sentry.AbstractC7120b2;
import io.sentry.C6793C2;
import io.sentry.C7127c1;
import io.sentry.C7260o3;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.EnumC7416w1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6865V;
import io.sentry.InterfaceC7182h0;
import io.sentry.InterfaceC7256o;
import io.sentry.android.core.internal.profiling.C6970a;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.profiling.EnumC7270c;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import io.sentry.transport.InterfaceC7376o;
import io.sentry.util.AbstractC7399o;
import io.sentry.util.C7385a;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import p000.C7465jM;
import p000.ExecutorC0308Eh;

/* renamed from: io.sentry.android.core.q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7017q0 implements InterfaceC6865V, InterfaceC7376o {

    /* renamed from: a */
    public final ILogger f48201a;

    /* renamed from: b */
    public final C7016q f48202b;

    /* renamed from: c */
    public final C7018r f48203c;

    /* renamed from: e */
    public final C7465jM f48205e;

    /* renamed from: g */
    public InterfaceC7182h0 f48207g;

    /* renamed from: h */
    public InterfaceC7256o f48208h;

    /* renamed from: i */
    public Future f48209i;

    /* renamed from: j */
    public C7307w f48210j;

    /* renamed from: k */
    public C7307w f48211k;

    /* renamed from: l */
    public final AtomicBoolean f48212l;

    /* renamed from: m */
    public AbstractC7120b2 f48213m;

    /* renamed from: n */
    public boolean f48214n;

    /* renamed from: o */
    public boolean f48215o;

    /* renamed from: p */
    public boolean f48216p;

    /* renamed from: q */
    public int f48217q;

    /* renamed from: r */
    public final C7385a f48218r;

    /* renamed from: s */
    public final ArrayDeque f48219s;

    /* renamed from: t */
    public final C7385a f48220t;

    /* renamed from: d */
    public C7023t0 f48204d = null;

    /* renamed from: f */
    public boolean f48206f = false;

    public C7017q0(ILogger iLogger, C6992p c6992p, C7016q c7016q, C7018r c7018r) {
        C7307w c7307w = C7307w.f49159b;
        this.f48210j = c7307w;
        this.f48211k = c7307w;
        this.f48212l = new AtomicBoolean(false);
        this.f48213m = new C6793C2();
        this.f48214n = true;
        this.f48215o = false;
        this.f48216p = false;
        this.f48217q = 0;
        this.f48218r = new C7385a();
        this.f48219s = new ArrayDeque(10);
        this.f48220t = new C7385a();
        this.f48201a = iLogger;
        this.f48205e = new C7465jM(c6992p);
        this.f48202b = c7016q;
        this.f48203c = c7018r;
    }

    /* renamed from: a */
    public final boolean m30866a() {
        C7385a c7385a = this.f48218r;
        c7385a.m31259c();
        try {
            boolean z = this.f48206f;
            c7385a.close();
            return z;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: b */
    public final void mo30622b(boolean z) {
        EnumC7270c enumC7270c;
        C7385a c7385a = this.f48218r;
        c7385a.m31259c();
        try {
            this.f48217q = 0;
            this.f48215o = true;
            if (z) {
                this.f48212l.set(true);
                m30869k(false);
                C7385a c7385a2 = this.f48220t;
                c7385a2.m31259c();
                try {
                    C6970a c6970a = (C6970a) this.f48219s.peekLast();
                    if (c6970a != null) {
                        synchronized (c6970a) {
                            enumC7270c = c6970a.f48015d;
                        }
                        if (enumC7270c == EnumC7270c.UNKNOWN) {
                            c6970a.m30820a(EnumC7270c.NOT_RECORDED);
                        }
                    }
                    c7385a2.close();
                } finally {
                }
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: c */
    public final void mo30623c(EnumC7416w1 enumC7416w1, C7260o3 c7260o3) {
        C7385a c7385a = this.f48218r;
        c7385a.m31259c();
        try {
            if (this.f48214n) {
                this.f48216p = c7260o3.m31208b(AbstractC7399o.m31303a().m31300c());
                this.f48214n = false;
            }
            boolean z = this.f48216p;
            ILogger iLogger = this.f48201a;
            if (!z) {
                iLogger.mo30505i(EnumC7361t2.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                c7385a.close();
                return;
            }
            int i = AbstractC7006p0.f48156a[enumC7416w1.ordinal()];
            if (i == 1) {
                this.f48217q = Math.max(0, this.f48217q) + 1;
            } else if (i == 2 && m30866a()) {
                iLogger.mo30505i(EnumC7361t2.WARNING, "Unexpected call to startProfiler(MANUAL) while profiler already running. Skipping.", new Object[0]);
                c7385a.close();
                return;
            }
            if (!m30866a()) {
                iLogger.mo30505i(EnumC7361t2.DEBUG, "Started Profiler.", new Object[0]);
                this.f48215o = false;
                m30868j();
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: d */
    public final void mo30624d() {
        C7385a c7385a = this.f48218r;
        c7385a.m31259c();
        try {
            this.f48214n = true;
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: e */
    public final EnumC7270c mo30625e(C7307w c7307w, AbstractC7120b2 abstractC7120b2, AbstractC7120b2 abstractC7120b22) {
        EnumC7270c enumC7270c;
        C7385a c7385a = this.f48220t;
        c7385a.m31259c();
        try {
            Iterator it = this.f48219s.iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                C6970a c6970a = (C6970a) it.next();
                if (c6970a.f48012a.equals(c7307w)) {
                    if (!(abstractC7120b22.mo30440b(c6970a.f48013b) < 0)) {
                        AbstractC7120b2 abstractC7120b23 = c6970a.f48014c;
                        if (abstractC7120b23 != null) {
                            if (abstractC7120b2.mo30440b(abstractC7120b23) > 0) {
                                continue;
                            }
                        }
                        synchronized (c6970a) {
                            enumC7270c = c6970a.f48015d;
                        }
                        EnumC7270c enumC7270c2 = EnumC7270c.RECORDED;
                        if (enumC7270c == enumC7270c2) {
                            c7385a.close();
                            return enumC7270c2;
                        }
                        if (enumC7270c == EnumC7270c.UNKNOWN) {
                            z = true;
                        } else {
                            z2 = true;
                        }
                    }
                }
            }
            if (z) {
                EnumC7270c enumC7270c3 = EnumC7270c.UNKNOWN;
                c7385a.close();
                return enumC7270c3;
            }
            if (z2) {
                EnumC7270c enumC7270c4 = EnumC7270c.NOT_RECORDED;
                c7385a.close();
                return enumC7270c4;
            }
            EnumC7270c enumC7270c5 = EnumC7270c.UNKNOWN;
            c7385a.close();
            return enumC7270c5;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: f */
    public final void mo30626f(EnumC7416w1 enumC7416w1) {
        C7385a c7385a = this.f48218r;
        c7385a.m31259c();
        try {
            int i = AbstractC7006p0.f48156a[enumC7416w1.ordinal()];
            if (i == 1) {
                int i2 = this.f48217q - 1;
                this.f48217q = i2;
                int max = Math.max(0, i2);
                this.f48217q = max;
                if (max > 0) {
                    c7385a.close();
                    return;
                }
                this.f48215o = true;
            } else if (i == 2) {
                this.f48215o = true;
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: g */
    public final C7307w mo30627g() {
        C7385a c7385a = this.f48218r;
        c7385a.m31259c();
        try {
            C7307w c7307w = this.f48210j;
            c7385a.close();
            return c7307w;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: h */
    public final InterfaceC7182h0 m30867h() {
        InterfaceC7182h0 interfaceC7182h0 = this.f48207g;
        if (interfaceC7182h0 != null && interfaceC7182h0 != C7127c1.f48594b) {
            return interfaceC7182h0;
        }
        InterfaceC7182h0 m30601d = AbstractC6855S1.m30601d();
        if (m30601d == C7127c1.f48594b) {
            this.f48201a.mo30505i(EnumC7361t2.ERROR, "PerfettoContinuousProfiler: scopes not available. This is unexpected.", new Object[0]);
            return m30601d;
        }
        this.f48207g = m30601d;
        this.f48208h = m30601d.mo30560j().getCompositePerformanceCollector();
        C7377p mo30556f = m30601d.mo30556f();
        if (mo30556f != null) {
            mo30556f.f49384d.add(this);
        }
        return this.f48207g;
    }

    @Override // io.sentry.transport.InterfaceC7376o
    /* renamed from: i */
    public final void mo30812i(C7377p c7377p) {
        if (c7377p.m31256e(EnumC7261p.All) || c7377p.m31256e(EnumC7261p.ProfileChunkUi)) {
            C7385a c7385a = this.f48218r;
            c7385a.m31259c();
            try {
                this.f48201a.mo30505i(EnumC7361t2.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                m30869k(false);
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [io.sentry.android.core.s0] */
    /* renamed from: j */
    public final void m30868j() {
        InterfaceC7182h0 m30867h = m30867h();
        C7377p mo30556f = m30867h.mo30556f();
        if (mo30556f != null && (mo30556f.m31256e(EnumC7261p.All) || mo30556f.m31256e(EnumC7261p.ProfileChunkUi))) {
            this.f48201a.mo30505i(EnumC7361t2.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            m30869k(false);
            return;
        }
        if (m30867h.mo30560j().getConnectionStatusProvider().mo30618z() == EnumC6853S.DISCONNECTED) {
            this.f48201a.mo30505i(EnumC7361t2.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
            m30869k(false);
            return;
        }
        this.f48213m = m30867h.mo30560j().getDateProvider().now();
        this.f48204d = (C7023t0) this.f48203c.get();
        C7307w c7307w = C7307w.f49159b;
        if (c7307w.equals(this.f48210j)) {
            this.f48210j = new C7307w();
        }
        C6970a c6970a = new C6970a(this.f48210j, this.f48213m);
        ArrayDeque arrayDeque = this.f48219s;
        C7385a c7385a = this.f48220t;
        c7385a.m31259c();
        try {
            if (arrayDeque.size() == 10) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(c6970a);
            c7385a.close();
            final C7023t0 c7023t0 = this.f48204d;
            if (c7023t0.f48233h) {
                c7023t0.f48226a.mo30505i(EnumC7361t2.WARNING, "PerfettoProfiler was already started.", new Object[0]);
            } else {
                c7023t0.f48233h = true;
                if (c7023t0.f48228c == null) {
                    c7023t0.f48226a.mo30505i(EnumC7361t2.WARNING, "ProfilingManager is not available.", new Object[0]);
                } else {
                    c7023t0.f48234i = c6970a;
                    Bundle bundle = new Bundle();
                    bundle.putInt("KEY_DURATION_MS", (int) 60000);
                    bundle.putInt("KEY_FREQUENCY_HZ", 101);
                    try {
                        c7023t0.f48228c.requestProfiling(3, bundle, "sentry-profiling", c7023t0.f48229d, new ExecutorC0308Eh(2), new Consumer() { // from class: io.sentry.android.core.s0
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                C7023t0 c7023t02 = C7023t0.this;
                                ProfilingResult profilingResult = (ProfilingResult) obj;
                                c7023t02.f48226a.mo30505i(EnumC7361t2.DEBUG, "Perfetto ProfilingResult received: errorCode=%d, filePath=%s", Integer.valueOf(profilingResult.getErrorCode()), profilingResult.getResultFilePath());
                                C6970a c6970a2 = c7023t02.f48234i;
                                if (c6970a2 != null && profilingResult.getErrorCode() != 0) {
                                    c6970a2.m30820a(EnumC7270c.NOT_RECORDED);
                                }
                                synchronized (c7023t02.f48230e) {
                                    try {
                                        c7023t02.f48231f = profilingResult;
                                        Consumer consumer = c7023t02.f48232g;
                                        if (consumer != null) {
                                            consumer.accept(c7023t02.m30879b(profilingResult));
                                            c7023t02.f48232g = null;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        });
                        this.f48206f = true;
                        if (this.f48211k.equals(c7307w)) {
                            this.f48211k = new C7307w();
                        }
                        C7465jM c7465jM = this.f48205e;
                        InterfaceC7256o interfaceC7256o = this.f48208h;
                        String m31222a = this.f48211k.m31222a();
                        c7465jM.f49956d = interfaceC7256o;
                        c7465jM.f49957e = m31222a;
                        c7465jM.f49953a = SystemClock.elapsedRealtimeNanos();
                        ((ConcurrentLinkedDeque) c7465jM.f49958f).clear();
                        ((ConcurrentLinkedDeque) c7465jM.f49959g).clear();
                        ((ConcurrentLinkedDeque) c7465jM.f49960h).clear();
                        c7465jM.f49955c = ((C6992p) c7465jM.f49954b).m30843b(new C7024u(c7465jM, 1));
                        if (interfaceC7256o != null) {
                            interfaceC7256o.mo30615f(m31222a);
                        }
                        try {
                            this.f48209i = this.f48202b.f48200b.getExecutorService().mo31123a(60000L, new RunnableC7022t(this, 4));
                            return;
                        } catch (RejectedExecutionException e) {
                            this.f48201a.mo30504f(EnumC7361t2.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e);
                            this.f48215o = true;
                            return;
                        }
                    } catch (Throwable th) {
                        c7023t0.f48226a.mo30504f(EnumC7361t2.ERROR, "Failed to request Profiling.", th);
                        c7023t0.f48234i = null;
                    }
                }
            }
            C7385a c7385a2 = this.f48220t;
            c7385a2.m31259c();
            try {
                this.f48219s.remove(c6970a);
                c7385a2.close();
                C7307w c7307w2 = C7307w.f49159b;
                this.f48210j = c7307w2;
                this.f48211k = c7307w2;
                this.f48201a.mo30505i(EnumC7361t2.ERROR, "Failed to start Perfetto profiling.", new Object[0]);
            } catch (Throwable th2) {
                try {
                    c7385a2.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            try {
                c7385a.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f2  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m30869k(boolean r28) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C7017q0.m30869k(boolean):void");
    }
}
