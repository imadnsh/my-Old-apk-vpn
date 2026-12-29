package p000;

import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: Eq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8903Eq1 extends AbstractC0695KQ {

    /* renamed from: c */
    public final InterfaceC14111ys1 f3753c;

    /* renamed from: d */
    public final InterfaceC13623vs1 f3754d;

    /* renamed from: e */
    public final InterfaceC8849Dq1 f3755e;

    /* renamed from: f */
    public boolean f3756f;

    /* renamed from: g */
    public C0025AN f3757g;

    /* renamed from: h */
    public int f3758h;

    /* renamed from: i */
    public boolean f3759i;

    /* renamed from: j */
    public boolean f3760j;

    /* renamed from: k */
    public final /* synthetic */ C7678mU f3761k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8903Eq1(C7678mU c7678mU, AbstractC7491jm abstractC7491jm, InterfaceC14111ys1 interfaceC14111ys1, InterfaceC8849Dq1 interfaceC8849Dq1, InterfaceC13623vs1 interfaceC13623vs1) {
        super(abstractC7491jm);
        this.f3761k = c7678mU;
        this.f3757g = null;
        this.f3758h = 0;
        this.f3759i = false;
        this.f3760j = false;
        this.f3753c = interfaceC14111ys1;
        this.f3755e = interfaceC8849Dq1;
        this.f3754d = interfaceC13623vs1;
        ((C0249Dm) interfaceC13623vs1).m1589a(new C0223DM(this, 6));
    }

    /* renamed from: m */
    public static void m2014m(C8903Eq1 c8903Eq1, C0025AN c0025an, int i) {
        InterfaceC8849Dq1 interfaceC8849Dq1 = c8903Eq1.f3755e;
        InterfaceC13623vs1 interfaceC13623vs1 = c8903Eq1.f3754d;
        InterfaceC14111ys1 interfaceC14111ys1 = c8903Eq1.f3753c;
        if (!C0025AN.m160C(c0025an)) {
            throw new IllegalArgumentException();
        }
        if (!(((InterfaceC1458Vy) c0025an.m169p()) instanceof InterfaceC1654Yy)) {
            c8903Eq1.m2016o(i, c0025an);
            return;
        }
        interfaceC14111ys1.mo3617k(interfaceC13623vs1, "PostprocessorProducer");
        C0025AN c0025an2 = null;
        Map m34448a = null;
        try {
            try {
                C0025AN m2017p = c8903Eq1.m2017p((InterfaceC1458Vy) c0025an.m169p());
                try {
                    if (interfaceC14111ys1.mo3616j(interfaceC13623vs1, "PostprocessorProducer")) {
                        m34448a = C13133ss0.m34448a("Postprocessor", interfaceC8849Dq1.getName());
                    }
                    interfaceC14111ys1.mo3607a(interfaceC13623vs1, "PostprocessorProducer", m34448a);
                    c8903Eq1.m2016o(i, m2017p);
                    C0025AN.m164h(m2017p);
                } catch (Throwable th) {
                    th = th;
                    c0025an2 = m2017p;
                    C0025AN.m164h(c0025an2);
                    throw th;
                }
            } catch (Exception e) {
                interfaceC14111ys1.mo3614h(interfaceC13623vs1, "PostprocessorProducer", e, !interfaceC14111ys1.mo3616j(interfaceC13623vs1, "PostprocessorProducer") ? null : C13133ss0.m34448a("Postprocessor", interfaceC8849Dq1.getName()));
                if (c8903Eq1.m2015n()) {
                    c8903Eq1.f7904b.m31767e(e);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: d */
    public final void mo1861d() {
        if (m2015n()) {
            this.f7904b.m31766c();
        }
    }

    @Override // p000.AbstractC0695KQ, p000.AbstractC7491jm
    /* renamed from: f */
    public final void mo223f(Throwable th) {
        if (m2015n()) {
            this.f7904b.m31767e(th);
        }
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        C0025AN c0025an = (C0025AN) obj;
        if (!C0025AN.m160C(c0025an)) {
            if (AbstractC7491jm.m31763a(i)) {
                m2016o(i, null);
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (this.f3756f) {
                    return;
                }
                C0025AN c0025an2 = this.f3757g;
                this.f3757g = C0025AN.m163g(c0025an);
                this.f3758h = i;
                this.f3759i = true;
                boolean m2018q = m2018q();
                C0025AN.m164h(c0025an2);
                if (m2018q) {
                    ((Executor) this.f3761k.f52486d).execute(new RunnableC1464W3(this, 24));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: n */
    public final boolean m2015n() {
        synchronized (this) {
            try {
                if (this.f3756f) {
                    return false;
                }
                C0025AN c0025an = this.f3757g;
                this.f3757g = null;
                this.f3756f = true;
                C0025AN.m164h(c0025an);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000a, code lost:
    
        if (r1 != false) goto L12;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2016o(int r3, p000.C0025AN r4) {
        /*
            r2 = this;
            boolean r0 = p000.AbstractC7491jm.m31763a(r3)
            if (r0 != 0) goto L10
            monitor-enter(r2)
            boolean r1 = r2.f3756f     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r2)
            if (r1 == 0) goto L18
            goto L10
        Ld:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld
            throw r3
        L10:
            if (r0 == 0) goto L1d
            boolean r0 = r2.m2015n()
            if (r0 == 0) goto L1d
        L18:
            jm r0 = r2.f7904b
            r0.m31768g(r3, r4)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8903Eq1.m2016o(int, AN):void");
    }

    /* renamed from: p */
    public final C0025AN m2017p(InterfaceC1458Vy interfaceC1458Vy) {
        InterfaceC1458Vy interfaceC1458Vy2 = (InterfaceC1654Yy) interfaceC1458Vy;
        C0091BN c0091bn = (C0091BN) interfaceC1458Vy2;
        C0025AN mo1387a = this.f3755e.mo1387a(c0091bn.f1012e, (AbstractC12141mo1) this.f3761k.f52485c);
        int i = c0091bn.f1014g;
        int i2 = c0091bn.f1015h;
        try {
            InterfaceC9345Mv1 mo523W = interfaceC1458Vy.mo523W();
            int i3 = C0091BN.f1010i;
            C0091BN c0091bn2 = new C0091BN(mo1387a, mo523W, i, i2);
            c0091bn2.m30385c(((AbstractC6779im) interfaceC1458Vy2).f47303a);
            C0025AN m161D = C0025AN.m161D(c0091bn2);
            mo1387a.close();
            return m161D;
        } catch (Throwable th) {
            C0025AN.m164h(mo1387a);
            throw th;
        }
    }

    /* renamed from: q */
    public final synchronized boolean m2018q() {
        if (this.f3756f || !this.f3759i || this.f3760j || !C0025AN.m160C(this.f3757g)) {
            return false;
        }
        this.f3760j = true;
        return true;
    }
}
