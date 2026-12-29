package io.sentry.android.core;

import io.sentry.AbstractC6855S1;
import io.sentry.AbstractC7120b2;
import io.sentry.C6793C2;
import io.sentry.C6864U2;
import io.sentry.C7127c1;
import io.sentry.C7260o3;
import io.sentry.C7360t1;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.EnumC7416w1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6865V;
import io.sentry.InterfaceC7182h0;
import io.sentry.InterfaceC7233l0;
import io.sentry.InterfaceC7256o;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.profiling.EnumC7270c;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import io.sentry.transport.InterfaceC7376o;
import io.sentry.util.AbstractC7399o;
import io.sentry.util.C7385a;
import io.sentry.util.InterfaceC7389e;
import java.util.ArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.Zn2;

/* renamed from: io.sentry.android.core.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6958i implements InterfaceC6865V, InterfaceC7376o {

    /* renamed from: a */
    public final ILogger f47951a;

    /* renamed from: b */
    public final String f47952b;

    /* renamed from: c */
    public final int f47953c;

    /* renamed from: d */
    public final InterfaceC7389e f47954d;

    /* renamed from: e */
    public final C6926T f47955e;

    /* renamed from: g */
    public final C6992p f47957g;

    /* renamed from: j */
    public InterfaceC7182h0 f47960j;

    /* renamed from: k */
    public Future f47961k;

    /* renamed from: l */
    public InterfaceC7256o f47962l;

    /* renamed from: n */
    public C7307w f47964n;

    /* renamed from: o */
    public C7307w f47965o;

    /* renamed from: p */
    public final AtomicBoolean f47966p;

    /* renamed from: q */
    public AbstractC7120b2 f47967q;

    /* renamed from: r */
    public volatile boolean f47968r;

    /* renamed from: s */
    public boolean f47969s;

    /* renamed from: t */
    public boolean f47970t;

    /* renamed from: u */
    public int f47971u;

    /* renamed from: v */
    public final C7385a f47972v;

    /* renamed from: w */
    public final C7385a f47973w;

    /* renamed from: f */
    public boolean f47956f = false;

    /* renamed from: h */
    public C7028w f47958h = null;

    /* renamed from: i */
    public boolean f47959i = false;

    /* renamed from: m */
    public final ArrayList f47963m = new ArrayList();

    public C6958i(C6926T c6926t, C6992p c6992p, ILogger iLogger, String str, int i, InterfaceC7389e interfaceC7389e) {
        C7307w c7307w = C7307w.f49159b;
        this.f47964n = c7307w;
        this.f47965o = c7307w;
        this.f47966p = new AtomicBoolean(false);
        this.f47967q = new C6793C2();
        this.f47968r = true;
        this.f47969s = false;
        this.f47970t = false;
        this.f47971u = 0;
        this.f47972v = new C7385a();
        this.f47973w = new C7385a();
        this.f47951a = iLogger;
        this.f47957g = c6992p;
        this.f47955e = c6926t;
        this.f47952b = str;
        this.f47953c = i;
        this.f47954d = interfaceC7389e;
    }

    /* renamed from: a */
    public final void m30810a() {
        InterfaceC7182h0 interfaceC7182h0 = this.f47960j;
        if ((interfaceC7182h0 == null || interfaceC7182h0 == C7127c1.f48594b) && AbstractC6855S1.m30601d() != C7127c1.f48594b) {
            this.f47960j = AbstractC6855S1.m30601d();
            this.f47962l = AbstractC6855S1.m30601d().mo30560j().getCompositePerformanceCollector();
            C7377p mo30556f = this.f47960j.mo30556f();
            if (mo30556f != null) {
                mo30556f.f49384d.add(this);
            }
        }
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: b */
    public final void mo30622b(boolean z) {
        C7385a c7385a = this.f47972v;
        c7385a.m31259c();
        try {
            this.f47971u = 0;
            this.f47969s = true;
            if (z) {
                m30813j(false);
                this.f47966p.set(true);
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
        C7385a c7385a = this.f47972v;
        c7385a.m31259c();
        try {
            if (this.f47968r) {
                this.f47970t = c7260o3.m31208b(AbstractC7399o.m31303a().m31300c());
                this.f47968r = false;
            }
            if (!this.f47970t) {
                this.f47951a.mo30505i(EnumC7361t2.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                c7385a.close();
                return;
            }
            int i = AbstractC6956h.f47942a[enumC7416w1.ordinal()];
            if (i == 1) {
                if (this.f47971u < 0) {
                    this.f47971u = 0;
                }
                this.f47971u++;
            } else if (i == 2 && this.f47959i) {
                this.f47951a.mo30505i(EnumC7361t2.DEBUG, "Profiler is already running.", new Object[0]);
                c7385a.close();
                return;
            }
            if (!this.f47959i) {
                this.f47951a.mo30505i(EnumC7361t2.DEBUG, "Started Profiler.", new Object[0]);
                m30811h();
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
        this.f47968r = true;
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: e */
    public final EnumC7270c mo30625e(C7307w c7307w, AbstractC7120b2 abstractC7120b2, AbstractC7120b2 abstractC7120b22) {
        return EnumC7270c.UNKNOWN;
    }

    @Override // io.sentry.InterfaceC6865V
    /* renamed from: f */
    public final void mo30626f(EnumC7416w1 enumC7416w1) {
        C7385a c7385a = this.f47972v;
        c7385a.m31259c();
        try {
            int i = AbstractC6956h.f47942a[enumC7416w1.ordinal()];
            if (i == 1) {
                int i2 = this.f47971u - 1;
                this.f47971u = i2;
                if (i2 > 0) {
                    c7385a.close();
                    return;
                } else {
                    if (i2 < 0) {
                        this.f47971u = 0;
                    }
                    this.f47969s = true;
                }
            } else if (i == 2) {
                this.f47969s = true;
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
        return this.f47964n;
    }

    /* renamed from: h */
    public final void m30811h() {
        m30810a();
        this.f47955e.getClass();
        boolean z = this.f47956f;
        ILogger iLogger = this.f47951a;
        if (!z) {
            this.f47956f = true;
            String str = this.f47952b;
            if (str == null) {
                iLogger.mo30505i(EnumC7361t2.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            } else {
                int i = this.f47953c;
                if (i <= 0) {
                    iLogger.mo30505i(EnumC7361t2.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i));
                } else {
                    this.f47958h = new C7028w(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / i, this.f47957g, null, this.f47951a);
                }
            }
        }
        if (this.f47958h == null) {
            return;
        }
        InterfaceC7182h0 interfaceC7182h0 = this.f47960j;
        if (interfaceC7182h0 != null) {
            C7377p mo30556f = interfaceC7182h0.mo30556f();
            if (mo30556f != null && (mo30556f.m31256e(EnumC7261p.All) || mo30556f.m31256e(EnumC7261p.ProfileChunkUi))) {
                iLogger.mo30505i(EnumC7361t2.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                m30813j(false);
                return;
            } else {
                if (this.f47960j.mo30560j().getConnectionStatusProvider().mo30618z() == EnumC6853S.DISCONNECTED) {
                    iLogger.mo30505i(EnumC7361t2.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
                    m30813j(false);
                    return;
                }
                this.f47967q = this.f47960j.mo30560j().getDateProvider().now();
            }
        } else {
            this.f47967q = new C6793C2();
        }
        if (this.f47958h.m30887c() == null) {
            return;
        }
        this.f47959i = true;
        C7307w c7307w = this.f47964n;
        C7307w c7307w2 = C7307w.f49159b;
        if (c7307w.equals(c7307w2)) {
            this.f47964n = new C7307w();
        }
        if (this.f47965o.equals(c7307w2)) {
            this.f47965o = new C7307w();
        }
        InterfaceC7256o interfaceC7256o = this.f47962l;
        if (interfaceC7256o != null) {
            interfaceC7256o.mo30615f(this.f47965o.m31222a());
        }
        try {
            this.f47961k = ((InterfaceC7233l0) this.f47954d.mo11152e()).mo31123a(60000L, new Zn2(this, 29));
        } catch (RejectedExecutionException e) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e);
            this.f47969s = true;
        }
    }

    @Override // io.sentry.transport.InterfaceC7376o
    /* renamed from: i */
    public final void mo30812i(C7377p c7377p) {
        if (c7377p.m31256e(EnumC7261p.All) || c7377p.m31256e(EnumC7261p.ProfileChunkUi)) {
            this.f47951a.mo30505i(EnumC7361t2.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            m30813j(false);
        }
    }

    /* renamed from: j */
    public final void m30813j(boolean z) {
        m30810a();
        C7385a c7385a = this.f47972v;
        c7385a.m31259c();
        try {
            Future future = this.f47961k;
            if (future != null) {
                future.cancel(true);
            }
            if (this.f47958h != null && this.f47959i) {
                this.f47955e.getClass();
                InterfaceC7256o interfaceC7256o = this.f47962l;
                C7026v m30885a = this.f47958h.m30885a(interfaceC7256o != null ? interfaceC7256o.mo30611b(this.f47965o.m31222a()) : null, false);
                ILogger iLogger = this.f47951a;
                if (m30885a == null) {
                    iLogger.mo30505i(EnumC7361t2.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                } else {
                    C7385a c7385a2 = this.f47973w;
                    c7385a2.m31259c();
                    try {
                        this.f47963m.add(new C7360t1(this.f47964n, this.f47965o, m30885a.f48244d, m30885a.f48243c, this.f47967q));
                        c7385a2.close();
                    } finally {
                    }
                }
                this.f47959i = false;
                this.f47965o = C7307w.f49159b;
                InterfaceC7182h0 interfaceC7182h0 = this.f47960j;
                if (interfaceC7182h0 != null) {
                    C6864U2 mo30560j = interfaceC7182h0.mo30560j();
                    try {
                        mo30560j.getExecutorService().submit(new RunnableC7029w0(this, mo30560j, interfaceC7182h0, 2));
                    } catch (Throwable th) {
                        mo30560j.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to send profile chunks.", th);
                    }
                }
                if (!z || this.f47969s) {
                    this.f47964n = C7307w.f49159b;
                    iLogger.mo30505i(EnumC7361t2.DEBUG, "Profile chunk finished.", new Object[0]);
                } else {
                    iLogger.mo30505i(EnumC7361t2.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                    m30811h();
                }
                c7385a.close();
                return;
            }
            C7307w c7307w = C7307w.f49159b;
            this.f47964n = c7307w;
            this.f47965o = c7307w;
            c7385a.close();
        } finally {
        }
    }
}
