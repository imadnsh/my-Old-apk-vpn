package p000;

/* renamed from: Vn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1444Vn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16484a;

    /* renamed from: b */
    public final /* synthetic */ int f16485b;

    /* renamed from: c */
    public final /* synthetic */ CharSequence f16486c;

    /* renamed from: d */
    public final /* synthetic */ C6587fo f16487d;

    public /* synthetic */ RunnableC1444Vn(C6587fo c6587fo, int i, CharSequence charSequence, int i2) {
        this.f16484a = i2;
        this.f16487d = c6587fo;
        this.f16485b = i;
        this.f16486c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16484a) {
            case 0:
                C7914po c7914po = this.f16487d.f45209b;
                if (c7914po.f55083b == null) {
                    c7914po.f55083b = new C7698mo();
                }
                c7914po.f55083b.mo4056V(this.f16485b, this.f16486c);
                break;
            default:
                this.f16487d.m29637m(this.f16485b, this.f16486c);
                break;
        }
    }
}
