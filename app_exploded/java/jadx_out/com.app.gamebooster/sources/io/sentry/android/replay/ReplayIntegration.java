package io.sentry.android.replay;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import com.ironsource.C5216o9;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.AbstractC6855S1;
import io.sentry.C6832M1;
import io.sentry.C6871W1;
import io.sentry.C6880Y2;
import io.sentry.C6887a1;
import io.sentry.C7319r2;
import io.sentry.EnumC6853S;
import io.sentry.EnumC6876X2;
import io.sentry.EnumC7261p;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6784A1;
import io.sentry.InterfaceC6857T;
import io.sentry.InterfaceC7233l0;
import io.sentry.InterfaceC7419x0;
import io.sentry.InterfaceC7428z1;
import io.sentry.android.core.C6902G;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7054e;
import io.sentry.android.replay.capture.InterfaceC7060k;
import io.sentry.android.replay.gestures.C7068b;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.android.replay.util.ScheduledExecutorServiceC7097e;
import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7365d;
import io.sentry.transport.C7377p;
import io.sentry.transport.InterfaceC7376o;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.C7396l;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.C10502cl2;
import p000.C10987fk0;
import p000.C13497v42;
import p000.C6406d3;
import p000.E12;
import p000.IK1;
import p000.Ru2;
import p000.RunnableC8414x4;
import p000.YE1;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0003:\u0004\u0007\b\b\t¨\u0006\n"}, m32050d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/x0;", "Ljava/io/Closeable;", "", "Lio/sentry/A1;", "Lio/sentry/T;", "Lio/sentry/transport/o;", "io/sentry/android/replay/l", "io/sentry/N", "io/sentry/android/replay/m", "sentry-android-replay_release"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ReplayIntegration implements InterfaceC7419x0, Closeable, InterfaceC6784A1, InterfaceC6857T, InterfaceC7376o {

    /* renamed from: p */
    public static final /* synthetic */ int f48327p = 0;

    /* renamed from: a */
    public final Context f48328a;

    /* renamed from: b */
    public final C7365d f48329b;

    /* renamed from: c */
    public EnumC6853S f48330c;

    /* renamed from: d */
    public SentryAndroidOptions f48331d;

    /* renamed from: e */
    public C6832M1 f48332e;

    /* renamed from: f */
    public C7045E f48333f;

    /* renamed from: g */
    public C7068b f48334g;

    /* renamed from: h */
    public final ThreadLocal f48335h;

    /* renamed from: i */
    public final C13497v42 f48336i;

    /* renamed from: j */
    public final C13497v42 f48337j;

    /* renamed from: k */
    public final C13497v42 f48338k;

    /* renamed from: l */
    public final AtomicBoolean f48339l;

    /* renamed from: m */
    public InterfaceC7428z1 f48340m;

    /* renamed from: n */
    public final C6871W1 f48341n;

    /* renamed from: o */
    public final AtomicReference f48342o;

    static {
        C7319r2.m31227d().m31229b("maven:io.sentry:sentry-android-replay", "8.55.0");
    }

    public ReplayIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f48328a = applicationContext != null ? applicationContext : context;
        this.f48329b = C7365d.f49364a;
        this.f48330c = EnumC6853S.UNKNOWN;
        this.f48335h = new ThreadLocal();
        this.f48336i = AbstractC13019s81.m34078U(C7047a.f48344k);
        this.f48337j = AbstractC13019s81.m34078U(new C7078q(this, 1));
        this.f48338k = AbstractC13019s81.m34078U(new C7078q(this, 0));
        this.f48339l = new AtomicBoolean(false);
        this.f48340m = C6887a1.f47626a;
        this.f48341n = new C6871W1(7);
        EnumC7091t enumC7091t = EnumC7091t.INITIAL;
        C7307w c7307w = C7307w.f49159b;
        AbstractC10379bz0.m10864p(c7307w, "EMPTY_ID");
        this.f48342o = new AtomicReference(new C7074m(0L, enumC7091t, c7307w, null));
    }

    /* renamed from: M */
    public static final void m30905M(ReplayIntegration replayIntegration) {
        Ru2 ru2;
        View view;
        C7377p mo30556f;
        C7377p mo30556f2;
        C7074m c7074m = (C7074m) replayIntegration.f48342o.get();
        if (replayIntegration.f48339l.get()) {
            EnumC7091t enumC7091t = c7074m.f48441b;
            EnumC7091t enumC7091t2 = EnumC7091t.RESUMED;
            if (AbstractC7152a.m31020G(enumC7091t, enumC7091t2) && replayIntegration.f48330c != EnumC6853S.DISCONNECTED) {
                C6832M1 c6832m1 = replayIntegration.f48332e;
                if (c6832m1 == null || (mo30556f2 = c6832m1.mo30556f()) == null || !mo30556f2.m31256e(EnumC7261p.All)) {
                    C6832M1 c6832m12 = replayIntegration.f48332e;
                    if (c6832m12 == null || (mo30556f = c6832m12.mo30556f()) == null || !mo30556f.m31256e(EnumC7261p.Replay)) {
                        InterfaceC7060k interfaceC7060k = c7074m.f48443d;
                        if (interfaceC7060k != null) {
                            AbstractC7052c abstractC7052c = (AbstractC7052c) interfaceC7060k;
                            abstractC7052c.f48371d.submit(new RunnableC7098f(new RunnableC6909J0(7, abstractC7052c, new Date()), "CaptureStrategy.resume"));
                        }
                        C7045E c7045e = replayIntegration.f48333f;
                        if (c7045e != null && (ru2 = c7045e.f48322m) != null) {
                            C6871W1 c6871w1 = (C6871W1) ru2.f13458c;
                            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) ru2.f13457b;
                            if (sentryAndroidOptions.getSessionReplay().f47609o) {
                                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Resuming the capture runnable.", new Object[0]);
                            }
                            ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) ru2.f13459d;
                            if (viewTreeObserverOnDrawListenerC7114x != null) {
                                WeakReference weakReference = viewTreeObserverOnDrawListenerC7114x.f48563b;
                                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                    AbstractC7152a.m31031a(view, viewTreeObserverOnDrawListenerC7114x);
                                }
                                viewTreeObserverOnDrawListenerC7114x.f48564c.set(true);
                            }
                            ((AtomicBoolean) ru2.f13461f).getAndSet(true);
                            ((Handler) c6871w1.f47566b).removeCallbacks(ru2);
                            if (!c6871w1.m30642p(ru2)) {
                                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to post the capture runnable, main looper is not ready.", new Object[0]);
                            }
                        }
                        replayIntegration.f48342o.set(C7074m.m30939a(c7074m, enumC7091t2, null, null, 13));
                    }
                }
            }
        }
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: A */
    public final void mo30428A() {
        this.f48341n.m30642p(new RunnableC7079r(this, 1));
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: C */
    public final C7307w mo30429C(Boolean bool) {
        C7074m c7074m = (C7074m) this.f48342o.get();
        if (this.f48339l.get()) {
            boolean m30940b = c7074m.m30940b();
            InterfaceC7060k interfaceC7060k = c7074m.f48443d;
            C7307w c7307w = c7074m.f48442c;
            if (m30940b) {
                C7307w c7307w2 = C7307w.f49159b;
                if (AbstractC10379bz0.m10859k(c7307w, c7307w2)) {
                    SentryAndroidOptions sentryAndroidOptions = this.f48331d;
                    if (sentryAndroidOptions == null) {
                        AbstractC10379bz0.m10851d0("options");
                        throw null;
                    }
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                    AbstractC10379bz0.m10864p(c7307w2, "EMPTY_ID");
                    return c7307w2;
                }
                if (interfaceC7060k instanceof C7054e) {
                    SentryAndroidOptions sentryAndroidOptions2 = this.f48331d;
                    if (sentryAndroidOptions2 == null) {
                        AbstractC10379bz0.m10851d0("options");
                        throw null;
                    }
                    if (!m30911k0(sentryAndroidOptions2.getSessionReplay().f47601g)) {
                        SentryAndroidOptions sentryAndroidOptions3 = this.f48331d;
                        if (sentryAndroidOptions3 == null) {
                            AbstractC10379bz0.m10851d0("options");
                            throw null;
                        }
                        sentryAndroidOptions3.getLogger().mo30505i(EnumC7361t2.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
                        AbstractC10379bz0.m10864p(c7307w2, "EMPTY_ID");
                        return c7307w2;
                    }
                }
                if (this.f48332e != null) {
                    AbstractC6855S1.m30600c(null, new C10502cl2(c7074m, 24));
                }
                if (bool.equals(Boolean.TRUE)) {
                    if (interfaceC7060k != null) {
                        interfaceC7060k.mo30925c(C7048b.f48353l, true);
                    }
                    return c7307w;
                }
                this.f48341n.m30642p(new RunnableC7077p(this, c7074m, 0));
                return c7307w;
            }
        }
        C7307w c7307w3 = C7307w.f49159b;
        AbstractC10379bz0.m10864p(c7307w3, "EMPTY_ID");
        return c7307w3;
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: D */
    public final void mo30430D(C7307w c7307w) {
        InterfaceC7060k interfaceC7060k;
        AbstractC10379bz0.m10865q(c7307w, "traceId");
        C7074m c7074m = (C7074m) this.f48342o.get();
        if (this.f48339l.get() && c7074m.m30940b() && (interfaceC7060k = c7074m.f48443d) != null) {
            AbstractC7052c abstractC7052c = (AbstractC7052c) interfaceC7060k;
            if (c7307w.equals(C7307w.f49159b)) {
                return;
            }
            synchronized (abstractC7052c.f48385r) {
                if (abstractC7052c.f48386s.size() < 100) {
                    abstractC7052c.f48386s.add(c7307w.m31222a());
                }
            }
        }
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f48331d = sentryAndroidOptions;
        C6832M1 c6832m1 = C6832M1.f47488a;
        this.f48332e = c6832m1;
        this.f48333f = new C7045E(sentryAndroidOptions, this, this, this.f48341n, (ScheduledExecutorServiceC7097e) this.f48337j.getValue());
        this.f48334g = new C7068b(sentryAndroidOptions, this);
        this.f48339l.set(true);
        sentryAndroidOptions.getConnectionStatusProvider().mo30616X(this);
        C7377p mo30556f = c6832m1.mo30556f();
        if (mo30556f != null) {
            mo30556f.f49384d.add(this);
        }
        AbstractC7386b.m31260a("Replay");
        SentryAndroidOptions sentryAndroidOptions2 = this.f48331d;
        if (sentryAndroidOptions2 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        InterfaceC7233l0 executorService = sentryAndroidOptions2.getExecutorService();
        AbstractC10379bz0.m10864p(executorService, "getExecutorService(...)");
        SentryAndroidOptions sentryAndroidOptions3 = this.f48331d;
        if (sentryAndroidOptions3 == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        try {
            executorService.submit(new RunnableC6909J0(9, new RunnableC7022t(this, 11), sentryAndroidOptions3));
        } catch (Throwable th) {
            sentryAndroidOptions3.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor", th);
        }
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: H */
    public final void mo30431H(String str) {
        InterfaceC7060k interfaceC7060k;
        AbstractC10379bz0.m10865q(str, C5216o9.f36912k);
        C7074m c7074m = (C7074m) this.f48342o.get();
        if (this.f48339l.get() && c7074m.m30940b() && (interfaceC7060k = c7074m.f48443d) != null) {
            AbstractC7052c abstractC7052c = (AbstractC7052c) interfaceC7060k;
            if (str.length() > 0) {
                synchronized (abstractC7052c.f48385r) {
                    if (abstractC7052c.f48387t.size() < 100) {
                        abstractC7052c.f48387t.add(str);
                    }
                }
            }
        }
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: I, reason: from getter */
    public final InterfaceC7428z1 getF48340m() {
        return this.f48340m;
    }

    /* renamed from: Q */
    public final void m30906Q(String str) {
        File[] listFiles;
        SentryAndroidOptions sentryAndroidOptions = this.f48331d;
        if (sentryAndroidOptions == null) {
            AbstractC10379bz0.m10851d0("options");
            throw null;
        }
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        if (cacheDirPath == null || (listFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            String name = file.getName();
            AbstractC10379bz0.m10862n(name);
            if (E12.m1735v0(name, "replay_", false) && !AbstractC13814x12.m35631y0(name, mo30436p().m31222a(), false) && (AbstractC13814x12.m35599K0(str) || !AbstractC13814x12.m35631y0(name, str, false))) {
                AbstractC7386b.m31266g(file);
            }
        }
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: c */
    public final void mo30433c(boolean z) {
        this.f48341n.m30642p(new RunnableC8414x4(this, z, 4));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f48339l.get()) {
            SentryAndroidOptions sentryAndroidOptions = this.f48331d;
            if (sentryAndroidOptions == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (sentryAndroidOptions.getThreadChecker().mo30837a()) {
                m30907g0();
                m30912l0(false);
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            if (this.f48341n.m30642p(new RunnableC6909J0(6, this, countDownLatch))) {
                try {
                    SentryAndroidOptions sentryAndroidOptions2 = this.f48331d;
                    if (sentryAndroidOptions2 == null) {
                        AbstractC10379bz0.m10851d0("options");
                        throw null;
                    }
                    if (countDownLatch.await(sentryAndroidOptions2.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                        m30912l0(true);
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // io.sentry.InterfaceC6857T
    /* renamed from: e */
    public final void mo30609e(EnumC6853S enumC6853S) {
        AbstractC10379bz0.m10865q(enumC6853S, "status");
        this.f48341n.m30642p(new RunnableC7077p(this, enumC6853S, 1));
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: g */
    public final void mo30434g() {
        this.f48341n.m30642p(new RunnableC7079r(this, 0));
    }

    /* renamed from: g0 */
    public final void m30907g0() {
        C7377p mo30556f;
        AtomicReference atomicReference = this.f48342o;
        EnumC7091t enumC7091t = ((C7074m) atomicReference.get()).f48441b;
        EnumC7091t enumC7091t2 = EnumC7091t.CLOSED;
        if (AbstractC7152a.m31020G(enumC7091t, enumC7091t2)) {
            SentryAndroidOptions sentryAndroidOptions = this.f48331d;
            if (sentryAndroidOptions == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            sentryAndroidOptions.getConnectionStatusProvider().mo30617d0(this);
            C6832M1 c6832m1 = this.f48332e;
            if (c6832m1 != null && (mo30556f = c6832m1.mo30556f()) != null) {
                mo30556f.f49384d.remove(this);
            }
            m30913m0(true);
            C7045E c7045e = this.f48333f;
            if (c7045e != null) {
                c7045e.close();
            }
            this.f48333f = null;
            ((C7102v) this.f48336i.getValue()).close();
            Object obj = atomicReference.get();
            AbstractC10379bz0.m10864p(obj, "get(...)");
            atomicReference.set(C7074m.m30939a((C7074m) obj, enumC7091t2, null, null, 13));
        }
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: h */
    public final void mo30435h(C7049c c7049c) {
        this.f48340m = c7049c;
    }

    /* renamed from: h0 */
    public final void m30908h0(Bitmap bitmap) {
        AbstractC10379bz0.m10865q(bitmap, "bitmap");
        YE1 ye1 = new YE1();
        if (this.f48332e != null) {
            AbstractC6855S1.m30600c(null, new C7072k(ye1, 0));
        }
        InterfaceC7060k interfaceC7060k = ((C7074m) this.f48342o.get()).f48443d;
        if (interfaceC7060k != null) {
            interfaceC7060k.mo30924b(new C6406d3(this, bitmap, ye1, 5));
        }
        this.f48341n.m30642p(new RunnableC7079r(this, 2));
    }

    @Override // io.sentry.transport.InterfaceC7376o
    /* renamed from: i */
    public final void mo30812i(C7377p c7377p) {
        this.f48341n.m30642p(new RunnableC7077p(this, c7377p, 2));
    }

    /* renamed from: i0 */
    public final void m30909i0(int i, int i2) {
        C7045E c7045e;
        Ru2 ru2;
        ViewTreeObserverOnDrawListenerC7114x viewTreeObserverOnDrawListenerC7114x;
        if (this.f48339l.get() && ((C7074m) this.f48342o.get()).m30940b()) {
            SentryAndroidOptions sentryAndroidOptions = this.f48331d;
            if (sentryAndroidOptions == null) {
                AbstractC10379bz0.m10851d0("options");
                throw null;
            }
            if (sentryAndroidOptions.getSessionReplay().f47607m) {
                Context context = this.f48328a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f48331d;
                if (sentryAndroidOptions2 == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                C6880Y2 sessionReplay = sentryAndroidOptions2.getSessionReplay();
                AbstractC10379bz0.m10864p(sessionReplay, "getSessionReplay(...)");
                AbstractC10379bz0.m10865q(context, "context");
                float f = i2;
                float f2 = f / context.getResources().getDisplayMetrics().density;
                EnumC6876X2 enumC6876X2 = sessionReplay.f47602h;
                int m29576l0 = C10987fk0.m29576l0(f2 * enumC6876X2.sizeScale);
                int i3 = m29576l0 % 16;
                int max = i3 <= 8 ? Math.max(16, m29576l0 - i3) : m29576l0 + (16 - i3);
                float f3 = i;
                int m29576l02 = C10987fk0.m29576l0((f3 / context.getResources().getDisplayMetrics().density) * enumC6876X2.sizeScale);
                int i4 = m29576l02 % 16;
                int max2 = i4 <= 8 ? Math.max(16, m29576l02 - i4) : m29576l02 + (16 - i4);
                C7115y c7115y = new C7115y(max2, max, max2 / f3, max / f, sessionReplay.f47603i, enumC6876X2.bitRate);
                C7074m c7074m = (C7074m) this.f48342o.get();
                if (this.f48339l.get() && c7074m.m30940b()) {
                    InterfaceC7060k interfaceC7060k = c7074m.f48443d;
                    if (interfaceC7060k != null) {
                        interfaceC7060k.mo30923a(c7115y);
                    }
                    C7045E c7045e2 = this.f48333f;
                    if (c7045e2 != null && c7045e2.f48315f.get()) {
                        if (c7045e2.f48322m == null) {
                            C7385a c7385a = c7045e2.f48320k;
                            c7385a.m31259c();
                            try {
                                if (c7045e2.f48322m == null) {
                                    c7045e2.f48322m = new Ru2(c7045e2.f48310a, c7045e2.f48313d);
                                }
                                IK1.m3472U(c7385a, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    IK1.m3472U(c7385a, th);
                                    throw th2;
                                }
                            }
                        }
                        Ru2 ru22 = c7045e2.f48322m;
                        if (ru22 != null) {
                            ru22.f13460e = c7115y;
                        }
                        Ru2 ru23 = c7045e2.f48322m;
                        if (ru23 != null) {
                            ru23.f13459d = new ViewTreeObserverOnDrawListenerC7114x(c7045e2.f48310a, c7045e2.f48311b, c7115y, c7045e2);
                        }
                        WeakReference weakReference = (WeakReference) AbstractC8207tz.m34806b1(c7045e2.f48316g);
                        View view = weakReference != null ? (View) weakReference.get() : null;
                        if (view != null && (ru2 = c7045e2.f48322m) != null && (viewTreeObserverOnDrawListenerC7114x = (ViewTreeObserverOnDrawListenerC7114x) ru2.f13459d) != null) {
                            viewTreeObserverOnDrawListenerC7114x.m30953a(view);
                        }
                        C6871W1 c6871w1 = c7045e2.f48313d;
                        Ru2 ru24 = c7045e2.f48322m;
                        Handler handler = (Handler) c6871w1.f47566b;
                        if (ru24 != null) {
                            handler.removeCallbacks(ru24);
                        }
                        C6871W1 c6871w12 = c7045e2.f48313d;
                        Ru2 ru25 = c7045e2.f48322m;
                        if (!(ru25 == null ? false : ((Handler) c6871w12.f47566b).postDelayed(ru25, 100L))) {
                            c7045e2.f48310a.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
                        }
                    }
                    if (c7074m.f48441b != EnumC7091t.PAUSED || (c7045e = this.f48333f) == null) {
                        return;
                    }
                    c7045e.m30902h();
                }
            }
        }
    }

    /* renamed from: j0 */
    public final void m30910j0() {
        AtomicReference atomicReference = this.f48342o;
        C7074m c7074m = (C7074m) atomicReference.get();
        if (this.f48339l.get()) {
            EnumC7091t enumC7091t = c7074m.f48441b;
            EnumC7091t enumC7091t2 = EnumC7091t.PAUSED;
            if (AbstractC7152a.m31020G(enumC7091t, enumC7091t2)) {
                C7045E c7045e = this.f48333f;
                if (c7045e != null) {
                    c7045e.m30902h();
                }
                InterfaceC7060k interfaceC7060k = c7074m.f48443d;
                if (interfaceC7060k != null) {
                    interfaceC7060k.pause();
                }
                atomicReference.set(C7074m.m30939a(c7074m, enumC7091t2, null, null, 13));
            }
        }
    }

    /* renamed from: k0 */
    public final boolean m30911k0(Double d) {
        ThreadLocal threadLocal = this.f48335h;
        C7396l c7396l = (C7396l) threadLocal.get();
        if (c7396l == null) {
            c7396l = new C7396l();
            threadLocal.set(c7396l);
        }
        return d != null && d.doubleValue() >= c7396l.m31300c();
    }

    /* renamed from: l0 */
    public final void m30912l0(boolean z) {
        if (this.f48337j.isInitialized()) {
            if (z) {
                ((ScheduledExecutorServiceC7097e) this.f48337j.getValue()).shutdown();
            } else {
                ScheduledExecutorServiceC7097e scheduledExecutorServiceC7097e = (ScheduledExecutorServiceC7097e) this.f48337j.getValue();
                synchronized (scheduledExecutorServiceC7097e) {
                    if (!scheduledExecutorServiceC7097e.f48523a.isShutdown()) {
                        scheduledExecutorServiceC7097e.f48523a.shutdown();
                    }
                }
            }
        }
        if (this.f48338k.isInitialized()) {
            if (z) {
                ((ScheduledExecutorServiceC7097e) this.f48338k.getValue()).shutdown();
                return;
            }
            ScheduledExecutorServiceC7097e scheduledExecutorServiceC7097e2 = (ScheduledExecutorServiceC7097e) this.f48338k.getValue();
            synchronized (scheduledExecutorServiceC7097e2) {
                if (!scheduledExecutorServiceC7097e2.f48523a.isShutdown()) {
                    scheduledExecutorServiceC7097e2.f48523a.shutdown();
                }
            }
        }
    }

    /* renamed from: m0 */
    public final void m30913m0(boolean z) {
        AtomicReference atomicReference = this.f48342o;
        C7074m c7074m = (C7074m) atomicReference.get();
        if (this.f48339l.get() && AbstractC7152a.m31020G(c7074m.f48441b, EnumC7091t.STOPPED)) {
            C7045E c7045e = this.f48333f;
            C13497v42 c13497v42 = this.f48336i;
            if (c7045e != null) {
                C6902G c6902g = ((C7102v) c13497v42.getValue()).f48530c;
                C7045E c7045e2 = this.f48333f;
                AbstractC10379bz0.m10863o(c7045e2, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
                c6902g.remove(c7045e2);
            }
            ((C7102v) c13497v42.getValue()).f48530c.remove(this.f48334g);
            C7045E c7045e3 = this.f48333f;
            if (c7045e3 != null) {
                c7045e3.m30903i();
            }
            C7045E c7045e4 = this.f48333f;
            if (c7045e4 != null) {
                c7045e4.m30904p();
            }
            C7068b c7068b = this.f48334g;
            if (c7068b != null) {
                ArrayList arrayList = c7068b.f48419c;
                C7385a c7385a = c7068b.f48420d;
                c7385a.m31259c();
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        View view = (View) ((WeakReference) it.next()).get();
                        if (view != null) {
                            c7068b.m30933b(view);
                        }
                    }
                    arrayList.clear();
                    IK1.m3472U(c7385a, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        IK1.m3472U(c7385a, th);
                        throw th2;
                    }
                }
            }
            InterfaceC7060k interfaceC7060k = c7074m.f48443d;
            if (interfaceC7060k != null) {
                interfaceC7060k.stop();
            }
            EnumC7091t enumC7091t = EnumC7091t.STOPPED;
            C7307w c7307w = C7307w.f49159b;
            AbstractC10379bz0.m10864p(c7307w, "EMPTY_ID");
            atomicReference.set(C7074m.m30939a(c7074m, enumC7091t, c7307w, null, 1));
        }
    }

    @Override // io.sentry.InterfaceC6784A1
    /* renamed from: p */
    public final C7307w mo30436p() {
        return ((C7074m) this.f48342o.get()).f48442c;
    }

    @Override // io.sentry.InterfaceC6784A1
    public final void stop() {
        this.f48341n.m30642p(new RunnableC7079r(this, 3));
    }
}
