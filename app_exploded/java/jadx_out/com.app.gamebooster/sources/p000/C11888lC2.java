package p000;

/* renamed from: lC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11888lC2 extends AbstractRunnableC11236hC2 {

    /* renamed from: b */
    public final /* synthetic */ int f51406b;

    /* renamed from: c */
    public final /* synthetic */ Object f51407c;

    public /* synthetic */ C11888lC2(Object obj, int i) {
        this.f51406b = i;
        this.f51407c = obj;
    }

    @Override // p000.AbstractRunnableC11236hC2
    /* renamed from: a */
    public final void mo7594a() {
        switch (this.f51406b) {
            case 0:
                synchronized (((C13358uC2) this.f51407c).f58289f) {
                    try {
                        if (((C13358uC2) this.f51407c).f58294k.get() > 0 && ((C13358uC2) this.f51407c).f58294k.decrementAndGet() > 0) {
                            ((C13358uC2) this.f51407c).f58285b.m33171c("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        C13358uC2 c13358uC2 = (C13358uC2) this.f51407c;
                        if (c13358uC2.f58296m != null) {
                            c13358uC2.f58285b.m33171c("Unbind from service.", new Object[0]);
                            C13358uC2 c13358uC22 = (C13358uC2) this.f51407c;
                            c13358uC22.f58284a.unbindService(c13358uC22.f58295l);
                            C13358uC2 c13358uC23 = (C13358uC2) this.f51407c;
                            c13358uC23.f58290g = false;
                            c13358uC23.f58296m = null;
                            c13358uC23.f58295l = null;
                        }
                        ((C13358uC2) this.f51407c).m34857c();
                        return;
                    } finally {
                    }
                }
            default:
                C13358uC2 c13358uC24 = (C13358uC2) ((N21) this.f51407c).f9841b;
                c13358uC24.f58285b.m33171c("unlinkToDeath", new Object[0]);
                c13358uC24.f58296m.asBinder().unlinkToDeath(c13358uC24.f58293j, 0);
                c13358uC24.f58296m = null;
                c13358uC24.f58290g = false;
                return;
        }
    }
}
