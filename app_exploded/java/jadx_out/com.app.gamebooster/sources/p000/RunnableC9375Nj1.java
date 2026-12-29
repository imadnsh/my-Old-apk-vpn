package p000;

import com.ironsource.C3566P9;

/* renamed from: Nj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC9375Nj1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f10406a;

    /* renamed from: b */
    public final /* synthetic */ C3566P9 f10407b;

    public /* synthetic */ RunnableC9375Nj1(C3566P9 c3566p9, int i) {
        this.f10406a = i;
        this.f10407b = c3566p9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10406a) {
            case 0:
                C3566P9.m19322c(this.f10407b);
                break;
            case 1:
                C3566P9.m19318a(this.f10407b);
                break;
            case 2:
                C3566P9.m19323d(this.f10407b);
                break;
            default:
                C3566P9.m19321b(this.f10407b);
                break;
        }
    }
}
