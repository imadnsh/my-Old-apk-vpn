package p000;

import android.os.SystemClock;
import bolts.ExecutorException;
import com.facebook.imagepipeline.producers.DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;
import com.unity3d.ads.BuildConfig;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: mU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7678mU implements InterfaceC13460us1 {

    /* renamed from: a */
    public final /* synthetic */ int f52483a;

    /* renamed from: b */
    public final Object f52484b;

    /* renamed from: c */
    public final Object f52485c;

    /* renamed from: d */
    public final Object f52486d;

    public /* synthetic */ C7678mU(Object obj, Object obj2, Object obj3, int i) {
        this.f52483a = i;
        this.f52484b = obj;
        this.f52485c = obj2;
        this.f52486d = obj3;
    }

    /* renamed from: c */
    public static Map m32477c(InterfaceC14111ys1 interfaceC14111ys1, InterfaceC13623vs1 interfaceC13623vs1, boolean z, int i) {
        if (interfaceC14111ys1.mo3616j(interfaceC13623vs1, "DiskCacheProducer")) {
            return z ? C13133ss0.m34449b("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i)) : C13133ss0.m34448a("cached_value_found", String.valueOf(z));
        }
        return null;
    }

    /* renamed from: g */
    public static void m32478g(C11770kZ0 c11770kZ0, int i, C8464xs c8464xs, AbstractC7491jm abstractC7491jm) {
        F00 f00;
        C0025AN m161D = C0025AN.m161D(c11770kZ0.m32010e());
        F00 f002 = null;
        try {
            f00 = new F00(m161D);
        } catch (Throwable th) {
            th = th;
        }
        try {
            f00.f3901i = c8464xs;
            f00.m2051A();
            abstractC7491jm.m31768g(i, f00);
            f00.close();
            m161D.close();
        } catch (Throwable th2) {
            th = th2;
            f002 = f00;
            F00.m2050e(f002);
            C0025AN.m164h(m161D);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C13177t62 m34574b;
        boolean z;
        boolean z2 = false;
        Object[] objArr = 0;
        int i = 1;
        switch (this.f52483a) {
            case 0:
                C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
                C9120Ir0 c9120Ir0 = c0249Dm.f2887a;
                InterfaceC14111ys1 interfaceC14111ys1 = c0249Dm.f2889c;
                if (!c9120Ir0.m3684c(16)) {
                    m32481f(abstractC7491jm, interfaceC13623vs1);
                    return;
                }
                interfaceC14111ys1.mo3617k(interfaceC13623vs1, "DiskCacheProducer");
                C8364wN c8364wN = (C8364wN) this.f52485c;
                c8364wN.getClass();
                C13231tU1 m35381F = c8364wN.m35381F(c9120Ir0.f6636b);
                C8104sU c8104sU = (C8104sU) ((InterfaceC12024m32) this.f52484b).get();
                C7841or m4391l = LV1.m4391l(c9120Ir0, c8104sU.m34242c(), c8104sU.m34241b(), c8104sU.m34240a());
                if (m4391l == null) {
                    interfaceC14111ys1.mo3614h(interfaceC13623vs1, "DiskCacheProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(c9120Ir0.f6635a.ordinal()).toString()), null);
                    m32481f(abstractC7491jm, interfaceC13623vs1);
                    return;
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                String str = m35381F.f57777a;
                AbstractC12602pe0.m33331F();
                F00 m35800Q = m4391l.f54317g.m35800Q(m35381F);
                if (m35800Q != null) {
                    AbstractC13498v50.m35066l(C7841or.class, "Found image for %s in staging area", str);
                    m4391l.f54316f.getClass();
                    m34574b = new C13177t62();
                    if (!m34574b.m34579g(m35800Q)) {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                    AbstractC10379bz0.m10864p(m34574b, "forResult(...)");
                } else {
                    try {
                        m34574b = C13177t62.m34573a(new CallableC7701mr(atomicBoolean, m4391l, m35381F, objArr == true ? 1 : 0), m4391l.f54314d);
                    } catch (Exception e) {
                        AbstractC13498v50.m35072r(e, "Failed to schedule disk-cache read for %s", str);
                        m34574b = C13177t62.m34574b(e);
                    }
                }
                C7612lU c7612lU = new C7612lU(this, interfaceC14111ys1, interfaceC13623vs1, abstractC7491jm);
                m34574b.getClass();
                ExecutorC7559kp executorC7559kp = C13177t62.f57548h;
                C14213zX1 c14213zX1 = new C14213zX1(2);
                synchronized (m34574b.f57551a) {
                    try {
                        synchronized (m34574b.f57551a) {
                            z = m34574b.f57552b;
                        }
                        if (!z) {
                            m34574b.f57556f.add(new C12359o62(c14213zX1, c7612lU, executorC7559kp));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    try {
                        executorC7559kp.execute(new RunnableC8478y4(c14213zX1, c7612lU, m34574b, false, 8));
                    } catch (Exception e2) {
                        c14213zX1.m36328b(new ExecutorException(e2));
                    }
                }
                c0249Dm.m1589a(new C0223DM(atomicBoolean, i));
                return;
            case 1:
                C0249Dm c0249Dm2 = (C0249Dm) interfaceC13623vs1;
                if (c0249Dm2.f2891e.f6018a < 2) {
                    ((InterfaceC13460us1) this.f52486d).mo1850b(c0249Dm2.f2887a.m3684c(32) ? new C7893pU(abstractC7491jm, interfaceC13623vs1, (InterfaceC12024m32) this.f52484b, (C8364wN) this.f52485c) : abstractC7491jm, interfaceC13623vs1);
                    return;
                } else {
                    c0249Dm2.m1595j("disk", "nil-result_write");
                    abstractC7491jm.m31768g(1, null);
                    return;
                }
            case 2:
                ((C0249Dm) interfaceC13623vs1).f2889c.mo3617k(interfaceC13623vs1, "NetworkFetchProducer");
                Cg2 cg2 = (Cg2) this.f52486d;
                AbstractC0535I5 mo1355H = cg2.mo1355H(abstractC7491jm, interfaceC13623vs1);
                cg2.mo1356K(mo1355H, new C9568Qz0(z2, this, mo1355H));
                return;
            case 3:
                InterfaceC10629dZ0 interfaceC10629dZ0 = (InterfaceC10629dZ0) this.f52484b;
                C7678mU c7678mU = (C7678mU) this.f52486d;
                C0249Dm c0249Dm3 = (C0249Dm) interfaceC13623vs1;
                InterfaceC14111ys1 interfaceC14111ys12 = c0249Dm3.f2889c;
                C9120Ir0 c9120Ir02 = c0249Dm3.f2887a;
                Object obj = c0249Dm3.f2890d;
                InterfaceC8849Dq1 interfaceC8849Dq1 = c9120Ir02.f6650p;
                if (interfaceC8849Dq1 == null || interfaceC8849Dq1.mo1388b() == null) {
                    c7678mU.mo1850b(abstractC7491jm, interfaceC13623vs1);
                    return;
                }
                interfaceC14111ys12.mo3617k(interfaceC13623vs1, "PostprocessedBitmapMemoryCacheProducer");
                C0315Eo m35382H = ((C8364wN) this.f52485c).m35382H(c9120Ir02, obj);
                C0025AN c0025an = c9120Ir02.m3684c(1) ? interfaceC10629dZ0.get(m35382H) : null;
                if (c0025an == null) {
                    C0451Go c0451Go = new C0451Go(abstractC7491jm, m35382H, interfaceC10629dZ0, c9120Ir02.m3684c(2));
                    interfaceC14111ys12.mo3607a(interfaceC13623vs1, "PostprocessedBitmapMemoryCacheProducer", interfaceC14111ys12.mo3616j(interfaceC13623vs1, "PostprocessedBitmapMemoryCacheProducer") ? C13133ss0.m34448a("cached_value_found", "false") : null);
                    c7678mU.mo1850b(c0451Go, interfaceC13623vs1);
                    return;
                } else {
                    interfaceC14111ys12.mo3607a(interfaceC13623vs1, "PostprocessedBitmapMemoryCacheProducer", interfaceC14111ys12.mo3616j(interfaceC13623vs1, "PostprocessedBitmapMemoryCacheProducer") ? C13133ss0.m34448a("cached_value_found", "true") : null);
                    interfaceC14111ys12.mo3609c(interfaceC13623vs1, "PostprocessedBitmapMemoryCacheProducer", true);
                    c0249Dm3.m1595j("memory_bitmap", "postprocessed");
                    abstractC7491jm.m31769i(1.0f);
                    abstractC7491jm.m31768g(1, c0025an);
                    c0025an.close();
                    return;
                }
            default:
                C0249Dm c0249Dm4 = (C0249Dm) interfaceC13623vs1;
                InterfaceC14111ys1 interfaceC14111ys13 = c0249Dm4.f2889c;
                InterfaceC8849Dq1 interfaceC8849Dq12 = c0249Dm4.f2887a.f6650p;
                interfaceC8849Dq12.getClass();
                ((InterfaceC13460us1) this.f52484b).mo1850b(new C6542f6(new C8903Eq1(this, abstractC7491jm, interfaceC14111ys13, interfaceC8849Dq12, interfaceC13623vs1), 1), interfaceC13623vs1);
                return;
        }
    }

    /* renamed from: d */
    public void m32479d(C11770kZ0 c11770kZ0, AbstractC0535I5 abstractC0535I5) {
        int i = c11770kZ0.f50989c;
        InterfaceC14111ys1 m3421g = abstractC0535I5.m3421g();
        InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) abstractC0535I5.f6184e;
        Map mo1357P = !m3421g.mo3616j(interfaceC13623vs1, "NetworkFetchProducer") ? null : ((Cg2) this.f52486d).mo1357P(abstractC0535I5, i);
        InterfaceC14111ys1 m3421g2 = abstractC0535I5.m3421g();
        m3421g2.mo3607a(interfaceC13623vs1, "NetworkFetchProducer", mo1357P);
        m3421g2.mo3609c(interfaceC13623vs1, "NetworkFetchProducer", true);
        ((C0249Dm) interfaceC13623vs1).m1595j("network", BuildConfig.FLAVOR);
        m32478g(c11770kZ0, 1 | abstractC0535I5.f6182c, (C8464xs) abstractC0535I5.f6185f, (AbstractC7491jm) abstractC0535I5.f6181b);
    }

    /* renamed from: e */
    public void m32480e(C11770kZ0 c11770kZ0, AbstractC0535I5 abstractC0535I5) {
        InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) abstractC0535I5.f6184e;
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        if (c0249Dm.f2898l.f62078o == null || !c0249Dm.m1591f()) {
            return;
        }
        ((Cg2) this.f52486d).getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        if (uptimeMillis - abstractC0535I5.f6183d >= 100) {
            abstractC0535I5.f6183d = uptimeMillis;
            abstractC0535I5.m3421g().mo3608b(interfaceC13623vs1);
            m32478g(c11770kZ0, abstractC0535I5.f6182c, (C8464xs) abstractC0535I5.f6185f, (AbstractC7491jm) abstractC0535I5.f6181b);
        }
    }

    /* renamed from: f */
    public void m32481f(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        if (c0249Dm.f2891e.f6018a < 2) {
            ((C7678mU) this.f52486d).mo1850b(abstractC7491jm, interfaceC13623vs1);
        } else {
            c0249Dm.m1595j("disk", "nil-result_read");
            abstractC7491jm.m31768g(1, null);
        }
    }

    public C7678mU(InterfaceC13460us1 interfaceC13460us1, AbstractC12141mo1 abstractC12141mo1, Executor executor) {
        this.f52483a = 4;
        interfaceC13460us1.getClass();
        this.f52484b = interfaceC13460us1;
        this.f52485c = abstractC12141mo1;
        executor.getClass();
        this.f52486d = executor;
    }
}
