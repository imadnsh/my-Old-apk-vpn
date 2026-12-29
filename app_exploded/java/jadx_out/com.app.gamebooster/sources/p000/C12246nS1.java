package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: nS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12246nS1 extends AbstractC1724a1 {
    /* renamed from: h */
    public final boolean m32702h(Object obj) {
        if (obj == null) {
            obj = AbstractC1724a1.f19764g;
        }
        if (!AbstractC1724a1.f19763f.mo2955l(this, null, obj)) {
            return false;
        }
        AbstractC1724a1.m9104b(this);
        return true;
    }

    /* renamed from: i */
    public final boolean m32703i(Throwable th) {
        if (!AbstractC1724a1.f19763f.mo2955l(this, null, new C0464H0(th))) {
            return false;
        }
        AbstractC1724a1.m9104b(this);
        return true;
    }

    /* renamed from: j */
    public final boolean m32704j(ListenableFuture listenableFuture) {
        C0464H0 c0464h0;
        listenableFuture.getClass();
        Object obj = this.f19765a;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (AbstractC1724a1.f19763f.mo2955l(this, null, AbstractC1724a1.m9107e(listenableFuture))) {
                    AbstractC1724a1.m9104b(this);
                    return true;
                }
                return false;
            }
            RunnableC0870N0 runnableC0870N0 = new RunnableC0870N0(this, listenableFuture);
            if (AbstractC1724a1.f19763f.mo2955l(this, null, runnableC0870N0)) {
                try {
                    listenableFuture.addListener(runnableC0870N0, EnumC1421VT.f16264a);
                    return true;
                } catch (Throwable th) {
                    try {
                        c0464h0 = new C0464H0(th);
                    } catch (Throwable unused) {
                        c0464h0 = C0464H0.f5419b;
                    }
                    AbstractC1724a1.f19763f.mo2955l(this, runnableC0870N0, c0464h0);
                    return true;
                }
            }
            obj = this.f19765a;
        }
        if (obj instanceof C0199D0) {
            listenableFuture.cancel(((C0199D0) obj).f2352a);
        }
        return false;
    }
}
