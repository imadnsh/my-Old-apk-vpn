package p000;

import com.ironsource.AbstractC3286A;

/* renamed from: k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7506k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f50528a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC3286A f50529b;

    /* renamed from: c */
    public final /* synthetic */ int f50530c;

    /* renamed from: d */
    public final /* synthetic */ String f50531d;

    public /* synthetic */ RunnableC7506k(AbstractC3286A abstractC3286A, int i, String str, int i2) {
        this.f50528a = i2;
        this.f50529b = abstractC3286A;
        this.f50530c = i;
        this.f50531d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f50528a) {
            case 0:
                AbstractC3286A.m17492a(this.f50529b, this.f50530c, this.f50531d);
                break;
            default:
                AbstractC3286A.m17502b(this.f50529b, this.f50530c, this.f50531d);
                break;
        }
    }
}
