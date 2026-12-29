package p000;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W92 implements InterfaceC13460us1 {

    /* renamed from: a */
    public final /* synthetic */ int f16773a = 1;

    /* renamed from: b */
    public final InterfaceC13460us1 f16774b;

    /* renamed from: c */
    public final Object f16775c;

    public W92(InterfaceC13460us1 interfaceC13460us1, HU1 hu1) {
        AbstractC10379bz0.m10865q(interfaceC13460us1, "inputProducer");
        AbstractC10379bz0.m10865q(hu1, "threadHandoffProducerQueue");
        this.f16774b = interfaceC13460us1;
        this.f16775c = hu1;
    }

    @Override // p000.InterfaceC13460us1
    /* renamed from: b */
    public final void mo1850b(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        switch (this.f16773a) {
            case 0:
                AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
                AbstractC10379bz0.m10865q(interfaceC13623vs1, "context");
                AbstractC12602pe0.m33331F();
                C0249Dm c0249Dm = (C0249Dm) interfaceC13623vs1;
                InterfaceC14111ys1 interfaceC14111ys1 = c0249Dm.f2889c;
                c0249Dm.f2898l.f62084u.getClass();
                C14036yQ0 c14036yQ0 = new C14036yQ0(abstractC7491jm, interfaceC14111ys1, interfaceC13623vs1, this);
                c0249Dm.m1589a(new C8784Cl0(4, c14036yQ0, this));
                HU1 hu1 = (HU1) this.f16775c;
                synchronized (hu1) {
                    ((Executor) hu1.f5806a).execute(c14036yQ0);
                }
                return;
            default:
                ((EH1) this.f16774b).mo1850b(new C7634lq(this, abstractC7491jm, interfaceC13623vs1), interfaceC13623vs1);
                return;
        }
    }

    public W92(EH1 eh1, C12755qa2 c12755qa2) {
        this.f16774b = eh1;
        this.f16775c = c12755qa2;
    }
}
