package p000;

import com.ironsource.AbstractC3286A;

/* renamed from: g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC6599g implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f45326a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC3286A f45327b;

    public /* synthetic */ RunnableC6599g(AbstractC3286A abstractC3286A, int i) {
        this.f45326a = i;
        this.f45327b = abstractC3286A;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f45326a) {
            case 0:
                AbstractC3286A.m17512f(this.f45327b);
                break;
            case 1:
                AbstractC3286A.m17511e(this.f45327b);
                break;
            default:
                AbstractC3286A.m17506c(this.f45327b);
                break;
        }
    }
}
