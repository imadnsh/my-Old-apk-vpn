package io.sentry;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.clientreport.InterfaceC7151f;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.hints.C7195j;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7297p;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.AbstractC7400p;
import io.sentry.util.C7385a;
import io.sentry.util.C7392h;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import p000.C11753kQ1;
import p000.O02;
import p000.RunnableC11336hr2;

/* renamed from: io.sentry.L1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6828L1 implements InterfaceC7182h0 {

    /* renamed from: a */
    public final InterfaceC7168f0 f47474a;

    /* renamed from: b */
    public final InterfaceC7168f0 f47475b;

    /* renamed from: c */
    public final InterfaceC7168f0 f47476c;

    /* renamed from: d */
    public final C6828L1 f47477d;

    /* renamed from: e */
    public final InterfaceC7256o f47478e;

    /* renamed from: f */
    public final C7250n f47479f;

    /* renamed from: g */
    public final C6814I f47480g;

    /* renamed from: h */
    public final C6814I f47481h;

    public C6828L1(InterfaceC7168f0 interfaceC7168f0, InterfaceC7168f0 interfaceC7168f02, InterfaceC7168f0 interfaceC7168f03, C6828L1 c6828l1) {
        this.f47479f = new C7250n(interfaceC7168f03, interfaceC7168f02, interfaceC7168f0);
        this.f47474a = interfaceC7168f0;
        this.f47475b = interfaceC7168f02;
        this.f47476c = interfaceC7168f03;
        this.f47477d = c6828l1;
        C6864U2 mo30560j = mo30560j();
        AbstractC7386b.m31279t(mo30560j, "SentryOptions is required.");
        if (mo30560j.getDsn() == null || mo30560j.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
        }
        this.f47478e = mo30560j.getCompositePerformanceCollector();
        this.f47480g = new C6814I(this);
        this.f47481h = new C6814I(this);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: A */
    public final InterfaceC6877Y mo30545A() {
        return this.f47481h;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: B */
    public final C7307w mo30546B(ExceptionMechanismException exceptionMechanismException, C6826L c6826l) {
        return m30550F(exceptionMechanismException, c6826l, null);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: C */
    public final C7307w mo30547C(C7276F c7276f, C7254n3 c7254n3, C6826L c6826l, C7420x1 c7420x1) {
        C7276F c7276f2;
        InterfaceC7168f0 interfaceC7168f0 = this.f47479f;
        ArrayList arrayList = c7276f.f48962s;
        C7307w c7307w = C7307w.f49159b;
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return c7307w;
        }
        if (c7276f.f48961r == null) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", c7276f.f47583a);
            return c7307w;
        }
        Boolean bool = Boolean.TRUE;
        C7185h3 mo31165j = c7276f.f47584b.mo31165j();
        O02 o02 = mo31165j == null ? null : mo31165j.f48762d;
        if (bool.equals(Boolean.valueOf(o02 != null ? ((Boolean) o02.f10593a).booleanValue() : false))) {
            try {
                c7276f2 = c7276f;
            } catch (Throwable th) {
                th = th;
                c7276f2 = c7276f;
            }
            try {
                return interfaceC7168f0.mo30467N().mo31109g(c7276f2, c7254n3, interfaceC7168f0, c6826l, c7420x1);
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing transaction with id: " + c7276f2.f47583a, th3);
                return c7307w;
            }
        }
        mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "Transaction %s was dropped due to sampling decision.", c7276f.f47583a);
        if (mo30560j().getBackpressureMonitor().mo30956a() > 0) {
            InterfaceC7151f clientReportRecorder = mo30560j().getClientReportRecorder();
            EnumC7149d enumC7149d = EnumC7149d.BACKPRESSURE;
            clientReportRecorder.mo31010a(enumC7149d, EnumC7261p.Transaction);
            mo30560j().getClientReportRecorder().mo31011g(enumC7149d, EnumC7261p.Span, arrayList.size() + 1);
            return c7307w;
        }
        InterfaceC7151f clientReportRecorder2 = mo30560j().getClientReportRecorder();
        EnumC7149d enumC7149d2 = EnumC7149d.SAMPLE_RATE;
        clientReportRecorder2.mo31010a(enumC7149d2, EnumC7261p.Transaction);
        mo30560j().getClientReportRecorder().mo31011g(enumC7149d2, EnumC7261p.Span, arrayList.size() + 1);
        return c7307w;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: D */
    public final InterfaceC7182h0 mo30548D(String str) {
        return new C6828L1(this.f47474a.m36878clone(), this.f47475b.m36878clone(), this.f47476c, this);
    }

    /* renamed from: E */
    public final InterfaceC7168f0 m30549E(InterfaceC7168f0 interfaceC7168f0, InterfaceC6816I1 interfaceC6816I1) {
        if (interfaceC6816I1 != null) {
            try {
                InterfaceC7168f0 m36878clone = interfaceC7168f0.m36878clone();
                interfaceC6816I1.mo10650h(m36878clone);
                return m36878clone;
            } catch (Throwable th) {
                mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'ScopeCallback' callback.", th);
            }
        }
        return interfaceC7168f0;
    }

    /* renamed from: F */
    public final C7307w m30550F(Throwable th, C6826L c6826l, InterfaceC6816I1 interfaceC6816I1) {
        C7307w c7307w = C7307w.f49159b;
        boolean isEnabled = isEnabled();
        C7250n c7250n = this.f47479f;
        if (!isEnabled) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", new Object[0]);
        } else if (th == null) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "captureException called with null parameter.", new Object[0]);
        } else {
            try {
                C7230k2 c7230k2 = new C7230k2(th);
                c7250n.mo30471R(c7230k2);
                c7307w = c7250n.mo30467N().mo31114l(c7230k2, m30549E(c7250n, interfaceC6816I1), c6826l);
            } catch (Throwable th2) {
                mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing exception: " + th.getMessage(), th2);
            }
        }
        c7250n.mo30475V(c7307w);
        return c7307w;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: a */
    public final void mo30551a(long j) {
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f47479f.mo30467N().mo31104a(j);
        } catch (Throwable th) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: b */
    public final void mo30552b(boolean z) {
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (InterfaceC7419x0 interfaceC7419x0 : mo30560j().getIntegrations()) {
                if (interfaceC7419x0 instanceof Closeable) {
                    try {
                        ((Closeable) interfaceC7419x0).close();
                    } catch (Throwable th) {
                        mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to close the integration {}.", interfaceC7419x0, th);
                    }
                }
            }
            for (InterfaceC6802F interfaceC6802F : mo30560j().getEventProcessors()) {
                if (interfaceC6802F instanceof Closeable) {
                    try {
                        ((Closeable) interfaceC6802F).close();
                    } catch (Throwable th2) {
                        mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to close the event processor {}.", interfaceC6802F, th2);
                    }
                }
            }
            boolean isEnabled = isEnabled();
            C7250n c7250n = this.f47479f;
            if (isEnabled) {
                try {
                    c7250n.m31189d(null).clear();
                } catch (Throwable th3) {
                    mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th3);
                }
            } else {
                mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            EnumC6824K1 enumC6824K1 = EnumC6824K1.ISOLATION;
            if (isEnabled()) {
                try {
                    c7250n.m31189d(enumC6824K1).clear();
                } catch (Throwable th4) {
                    mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th4);
                }
            } else {
                mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            mo30560j().getBackpressureMonitor().close();
            mo30560j().getTransactionProfiler().close();
            mo30560j().getContinuousProfiler().mo30622b(true);
            mo30560j().getCompositePerformanceCollector().close();
            mo30560j().getConnectionStatusProvider().close();
            if (!z) {
                mo30560j().getTimerExecutorService().mo31124b(mo30560j().getShutdownTimeoutMillis());
            }
            InterfaceC7233l0 executorService = mo30560j().getExecutorService();
            if (z) {
                try {
                    executorService.submit(new RunnableC11336hr2(23, this, executorService));
                } catch (RejectedExecutionException e) {
                    mo30560j().getLogger().mo30504f(EnumC7361t2.WARNING, "Failed to submit executor service shutdown task during restart. Shutting down synchronously.", e);
                    executorService.mo31124b(mo30560j().getShutdownTimeoutMillis());
                }
            } else {
                executorService.mo31124b(mo30560j().getShutdownTimeoutMillis());
            }
            EnumC6824K1 enumC6824K12 = EnumC6824K1.CURRENT;
            if (isEnabled()) {
                try {
                    c7250n.m31189d(enumC6824K12).mo30467N().mo31105b(z);
                } catch (Throwable th5) {
                    mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th5);
                }
            } else {
                mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            EnumC6824K1 enumC6824K13 = EnumC6824K1.ISOLATION;
            if (isEnabled()) {
                try {
                    c7250n.m31189d(enumC6824K13).mo30467N().mo31105b(z);
                } catch (Throwable th6) {
                    mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th6);
                }
            } else {
                mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            }
            EnumC6824K1 enumC6824K14 = EnumC6824K1.GLOBAL;
            if (!isEnabled()) {
                mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                return;
            }
            try {
                c7250n.m31189d(enumC6824K14).mo30467N().mo31105b(z);
            } catch (Throwable th7) {
                mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th7);
            }
        } catch (Throwable th8) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while closing the Scopes.", th8);
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30553c() {
        if (isEnabled()) {
            return this.f47479f.mo30478c();
        }
        mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: d */
    public final boolean mo30554d() {
        return this.f47479f.mo30467N().mo31149d();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: e */
    public final void mo30555e(C7176g c7176g) {
        mo30558h(c7176g, new C6826L());
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: f */
    public final C7377p mo30556f() {
        return this.f47479f.mo30467N().mo31108f();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: g */
    public final void mo30557g(String str, Boolean bool) {
        this.f47479f.mo30480g(str, bool);
    }

    @Override // io.sentry.InterfaceC7182h0
    public final InterfaceC7168f0 getScope() {
        return this.f47474a;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: h */
    public final void mo30558h(C7176g c7176g, C6826L c6826l) {
        if (isEnabled()) {
            this.f47479f.mo30481h(c7176g, c6826l);
        } else {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: i */
    public final C7307w mo30559i(C7213c c7213c, C6826L c6826l) {
        C7307w c7307w = C7307w.f49159b;
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return c7307w;
        }
        try {
            C7307w mo31111i = this.f47479f.mo30467N().mo31111i(c7213c, c6826l);
            return mo31111i != null ? mo31111i : c7307w;
        } catch (Throwable th) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing envelope.", th);
            return c7307w;
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    public final boolean isEnabled() {
        return this.f47479f.mo30467N().isEnabled();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: j */
    public final C6864U2 mo30560j() {
        return this.f47479f.f48882a.mo30483j();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: k */
    public final C7307w mo30561k(C7383u1 c7383u1) {
        AbstractC7386b.m31279t(c7383u1, "profilingContinuousData is required");
        C7307w c7307w = C7307w.f49159b;
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return c7307w;
        }
        try {
            return this.f47479f.mo30467N().mo31113k(c7383u1);
        } catch (Throwable th) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing profile chunk with id: " + c7383u1.f49393c, th);
            return c7307w;
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30562l() {
        if (isEnabled()) {
            return this.f47479f.mo30485l();
        }
        mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: m */
    public final C7307w mo30563m(Throwable th, C6826L c6826l, InterfaceC6816I1 interfaceC6816I1) {
        return m30550F(th, c6826l, interfaceC6816I1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: n */
    public final void mo30564n() {
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        C7250n c7250n = this.f47479f;
        C7171f3 mo30487n = c7250n.mo30487n();
        if (mo30487n != null) {
            c7250n.mo30467N().mo31110h(mo30487n, AbstractC7386b.m31265f(new C7392h()));
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: o */
    public final void mo30565o(Throwable th, C7180g3 c7180g3, String str) {
        this.f47479f.mo30488o(th, c7180g3, str);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: q */
    public final void mo30566q(EnumC6824K1 enumC6824K1, InterfaceC6816I1 interfaceC6816I1) {
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            interfaceC6816I1.mo10650h(this.f47479f.m31189d(enumC6824K1));
        } catch (Throwable th) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: r */
    public final InterfaceC7237a mo30567r() {
        return this.f47480g;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: s */
    public final void mo30568s() {
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        C7250n c7250n = this.f47479f;
        C7213c mo30492s = c7250n.mo30492s();
        if (mo30492s == null) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        C7171f3 c7171f3 = (C7171f3) mo30492s.f48805b;
        if (c7171f3 != null) {
            c7250n.mo30467N().mo31110h(c7171f3, AbstractC7386b.m31265f(new C7392h()));
        }
        c7250n.mo30467N().mo31110h((C7171f3) mo30492s.f48806c, AbstractC7386b.m31265f(new C7195j()));
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: t */
    public final C7307w mo30569t(C6872W2 c6872w2, C6826L c6826l) {
        InterfaceC7168f0 interfaceC7168f0 = this.f47479f;
        C7307w c7307w = C7307w.f49159b;
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return c7307w;
        }
        try {
            return interfaceC7168f0.mo30467N().mo31106c(c6872w2, interfaceC7168f0, c6826l);
        } catch (Throwable th) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing replay", th);
            return c7307w;
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: u */
    public final C7307w mo30570u(EnumC7361t2 enumC7361t2, C11753kQ1 c11753kQ1) {
        C7307w c7307w = C7307w.f49159b;
        boolean isEnabled = isEnabled();
        C7250n c7250n = this.f47479f;
        if (isEnabled) {
            try {
                InterfaceC7168f0 m30549E = m30549E(c7250n, c11753kQ1);
                InterfaceC7228k0 mo30467N = c7250n.mo30467N();
                mo30467N.getClass();
                C7230k2 c7230k2 = new C7230k2();
                C7297p c7297p = new C7297p();
                c7297p.f49101a = "Native init gate timed out";
                c7230k2.f48845q = c7297p;
                c7230k2.f48849u = enumC7361t2;
                c7307w = mo30467N.mo31114l(c7230k2, m30549E, null);
            } catch (Throwable th) {
                mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing message: ".concat("Native init gate timed out"), th);
            }
        } else {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureMessage' call is a no-op.", new Object[0]);
        }
        c7250n.mo30475V(c7307w);
        return c7307w;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: v */
    public final boolean mo30571v(InterfaceC7182h0 interfaceC7182h0) {
        if (interfaceC7182h0 == null) {
            return false;
        }
        if (this == interfaceC7182h0) {
            return true;
        }
        if (interfaceC7182h0.mo30574y() != null) {
            return mo30571v(interfaceC7182h0.mo30574y());
        }
        return false;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: w */
    public final C7307w mo30572w(C7230k2 c7230k2, C6826L c6826l) {
        InterfaceC7168f0 interfaceC7168f0 = this.f47479f;
        C7307w c7307w = C7307w.f49159b;
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            c6826l.m30526d(Boolean.TRUE, "sentry:captureFailed");
            return c7307w;
        }
        try {
            interfaceC7168f0.mo30471R(c7230k2);
            c7307w = interfaceC7168f0.mo30467N().mo31114l(c7230k2, interfaceC7168f0, c6826l);
            interfaceC7168f0.mo30475V(c7307w);
            return c7307w;
        } catch (Throwable th) {
            mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing event with id: " + c7230k2.f47583a, th);
            c6826l.m30526d(Boolean.TRUE, "sentry:captureFailed");
            return c7307w;
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: x */
    public final InterfaceC7317r0 mo30573x(C7265p3 c7265p3, C7315q3 c7315q3) {
        Double valueOf;
        c7265p3.f48767i = c7315q3.f48857d;
        boolean isEnabled = isEnabled();
        InterfaceC7317r0 interfaceC7317r0 = C7234l1.f48862a;
        if (!isEnabled) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        } else if (AbstractC7400p.m31304a(c7265p3.f48767i, mo30560j().getIgnoredSpanOrigins())) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", c7265p3.f48767i);
        } else if (!mo30560j().getInstrumenter().equals(c7265p3.f48770l)) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", c7265p3.f48770l, mo30560j().getInstrumenter());
        } else if (mo30560j().isTracingEnabled()) {
            C7125c c7125c = c7265p3.f48771m;
            if (c7125c == null || (valueOf = c7125c.f48589d) == null) {
                Double d = ((C7125c) this.f47479f.mo30465L().f61107f).f48589d;
                valueOf = Double.valueOf(d == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d.doubleValue());
            }
            O02 m31207a = mo30560j().getInternalTracesSampler().m31207a(new C7213c(c7265p3, valueOf));
            Boolean bool = (Boolean) m31207a.f10593a;
            c7265p3.m31125a(m31207a);
            InterfaceC7312q0 spanFactory = mo30560j().getSpanFactory();
            if (bool.booleanValue() && mo30560j().isContinuousProfilingEnabled()) {
                EnumC7416w1 profileLifecycle = mo30560j().getProfileLifecycle();
                EnumC7416w1 enumC7416w1 = EnumC7416w1.TRACE;
                if (profileLifecycle == enumC7416w1 && c7265p3.f48773o.equals(C7307w.f49159b)) {
                    mo30560j().getContinuousProfiler().mo30623c(enumC7416w1, mo30560j().getInternalTracesSampler());
                }
            }
            interfaceC7317r0 = spanFactory.mo31150a(c7265p3, this, c7315q3, this.f47478e);
            if (bool.booleanValue() && ((Boolean) m31207a.f10596d).booleanValue()) {
                InterfaceC7354s0 transactionProfiler = mo30560j().getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.mo30594a(interfaceC7317r0);
                } else if (c7315q3.f49190e) {
                    transactionProfiler.mo30594a(interfaceC7317r0);
                }
            }
        } else {
            mo30560j().getLogger().mo30505i(EnumC7361t2.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        }
        if (EnumC6812H1.ON == c7315q3.f48855b) {
            interfaceC7317r0.mo31085o();
        }
        return interfaceC7317r0;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: y */
    public final InterfaceC7182h0 mo30574y() {
        return this.f47477d;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: z */
    public final Boolean mo30575z() {
        C6888a2 c6888a2 = C6888a2.f47627d;
        String cacheDirPath = mo30560j().getCacheDirPath();
        boolean isEnableAutoSessionTracking = mo30560j().isEnableAutoSessionTracking();
        C7385a c7385a = c6888a2.f47630c;
        c7385a.m31259c();
        try {
            if (c6888a2.f47628a) {
                Boolean bool = c6888a2.f47629b;
                c7385a.close();
                return bool;
            }
            if (cacheDirPath == null) {
                c7385a.close();
                return null;
            }
            boolean z = true;
            c6888a2.f47628a = true;
            File file = new File(cacheDirPath, "last_crash");
            File file2 = new File(cacheDirPath, ".sentry-native/last_crash");
            if (!file.exists()) {
                if (file2.exists()) {
                    if (!isEnableAutoSessionTracking) {
                        file2.delete();
                    }
                    c6888a2.f47629b = Boolean.valueOf(z);
                    c7385a.close();
                    return c6888a2.f47629b;
                }
                z = false;
                c6888a2.f47629b = Boolean.valueOf(z);
                c7385a.close();
                return c6888a2.f47629b;
            }
            file.delete();
            c6888a2.f47629b = Boolean.valueOf(z);
            c7385a.close();
            return c6888a2.f47629b;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final InterfaceC6881Z m36869clone() {
        if (!isEnabled()) {
            mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Disabled Scopes cloned.", new Object[0]);
        }
        return new C6842P((C6828L1) mo30548D("scopes clone"));
    }
}
