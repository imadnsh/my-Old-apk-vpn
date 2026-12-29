package p000;

/* renamed from: pC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12543pC2 extends AbstractRunnableC12051mC2 {

    /* renamed from: b */
    public final /* synthetic */ int f54638b;

    /* renamed from: c */
    public final /* synthetic */ Object f54639c;

    public /* synthetic */ C12543pC2(Object obj, int i) {
        this.f54638b = i;
        this.f54639c = obj;
    }

    @Override // p000.AbstractRunnableC12051mC2
    /* renamed from: a */
    public final void mo31889a() {
        switch (this.f54638b) {
            case 0:
                synchronized (((C13847xC2) this.f54639c).f60221f) {
                    try {
                        if (((C13847xC2) this.f54639c).f60226k.get() > 0 && ((C13847xC2) this.f54639c).f60226k.decrementAndGet() > 0) {
                            ((C13847xC2) this.f54639c).f60217b.m34518a("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        C13847xC2 c13847xC2 = (C13847xC2) this.f54639c;
                        if (c13847xC2.f60228m != null) {
                            c13847xC2.f60217b.m34518a("Unbind from service.", new Object[0]);
                            C13847xC2 c13847xC22 = (C13847xC2) this.f54639c;
                            c13847xC22.f60216a.unbindService(c13847xC22.f60227l);
                            C13847xC2 c13847xC23 = (C13847xC2) this.f54639c;
                            c13847xC23.f60222g = false;
                            c13847xC23.f60228m = null;
                            c13847xC23.f60227l = null;
                        }
                        ((C13847xC2) this.f54639c).m35672d();
                        return;
                    } finally {
                    }
                }
            default:
                C13847xC2 c13847xC24 = (C13847xC2) ((N21) this.f54639c).f9841b;
                c13847xC24.f60217b.m34518a("unlinkToDeath", new Object[0]);
                c13847xC24.f60228m.asBinder().unlinkToDeath(c13847xC24.f60225j, 0);
                c13847xC24.f60228m = null;
                c13847xC24.f60222g = false;
                return;
        }
    }
}
