package p000;

import com.ironsource.AbstractC3286A;

/* renamed from: e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC6467e implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43740a;

    /* renamed from: b */
    public final /* synthetic */ Throwable f43741b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC3286A f43742c;

    public /* synthetic */ RunnableC6467e(Throwable th, AbstractC3286A abstractC3286A, int i) {
        this.f43740a = i;
        this.f43741b = th;
        this.f43742c = abstractC3286A;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43740a) {
            case 0:
                AbstractC3286A.m17499a(this.f43741b, this.f43742c);
                break;
            default:
                AbstractC3286A.m17504b(this.f43741b, this.f43742c);
                break;
        }
    }
}
