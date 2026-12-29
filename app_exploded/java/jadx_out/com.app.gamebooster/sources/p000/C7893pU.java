package p000;

import com.facebook.imagepipeline.producers.DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException;
import java.util.HashMap;

/* renamed from: pU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7893pU extends AbstractC0695KQ {

    /* renamed from: c */
    public final InterfaceC13623vs1 f54841c;

    /* renamed from: d */
    public final InterfaceC12024m32 f54842d;

    /* renamed from: e */
    public final C8364wN f54843e;

    public C7893pU(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1, InterfaceC12024m32 interfaceC12024m32, C8364wN c8364wN) {
        super(abstractC7491jm);
        this.f54841c = interfaceC13623vs1;
        this.f54842d = interfaceC12024m32;
        this.f54843e = c8364wN;
    }

    @Override // p000.AbstractC7491jm
    /* renamed from: h */
    public final void mo224h(int i, Object obj) {
        F00 f00 = (F00) obj;
        AbstractC7491jm abstractC7491jm = this.f7904b;
        InterfaceC13623vs1 interfaceC13623vs1 = this.f54841c;
        C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
        InterfaceC14111ys1 interfaceC14111ys1 = c0249Dm.f2889c;
        InterfaceC14111ys1 interfaceC14111ys12 = c0249Dm.f2889c;
        interfaceC14111ys1.mo3617k(interfaceC13623vs1, "DiskCacheWriteProducer");
        if (!AbstractC7491jm.m31764b(i) && f00 != null && (i & 10) == 0) {
            f00.m2053H();
            if (f00.f3894b != C10845er0.f44427c) {
                C9120Ir0 c9120Ir0 = c0249Dm.f2887a;
                C8364wN c8364wN = this.f54843e;
                c8364wN.getClass();
                C13231tU1 m35381F = c8364wN.m35381F(c9120Ir0.f6636b);
                C8104sU c8104sU = (C8104sU) this.f54842d.get();
                C7841or m4391l = LV1.m4391l(c9120Ir0, c8104sU.m34242c(), c8104sU.m34241b(), c8104sU.m34240a());
                if (m4391l == null) {
                    interfaceC14111ys12.mo3614h(interfaceC13623vs1, "DiskCacheWriteProducer", new DiskCacheDecision$DiskCacheDecisionNoDiskCacheChosenException("Got no disk cache for CacheChoice: " + Integer.valueOf(c9120Ir0.f6635a.ordinal()).toString()), null);
                    abstractC7491jm.m31768g(i, f00);
                    return;
                }
                C13893xZ1 c13893xZ1 = m4391l.f54317g;
                AbstractC10379bz0.m10865q(m35381F, "key");
                AbstractC10379bz0.m10865q(f00, "encodedImage");
                AbstractC12602pe0.m33331F();
                if (!F00.m2048G(f00)) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (c13893xZ1) {
                    if (!F00.m2048G(f00)) {
                        throw new IllegalArgumentException();
                    }
                    F00.m2050e((F00) ((HashMap) c13893xZ1.f60442b).put(m35381F, F00.m2049c(f00)));
                    c13893xZ1.m35805V();
                }
                F00 m2049c = F00.m2049c(f00);
                try {
                    m4391l.f54315e.execute(new RunnableC0400G7(m4391l, m35381F, m2049c, 7));
                } catch (Exception e) {
                    AbstractC13498v50.m35072r(e, "Failed to schedule disk-cache write for %s", m35381F.f57777a);
                    c13893xZ1.m35807X(m35381F, f00);
                    F00.m2050e(m2049c);
                }
                interfaceC14111ys12.mo3607a(interfaceC13623vs1, "DiskCacheWriteProducer", null);
                abstractC7491jm.m31768g(i, f00);
                return;
            }
        }
        interfaceC14111ys12.mo3607a(interfaceC13623vs1, "DiskCacheWriteProducer", null);
        abstractC7491jm.m31768g(i, f00);
    }
}
