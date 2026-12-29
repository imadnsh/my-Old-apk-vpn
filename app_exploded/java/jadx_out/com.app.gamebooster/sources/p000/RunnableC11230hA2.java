package p000;

import com.applovin.impl.AbstractC2627k4;

/* renamed from: hA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC11230hA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f46148a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC2627k4 f46149b;

    public /* synthetic */ RunnableC11230hA2(AbstractC2627k4 abstractC2627k4, int i) {
        this.f46148a = i;
        this.f46149b = abstractC2627k4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46148a) {
            case 0:
                this.f46149b.m12806d();
                break;
            case 1:
                this.f46149b.m12804c();
                break;
            default:
                this.f46149b.m12801b();
                break;
        }
    }
}
