package p000;

import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: QZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1104QZ extends AbstractC10369bv2 {

    /* renamed from: k */
    public final /* synthetic */ AbstractC10369bv2 f12529k;

    /* renamed from: l */
    public final /* synthetic */ ThreadPoolExecutor f12530l;

    public C1104QZ(AbstractC10369bv2 abstractC10369bv2, ThreadPoolExecutor threadPoolExecutor) {
        this.f12529k = abstractC10369bv2;
        this.f12530l = threadPoolExecutor;
    }

    @Override // p000.AbstractC10369bv2
    /* renamed from: E */
    public final void mo3832E(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f12530l;
        try {
            this.f12529k.mo3832E(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p000.AbstractC10369bv2
    /* renamed from: F */
    public final void mo3833F(C1320Ts c1320Ts) {
        ThreadPoolExecutor threadPoolExecutor = this.f12530l;
        try {
            this.f12529k.mo3833F(c1320Ts);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
