package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: er */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6523er implements Rq2 {

    /* renamed from: a */
    public Object f44424a = AbstractC7635lr.f51890p;

    /* renamed from: b */
    public C7770nu f44425b;

    /* renamed from: c */
    public final /* synthetic */ C7496jr f44426c;

    public C6523er(C7496jr c7496jr) {
        this.f44426c = c7496jr;
    }

    /* renamed from: a */
    public final Object m29205a(AbstractC0017AF abstractC0017AF) {
        C0996Ov c0996Ov;
        Boolean bool;
        Object obj = this.f44424a;
        boolean z = true;
        if (obj == AbstractC7635lr.f51890p || obj == AbstractC7635lr.f51886l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C7496jr.f50410g;
            C7496jr c7496jr = this.f44426c;
            C0996Ov c0996Ov2 = (C0996Ov) atomicReferenceFieldUpdater.get(c7496jr);
            while (true) {
                if (c7496jr.m31809x()) {
                    this.f44424a = AbstractC7635lr.f51886l;
                    Throwable m31804r = c7496jr.m31804r();
                    if (m31804r != null) {
                        int i = AbstractC12752qZ1.f55653a;
                        throw m31804r;
                    }
                    z = false;
                } else {
                    long andIncrement = C7496jr.f50406c.getAndIncrement(c7496jr);
                    long j = AbstractC7635lr.f51876b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (c0996Ov2.f22495c != j2) {
                        c0996Ov = c7496jr.m31803q(j2, c0996Ov2);
                        if (c0996Ov == null) {
                            continue;
                        }
                    } else {
                        c0996Ov = c0996Ov2;
                    }
                    Object m31794I = c7496jr.m31794I(c0996Ov, i2, andIncrement, null);
                    C7894pV c7894pV = AbstractC7635lr.f51887m;
                    if (m31794I == c7894pV) {
                        throw new IllegalStateException("unreachable");
                    }
                    C7894pV c7894pV2 = AbstractC7635lr.f51889o;
                    if (m31794I == c7894pV2) {
                        if (andIncrement < c7496jr.m31807u()) {
                            c0996Ov.m29399b();
                        }
                        c0996Ov2 = c0996Ov;
                    } else {
                        if (m31794I == AbstractC7635lr.f51888n) {
                            C7496jr c7496jr2 = this.f44426c;
                            C7770nu m4016K = AbstractC0677K8.m4016K(AbstractC10369bv2.m10803y(abstractC0017AF));
                            try {
                                this.f44425b = m4016K;
                                Object m31794I2 = c7496jr2.m31794I(c0996Ov, i2, andIncrement, this);
                                if (m31794I2 == c7894pV) {
                                    mo6479b(c0996Ov, i2);
                                } else {
                                    if (m31794I2 == c7894pV2) {
                                        if (andIncrement < c7496jr2.m31807u()) {
                                            c0996Ov.m29399b();
                                        }
                                        C0996Ov c0996Ov3 = (C0996Ov) C7496jr.f50410g.get(c7496jr2);
                                        while (true) {
                                            if (c7496jr2.m31809x()) {
                                                C7770nu c7770nu = this.f44425b;
                                                AbstractC10379bz0.m10862n(c7770nu);
                                                this.f44425b = null;
                                                this.f44424a = AbstractC7635lr.f51886l;
                                                Throwable m31804r2 = c7496jr.m31804r();
                                                if (m31804r2 == null) {
                                                    c7770nu.resumeWith(Boolean.FALSE);
                                                } else {
                                                    c7770nu.resumeWith(AbstractC13426uh0.m34972o(m31804r2));
                                                }
                                            } else {
                                                long andIncrement2 = C7496jr.f50406c.getAndIncrement(c7496jr2);
                                                long j3 = AbstractC7635lr.f51876b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (c0996Ov3.f22495c != j4) {
                                                    C0996Ov m31803q = c7496jr2.m31803q(j4, c0996Ov3);
                                                    if (m31803q != null) {
                                                        c0996Ov3 = m31803q;
                                                    }
                                                }
                                                Object m31794I3 = c7496jr2.m31794I(c0996Ov3, i3, andIncrement2, this);
                                                if (m31794I3 == AbstractC7635lr.f51887m) {
                                                    mo6479b(c0996Ov3, i3);
                                                    break;
                                                }
                                                if (m31794I3 == AbstractC7635lr.f51889o) {
                                                    if (andIncrement2 < c7496jr2.m31807u()) {
                                                        c0996Ov3.m29399b();
                                                    }
                                                } else {
                                                    if (m31794I3 == AbstractC7635lr.f51888n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    c0996Ov3.m29399b();
                                                    this.f44424a = m31794I3;
                                                    this.f44425b = null;
                                                    bool = Boolean.TRUE;
                                                }
                                            }
                                        }
                                    } else {
                                        c0996Ov.m29399b();
                                        this.f44424a = m31794I2;
                                        this.f44425b = null;
                                        bool = Boolean.TRUE;
                                    }
                                    m4016K.mo30170o(bool, null);
                                }
                                Object m32862s = m4016K.m32862s();
                                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                                return m32862s;
                            } catch (Throwable th) {
                                m4016K.m32853A();
                                throw th;
                            }
                        }
                        c0996Ov.m29399b();
                        this.f44424a = m31794I;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // p000.Rq2
    /* renamed from: b */
    public final void mo6479b(AbstractC10446cP1 abstractC10446cP1, int i) {
        C7770nu c7770nu = this.f44425b;
        if (c7770nu != null) {
            c7770nu.mo6479b(abstractC10446cP1, i);
        }
    }

    /* renamed from: c */
    public final Object m29206c() {
        Object obj = this.f44424a;
        C7894pV c7894pV = AbstractC7635lr.f51890p;
        if (obj == c7894pV) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f44424a = c7894pV;
        if (obj != AbstractC7635lr.f51886l) {
            return obj;
        }
        Throwable m31805s = this.f44426c.m31805s();
        int i = AbstractC12752qZ1.f55653a;
        throw m31805s;
    }
}
